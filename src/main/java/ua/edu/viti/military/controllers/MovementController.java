package ua.edu.viti.military.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ua.edu.viti.military.services.MovementService;

@RestController
@RequestMapping("/api/movement")
@RequiredArgsConstructor
@Tag(name = "4. Переміщення", description = "Управління рухом колон (Транзакції + Події)")
public class MovementController {
    private final MovementService movementService;

    @PostMapping("/convoy")
    @Operation(summary = "Перемістити колону (Тест транзакції)")
    public ResponseEntity<String> moveConvoy(
            @RequestParam Long vehicleId1,
            @RequestParam Long vehicleId2,
            @RequestParam String destination
    ) {
        movementService.moveConvoy(vehicleId1, vehicleId2, destination);
        return ResponseEntity.ok("Колона успішно прибула в " + destination);
    }

}
