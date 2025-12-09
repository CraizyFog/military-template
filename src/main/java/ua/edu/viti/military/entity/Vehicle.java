package ua.edu.viti.military.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "registrationNumber", nullable = false, unique = true)
    private String registrationNumber;

    @Column(name = "mileage", nullable = false, unique = false)
    private int mileage;

    @Column(name = "engineNumber",nullable = false, unique = true)
    private int engineNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "fuelType",nullable = false, unique = true)
    private FuelType fuelType;

    @Column(name = "maintenanceIntervalKm",nullable = false, unique = false)
    private int maintenanceIntervalKm;

    @Column(name = "last_maintenance_date")
    private LocalDate lastMaintenanceDate;

    @Column(name = "last_maintenance_mileage")
    private Integer lastMaintenanceMileage;

    @OneToMany(mappedBy = "vehicle")
    @ToString.Exclude
    private List<VehicleAssignment> assignments;

    @ManyToOne(fetch = FetchType.EAGER)
    private VehicleCategory category;

    public boolean isMaintenanceRequired() {
        if (lastMaintenanceMileage == null) return true;
        return (mileage - lastMaintenanceMileage) >= maintenanceIntervalKm;
    }
}
