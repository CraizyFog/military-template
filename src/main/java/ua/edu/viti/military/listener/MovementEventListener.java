package ua.edu.viti.military.listener;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import ua.edu.viti.military.event.VehicleMovedEvent;

@Component
@Slf4j
public class MovementEventListener {
    private final Counter movementCounter;

    // Реєструємо метрику в конструкторі
    public MovementEventListener(MeterRegistry registry) {
        this.movementCounter = Counter.builder("military.vehicle.moves")
                .description("Total number of vehicle movements")
                .tag("type", "convoy") // Можна додавати теги для графіків
                .register(registry);
    }

    @Async // <--- Цей метод виконається в окремому потоці!
    @EventListener
    public void handleVehicleMoved(VehicleMovedEvent event) throws InterruptedException {
        // Імітація важкої роботи (наприклад, відправка звіту в Генштаб)
        Thread.sleep(2000);

        // Збільшуємо лічильник метрики
        movementCounter.increment();

        log.info("EVENT RECEIVED: Vehicle {} arrived at {}. Total moves: {}",
                event.getRegistrationNumber(),
                event.getToLocation(),
                movementCounter.count());
    }
}
