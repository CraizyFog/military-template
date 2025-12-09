package ua.edu.viti.military.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.viti.military.entity.Driver;
import ua.edu.viti.military.entity.VehicleCategory;
import ua.edu.viti.military.mappers.DriverMapper;
import ua.edu.viti.military.repositories.DriverRepository;
import ua.edu.viti.military.repositories.VehicleCategoryRepository;
import ua.edu.viti.military.dto.DriverDTO;
import ua.edu.viti.military.dto.DriverResponseDTO;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository driverRepository;
    private final VehicleCategoryRepository categoryRepository;
    private final DriverMapper driverMapper;

    @Transactional
    public DriverResponseDTO createDriver(DriverDTO request) {
        Driver driver = driverMapper.toEntity(request);

        // Знаходимо всі категорії за їх ID
        List<VehicleCategory> categories = categoryRepository.findAllById(request.getCategoryIds());
        if (categories.isEmpty()) {
            throw new RuntimeException("Не вказано жодної коректної категорії");
        }

        driver.setOpenedCategories(new HashSet<>(categories));

        return driverMapper.toDto(driverRepository.save(driver));
    }

    public List<DriverResponseDTO> getAllDrivers() {
        return driverRepository.findAll().stream()
                .map(driverMapper::toDto)
                .collect(Collectors.toList());
    }
}
