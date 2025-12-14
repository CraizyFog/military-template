package ua.edu.viti.military.dto;

import lombok.Data;
import ua.edu.viti.military.entity.FuelType;

import java.time.LocalDate;
@Data
public class VehicleResponseDTO {
    private Long id;
    private String categoryName;
    private String registrationNumber;
    private Integer mileage;
    private FuelType fuelType;
    private boolean maintenanceRequired;
    private LocalDate lastMaintenanceDate;
}
