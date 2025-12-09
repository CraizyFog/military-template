package ua.edu.viti.military.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.edu.viti.military.entity.VehicleAssignment;
import ua.edu.viti.military.dto.AssignmentResponseDTO;

@Mapper(componentModel = "spring")
public interface AssignmentMapper {
    @Mapping(source = "vehicle.registrationNumber", target = "vehicleRegNumber")
    @Mapping(target = "driverName", expression = "java(assignment.getDriver().getFirstName() + \" \" + assignment.getDriver().getLastName())")
    @Mapping(target = "distanceDriven", expression = "java(calculateDistance(assignment))")
    @Mapping(target = "status", expression = "java(assignment.getReturnedAt() == null ? \"ACTIVE\" : \"COMPLETED\")")
    AssignmentResponseDTO toDto(VehicleAssignment assignment);

    // Логіка розрахунку дистанції прямо в маппері
    default Integer calculateDistance(VehicleAssignment assignment) {
        if (assignment.getEndMileage() == null || assignment.getStartMileage() == null) {
            return 0;
        }
        return assignment.getEndMileage() - assignment.getStartMileage();
    }
}
