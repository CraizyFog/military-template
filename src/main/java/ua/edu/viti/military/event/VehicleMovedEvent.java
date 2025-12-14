package ua.edu.viti.military.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

@Getter
public class VehicleMovedEvent extends ApplicationEvent {
    private final String registrationNumber;
    private final String toLocation;
    private final Integer distanceKm;

    public VehicleMovedEvent(Object source, String registrationNumber, String toLocation, Integer distanceKm) {
        super(source);
        this.registrationNumber = registrationNumber;
        this.toLocation = toLocation;
        this.distanceKm = distanceKm;
    }
}
