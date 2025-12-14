package ua.edu.viti.military.services;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import ua.edu.viti.military.entity.MovementLog;
import ua.edu.viti.military.entity.Vehicle;
import ua.edu.viti.military.repositories.MovementLogRepository;
import ua.edu.viti.military.repositories.VehicleRepository;
import org.springframework.context.ApplicationEventPublisher;
import ua.edu.viti.military.event.VehicleMovedEvent;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class MovementService {
    private final VehicleRepository vehicleRepo;
    private final MovementLogRepository movementLogRepo;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public void moveConvoy(Long vehicleId1, Long vehicleId2, String destination) {
        log.info("--- Початок руху колони ---");

        moveSingleVehicle(vehicleId1, destination);

        moveSingleVehicle(vehicleId2, destination);

        log.info("--- Колона прибула успішно ---");
    }
    @Transactional(propagation = Propagation.REQUIRED)
    public void moveSingleVehicle(Long vehicleId, String to) {
        Vehicle vehicle = vehicleRepo.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        vehicle.setMileage(vehicle.getMileage() + 10);
        vehicleRepo.save(vehicle);

        MovementLog logEntry = MovementLog.builder()
                .vehicle(vehicle)
                .fromLocation("Base")
                .toLocation(to)
                .startTime(LocalDateTime.now())
                .distanceKm(10)
                .build();

        movementLogRepo.save(logEntry);

        eventPublisher.publishEvent(new VehicleMovedEvent(
                this,
                vehicle.getRegistrationNumber(),
                to,
                10 // distance
        ));

        log.info("Vehicle {} moved to {}", vehicle.getRegistrationNumber(), to);
    }


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logCriticalEvent(String message) {
        // Уявіть, що тут ми пишемо в таблицю ErrorLogs
        log.error("CRITICAL EVENT SAVED TO DB: {}", message);
    }

}
