package ua.edu.viti.military.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.Vehicle;
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}