package ua.edu.viti.military.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.viti.military.entity.Vehicle;
import ua.edu.viti.military.entity.VehicleCategory;
import ua.edu.viti.military.mappers.VehicleMapper;
import ua.edu.viti.military.repositories.VehicleCategoryRepository;
import ua.edu.viti.military.repositories.VehicleRepository;
import ua.edu.viti.military.dto.VehicleDTO;
import ua.edu.viti.military.dto.VehicleResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleCategoryRepository categoryRepository;
    private final VehicleMapper vehicleMapper;

    @Transactional
    public VehicleResponseDTO createVehicle(VehicleDTO request) {
        // 1. Конвертуємо DTO в Entity (без категорії)
        Vehicle vehicle = vehicleMapper.toEntity(request);

        // 2. Знаходимо категорію в базі
        VehicleCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Категорія транспорту не знайдена ID: " + request.getCategoryId()));

        // 3. Встановлюємо зв'язок
        vehicle.setCategory(category);

        // 4. Зберігаємо і повертаємо DTO
        return vehicleMapper.toDto(vehicleRepository.save(vehicle));
    }

    public List<VehicleResponseDTO> getAllVehicles() {
        return vehicleRepository.findAll().stream()
                .map(vehicleMapper::toDto)
                .collect(Collectors.toList());
    }

    public VehicleResponseDTO getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Техніка не знайдена"));
        return vehicleMapper.toDto(vehicle);
    }
}
