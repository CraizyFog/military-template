package ua.edu.viti.military.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.services.DriverService;
import ua.edu.viti.military.dto.DriverDTO;
import ua.edu.viti.military.dto.DriverResponseDTO;


import java.util.List;

@RestController
@RequestMapping("/api/drivers")
@RequiredArgsConstructor
@Tag(name = "2. Водії", description = "Управління особовим складом водіїв")
public class DriverController {
    private final DriverService driverService;

    @PostMapping
    @Operation(summary = "Реєстрація нового водія")
    public ResponseEntity<DriverResponseDTO> create(@RequestBody @Valid DriverDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(driverService.createDriver(request));
    }

    @GetMapping
    @Operation(summary = "Список всіх водіїв")
    public ResponseEntity<List<DriverResponseDTO>> getAll() {
        return ResponseEntity.ok(driverService.getAllDrivers());
    }
}
