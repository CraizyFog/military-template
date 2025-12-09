package ua.edu.viti.military.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.services.AssignmentService;
import ua.edu.viti.military.dto.AssignmentResponseDTO;
import ua.edu.viti.military.dto.CompleteAssignmentDTO;
import ua.edu.viti.military.dto.CreateAssignmentDTO;


@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@Tag(name = "3. Подорожні листи", description = "Виїзд та повернення техніки")
public class AssignmentController {
    private final AssignmentService assignmentService;

    @PostMapping("/dispatch")
    @Operation(summary = "Виїзд техніки (Створення призначення)")
    public ResponseEntity<AssignmentResponseDTO> dispatch(@RequestBody @Valid CreateAssignmentDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(assignmentService.createAssignment(request));
    }

    @PutMapping("/{id}/return")
    @Operation(summary = "Повернення техніки в парк")
    public ResponseEntity<AssignmentResponseDTO> returnVehicle(
            @PathVariable Long id,
            @RequestBody @Valid CompleteAssignmentDTO request) {
        return ResponseEntity.ok(assignmentService.completeAssignment(id, request));
    }
}
