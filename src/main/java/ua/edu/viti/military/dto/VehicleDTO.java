package ua.edu.viti.military.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import ua.edu.viti.military.entity.FuelType;

@Data
public class VehicleDTO {
    @NotNull(message = "Категорія обов'язкова")
    private Long categoryId;

    @NotBlank(message = "Номерний знак не може бути пустим")
    private String registrationNumber;

    @NotBlank
    private String engineNumber;

    @NotNull
    @Min(value = 0, message = "Пробіг не може бути від'ємним")
    private Integer mileage;

    @NotNull
    private FuelType fuelType;

    @NotNull
    @Min(1000)
    private Integer maintenanceIntervalKm;

    private Integer lastMaintenanceMileage;
}
