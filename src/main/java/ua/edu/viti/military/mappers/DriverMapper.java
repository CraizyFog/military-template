package ua.edu.viti.military.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ua.edu.viti.military.entity.Driver;
import ua.edu.viti.military.entity.VehicleCategory;
import ua.edu.viti.military.dto.DriverDTO;
import ua.edu.viti.military.dto.DriverResponseDTO;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface DriverMapper {
    // Entity -> Response DTO
    @Mapping(target = "fullName", expression = "java(driver.getFirstName() + \" \" + driver.getLastName())")
    @Mapping(source = "openedCategories", target = "openedCategories", qualifiedByName = "mapCategoriesToStrings")
    DriverResponseDTO toDto(Driver driver);

    // Request DTO -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "openedCategories", ignore = true) // Категорії сетапимо в сервісі по ID
    @Mapping(target = "active", constant = "true") // Новий водій завжди активний
    Driver toEntity(DriverDTO dto);

    @Named("mapCategoriesToStrings")
    default List<String> mapCategoriesToStrings(Set<VehicleCategory> categories) {
        if (categories == null) return List.of();
        return categories.stream()
                .map(VehicleCategory::getName)
                .collect(Collectors.toList());
    }
}
