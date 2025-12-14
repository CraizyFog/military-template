package ua.edu.viti.military.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.Driver;
import ua.edu.viti.military.entity.VehicleAssignment;
@Repository
public interface VehicleAssignmentRepository extends JpaRepository<VehicleAssignment, Long> {
    boolean existsByDriverAndReturnedAtIsNull(Driver driver);

}