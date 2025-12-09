package ua.edu.viti.military.mappers;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.edu.viti.military.entity.Vehicle;
import ua.edu.viti.military.dto.VehicleDTO;
import ua.edu.viti.military.dto.VehicleResponseDTO;


@Mapper(componentModel = "spring")
public interface VehicleMapper {
    @Mapping(source = "category.name", target = "categoryName")
    @Mapping(target = "maintenanceRequired", expression = "java(vehicle.isMaintenanceRequired())")
    VehicleResponseDTO toDto(Vehicle vehicle);
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "id", ignore = true) // ID генерується базою
    @Mapping(target = "assignments", ignore = true)
    @Mapping(target = "lastMaintenanceDate", ignore = true)
    @Mapping(target = "lastMaintenanceMileage", ignore = true)
    Vehicle toEntity(VehicleDTO dto);
}
