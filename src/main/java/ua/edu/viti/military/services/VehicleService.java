package ua.edu.viti.military.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.VehicleDTO;
import ua.edu.viti.military.dto.VehicleResponseDTO;
import ua.edu.viti.military.entity.Vehicle;
import ua.edu.viti.military.entity.VehicleCategory;
import ua.edu.viti.military.mappers.VehicleMapper;
import ua.edu.viti.military.repositories.VehicleCategoryRepository;
import ua.edu.viti.military.repositories.VehicleRepository;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleCategoryRepository categoryRepository;
    private final VehicleMapper vehicleMapper;

    // 1. СТВОРЕННЯ: Очищаємо кеш списків, бо дані змінилися
    @Transactional
    @CacheEvict(value = "vehiclesList", allEntries = true)
    public VehicleResponseDTO createVehicle(VehicleDTO request) {
        log.info("Creating new vehicle to DB (Cache evicted)");
        Vehicle vehicle = vehicleMapper.toEntity(request);

        VehicleCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        vehicle.setCategory(category);

        return vehicleMapper.toDto(vehicleRepository.save(vehicle));
    }

    // 2. ОТРИМАННЯ ВСІХ: Кешуємо результат у "vehiclesList"
    @Cacheable(value = "vehiclesList")
    public List<VehicleResponseDTO> getAllVehicles() {
        log.info("Getting all vehicles from Database..."); // Цей лог буде тільки 1 раз на 10 хв
        return vehicleRepository.findAll().stream()
                .map(vehicleMapper::toDto)
                .collect(Collectors.toList());
    }

    // 3. ОТРИМАННЯ ОДНОГО: Кешуємо конкретну машину по ID
    @Cacheable(value = "vehicle", key = "#id")
    public VehicleResponseDTO getVehicleById(Long id) {
        log.info("Getting vehicle {} from Database...", id);
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Техніка не знайдена"));
        return vehicleMapper.toDto(vehicle);
    }

}
