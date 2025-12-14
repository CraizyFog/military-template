package ua.edu.viti.military.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.Driver;
@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
}