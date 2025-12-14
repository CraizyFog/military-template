package ua.edu.viti.military.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.services.VehicleService;
import ua.edu.viti.military.dto.VehicleDTO;
import ua.edu.viti.military.dto.VehicleResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
@Tag(name = "1. Техніка", description = "Управління транспортними засобами")
public class VehicleController {
    private final VehicleService vehicleService;
    @PostMapping
    @Operation(summary = "Додати нову техніку")
    public ResponseEntity<VehicleResponseDTO> create(@RequestBody @Valid VehicleDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehicleService.createVehicle(request));
    }

    @GetMapping
    @Operation(summary = "Отримати список всієї техніки")
    public ResponseEntity<List<VehicleResponseDTO>> getAll() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати техніку за ID")
    public ResponseEntity<VehicleResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }
}
