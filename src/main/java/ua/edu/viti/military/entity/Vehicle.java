package ua.edu.viti.military.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
// @Data краще не використовувати з JPA сутностями (проблеми з hashCode/equals/toString),
// краще окремо @Getter @Setter @ToString
@ToString(callSuper = true)
public class Vehicle extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    // ВИПРАВЛЕННЯ 1: snake_case для імен колонок в PostgreSQL
    @Column(name = "registration_number", nullable = false, unique = true)
    private String registrationNumber;

    @Column(name = "mileage", nullable = false)
    private int mileage;

    // ВИПРАВЛЕННЯ 2: Тип String (це вірно), але ім'я колонки engine_number
    @Column(name = "engine_number", nullable = false, unique = true)
    private String engineNumber;

    @Enumerated(EnumType.STRING)
    // ВИПРАВЛЕННЯ 3: unique = false! Інакше ви зможете створити лише одну машину на "DIESEL"
    @Column(name = "fuel_type", nullable = false, unique = false)
    private FuelType fuelType;

    @Column(name = "maintenance_interval_km", nullable = false)
    private int maintenanceIntervalKm;

    @Column(name = "last_maintenance_date")
    private LocalDate lastMaintenanceDate;

    @Column(name = "last_maintenance_mileage")
    private Integer lastMaintenanceMileage;

    @OneToMany(mappedBy = "vehicle")
    @ToString.Exclude
    private List<VehicleAssignment> assignments;

    @ManyToOne(fetch = FetchType.EAGER)
    // ВИПРАВЛЕННЯ 4: Явно вказати колонку для зв'язку (це вирішить проблему з category_id)
    @JoinColumn(name = "category_id")
    private VehicleCategory category;

    public boolean isMaintenanceRequired() {
        if (lastMaintenanceMileage == null) return true;
        return (mileage - lastMaintenanceMileage) >= maintenanceIntervalKm;
    }
}
