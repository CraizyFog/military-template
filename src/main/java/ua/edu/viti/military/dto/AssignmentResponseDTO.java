package ua.edu.viti.military.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AssignmentResponseDTO {
    private Long id;
    private String vehicleRegNumber;
    private String driverName;
    private LocalDateTime assignedAt;
    private LocalDateTime returnedAt;
    private Integer distanceDriven;
    private String status;
}
