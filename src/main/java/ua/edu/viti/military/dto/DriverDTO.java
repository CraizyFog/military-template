package ua.edu.viti.military.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.Set;

@Data
public class DriverDTO {
    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String licenseNumber;

    @NotBlank
    private String rank;

    @NotEmpty(message = "Водій повинен мати хоча б одну категорію")
    private Set<Long> categoryIds;
}
