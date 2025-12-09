package ua.edu.viti.military.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DriverResponseDTO {
    private Long id;
    private String fullName;
    private String licenseNumber;
    private String rank;
    private boolean isActive;
    private List<String> openedCategories;
}
