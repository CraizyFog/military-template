package ua.edu.viti.military.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CompleteAssignmentDTO {
    @NotNull
    @Min(0)
    private Integer endMileage;

    private String notes;
}
