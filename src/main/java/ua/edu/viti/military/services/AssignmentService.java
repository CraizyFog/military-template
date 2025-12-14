package ua.edu.viti.military.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.viti.military.entity.Driver;
import ua.edu.viti.military.entity.Vehicle;
import ua.edu.viti.military.entity.VehicleAssignment;
import ua.edu.viti.military.exceptions.BusinessRuleException;
import ua.edu.viti.military.exceptions.DriverIncompatibleException;
import ua.edu.viti.military.exceptions.MaintenanceOverdueException;
import ua.edu.viti.military.mappers.AssignmentMapper;
import ua.edu.viti.military.repositories.DriverRepository;
import ua.edu.viti.military.repositories.VehicleAssignmentRepository;
import ua.edu.viti.military.repositories.VehicleRepository;
import ua.edu.viti.military.dto.AssignmentResponseDTO;
import ua.edu.viti.military.dto.CompleteAssignmentDTO;
import ua.edu.viti.military.dto.CreateAssignmentDTO;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AssignmentService {
    private final VehicleRepository vehicleRepo;
    private final DriverRepository driverRepo;
    private final VehicleAssignmentRepository assignmentRepo;
    private final AssignmentMapper assignmentMapper;

    @Transactional
    public AssignmentResponseDTO createAssignment(CreateAssignmentDTO request) {
        Vehicle vehicle = vehicleRepo.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));
        Driver driver = driverRepo.findById(request.getDriverId())
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        validateDriverIsActive(driver);
        validateDriverIsNotBusy(driver);
        validateVehicleMaintenance(vehicle);
        validateDriverCategoryCompatibility(driver, vehicle);

        VehicleAssignment assignment = VehicleAssignment.builder()
                .vehicle(vehicle)
                .driver(driver)
                .assignedAt(LocalDateTime.now())
                .startMileage(vehicle.getMileage())
                .build();

        VehicleAssignment savedAssignment = assignmentRepo.save(assignment);
        return assignmentMapper.toDto(savedAssignment);
    }

    @Transactional
    public AssignmentResponseDTO completeAssignment(Long assignmentId, CompleteAssignmentDTO request) {
        VehicleAssignment assignment = assignmentRepo.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        if (assignment.getReturnedAt() != null) {
            throw new BusinessRuleException("Цей виїзд вже закрито.");
        }

        assignment.setReturnedAt(LocalDateTime.now());
        assignment.setEndMileage(request.getEndMileage());

        Vehicle vehicle = assignment.getVehicle();
        vehicle.setMileage(request.getEndMileage());
        vehicleRepo.save(vehicle);

        return assignmentMapper.toDto(assignmentRepo.save(assignment));
    }


    private void validateDriverIsActive(Driver driver) {
        if (!driver.isActive()) {
            throw new BusinessRuleException("Водій " + driver.getLastName() + " деактивований.");
        }
    }

    private void validateDriverIsNotBusy(Driver driver) {
        if (assignmentRepo.existsByDriverAndReturnedAtIsNull(driver)) {
            throw new BusinessRuleException("Водій вже виконує інше завдання.");
        }
    }

    private void validateVehicleMaintenance(Vehicle vehicle) {
        int mileageSinceService = vehicle.getMileage() -
                (vehicle.getLastMaintenanceMileage() != null ? vehicle.getLastMaintenanceMileage() : 0);

        if (mileageSinceService > vehicle.getMaintenanceIntervalKm()) {
            throw new MaintenanceOverdueException(vehicle.getRegistrationNumber());
        }
    }

    private void validateDriverCategoryCompatibility(Driver driver, Vehicle vehicle) {
        if (!driver.getOpenedCategories().contains(vehicle.getCategory())) {
            throw new DriverIncompatibleException(
                    driver.getLastName(),
                    vehicle.getCategory().getName()
            );
        }
    }
}
