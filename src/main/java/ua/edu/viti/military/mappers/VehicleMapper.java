package ua.edu.viti.military.mappers;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.edu.viti.military.entity.Vehicle;
import ua.edu.viti.military.dto.VehicleDTO;
import ua.edu.viti.military.dto.VehicleResponseDTO;


@Mapper(componentModel = "spring")
public interface VehicleMapper {
    // --- Entity -> Response DTO ---
    @Mapping(source = "category.name", target = "categoryName")
    @Mapping(target = "maintenanceRequired", expression = "java(vehicle.isMaintenanceRequired())")
    VehicleResponseDTO toDto(Vehicle vehicle);

    // --- Request DTO -> Entity ---
    @Mapping(target = "category", ignore = true)        // Встановлюємо в Service через ID
    @Mapping(target = "id", ignore = true)              // Генерує база
    @Mapping(target = "assignments", ignore = true)     // Список пустий
    @Mapping(target = "version", ignore = true)         // Для Optimistic Locking
    @Mapping(target = "createdDate", ignore = true)     // Для Audit
    @Mapping(target = "lastModifiedDate", ignore = true)// Для Audit

    // Якщо ви хочете дозволити вводити дату останнього ТО при створенні,
    // то приберіть ignore для lastMaintenanceDate. Якщо ні - залиште як є.
    @Mapping(target = "lastMaintenanceDate", ignore = true)
    @Mapping(target = "lastMaintenanceMileage", ignore = true)

    Vehicle toEntity(VehicleDTO dto);
}
