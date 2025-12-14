package ua.edu.viti.military.services;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ua.edu.viti.military.dto.auth.AuthenticationRequest;
import ua.edu.viti.military.dto.auth.AuthenticationResponse;
import ua.edu.viti.military.dto.auth.RegisterRequest;
import ua.edu.viti.military.entity.User;
import ua.edu.viti.military.repositories.UserRepository;
import ua.edu.viti.military.security.JwtService;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) {
        // Створюємо нового користувача з Builder
        var user = User.builder()
                .fullName(request.getFirstName() + " " + request.getLastName())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword())) // Обов'язково хешуємо пароль!
                .role("USER") // За замовчуванням даємо роль USER
                .build();

        // Зберігаємо в БД
        repository.save(user);

        // Генеруємо токен
        var jwtToken = jwtService.generateToken(user);

        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        // Цей метод сам перевірить пароль. Якщо не співпаде - викине Exception
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // Якщо ми тут, значить пароль правильний. Шукаємо юзера для генерації токена
        var user = repository.findByUsername(request.getUsername())
                .orElseThrow();

        var jwtToken = jwtService.generateToken(user);

        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }
}
