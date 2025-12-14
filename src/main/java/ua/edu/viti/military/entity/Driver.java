package ua.edu.viti.military.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Set;

import java.util.List;

@Entity
@Table(name = "drivers")
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Driver extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private boolean isActive = true;

    @ManyToMany
    @JoinTable(
            name = "driver_categories",
            joinColumns = @JoinColumn(name = "driver_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<VehicleCategory> openedCategories;

    @OneToMany(mappedBy = "driver")
    @ToString.Exclude
    private List<VehicleAssignment> assignments;


}
