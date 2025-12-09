package ua.edu.viti.military.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAssignmentDTO {
    @NotNull(message = "Вкажіть ID техніки")
    private Long vehicleId;

    @NotNull(message = "Вкажіть ID водія")
    private Long driverId;

    private String notes; // Початкові примітки
}
