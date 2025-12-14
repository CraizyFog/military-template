package ua.edu.viti.military.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.MovementLog;
@Repository
public interface MovementLogRepository extends JpaRepository<MovementLog, Long> {
}