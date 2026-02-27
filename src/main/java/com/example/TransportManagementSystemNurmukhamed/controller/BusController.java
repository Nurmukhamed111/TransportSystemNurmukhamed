package com.example.TransportManagementSystemNurmukhamed.controller;

import com.example.TransportManagementSystemNurmukhamed.model.Bus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * BusController — контроллер для управления автобусами.
 * Разработан: Нурмухамед
 */
@RestController
@RequestMapping("/api/buses")
public class BusController {

    private final List<Bus> busList = new ArrayList<>();
    private long idCounter = 1;

    public BusController() {
        busList.add(new Bus(idCounter++, "101", "Mercedes-Benz Citaro", 80, "ACTIVE"));
        busList.add(new Bus(idCounter++, "202", "MAN Lion's City", 75, "ACTIVE"));
        busList.add(new Bus(idCounter++, "303", "Volvo 7900", 60, "MAINTENANCE"));
    }

    /**
     * GET /api/buses
     * Получить список всех автобусов
     */
    @GetMapping
    public ResponseEntity<List<Bus>> getAllBuses() {
        return ResponseEntity.ok(busList);
    }

    /**
     * GET /api/buses/{id}
     * Получить автобус по ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Bus> getBusById(@PathVariable Long id) {
        Optional<Bus> bus = busList.stream().filter(b -> b.getId().equals(id)).findFirst();
        return bus.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /api/buses
     * Добавить новый автобус
     */
    @PostMapping
    public ResponseEntity<Bus> createBus(@RequestBody Bus bus) {
        bus.setId(idCounter++);
        busList.add(bus);
        return ResponseEntity.status(HttpStatus.CREATED).body(bus);
    }

    /**
     * PUT /api/buses/{id}
     * Обновить данные автобуса по ID
     */
    @PutMapping("/{id}")
    public ResponseEntity<Bus> updateBus(@PathVariable Long id, @RequestBody Bus updatedBus) {
        for (int i = 0; i < busList.size(); i++) {
            if (busList.get(i).getId().equals(id)) {
                updatedBus.setId(id);
                busList.set(i, updatedBus);
                return ResponseEntity.ok(updatedBus);
            }
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * DELETE /api/buses/{id}
     * Удалить автобус по ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBus(@PathVariable Long id) {
        boolean removed = busList.removeIf(b -> b.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("Автобус с ID " + id + " успешно удалён.");
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * GET /api/buses/status/{status}
     * Получить автобусы по статусу (ACTIVE, INACTIVE, MAINTENANCE)
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Bus>> getBusesByStatus(@PathVariable String status) {
        List<Bus> result = busList.stream()
                .filter(b -> b.getStatus().equalsIgnoreCase(status))
                .toList();
        return ResponseEntity.ok(result);
    }

    /**
     * PATCH /api/buses/{id}/status
     * Изменить статус автобуса
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Bus> updateBusStatus(@PathVariable Long id, @RequestParam String status) {
        Optional<Bus> busOpt = busList.stream().filter(b -> b.getId().equals(id)).findFirst();
        if (busOpt.isPresent()) {
            busOpt.get().setStatus(status.toUpperCase());
            return ResponseEntity.ok(busOpt.get());
        }
        return ResponseEntity.notFound().build();
    }
}
