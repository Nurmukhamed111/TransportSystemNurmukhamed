package com.example.TransportManagementSystemNurmukhamed.controller;

import com.example.TransportManagementSystemNurmukhamed.model.TransportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * TransportServiceController — контроллер для управления транспортными маршрутами.
 * Разработан: Нурмухамед
 */
@RestController
@RequestMapping("/api/services")
public class TransportServiceController {

    private final List<TransportService> serviceList = new ArrayList<>();
    private long idCounter = 1;

    public TransportServiceController() {
        serviceList.add(new TransportService(idCounter++, "Маршрут Алматы-Астана", "Алматы", "Астана", "08:00", "16:00", 4500.0));
        serviceList.add(new TransportService(idCounter++, "Маршрут Астана-Шымкент", "Астана", "Шымкент", "09:30", "19:00", 5200.0));
        serviceList.add(new TransportService(idCounter++, "Маршрут Алматы-Актобе", "Алматы", "Актобе", "07:00", "22:00", 6800.0));
    }

    /**
     * GET /api/services
     * Получить все транспортные маршруты
     */
    @GetMapping
    public ResponseEntity<List<TransportService>> getAllServices() {
        return ResponseEntity.ok(serviceList);
    }

    /**
     * GET /api/services/{id}
     * Получить маршрут по ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<TransportService> getServiceById(@PathVariable Long id) {
        Optional<TransportService> service = serviceList.stream().filter(s -> s.getId().equals(id)).findFirst();
        return service.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /api/services
     * Создать новый транспортный маршрут
     */
    @PostMapping
    public ResponseEntity<TransportService> createService(@RequestBody TransportService service) {
        service.setId(idCounter++);
        serviceList.add(service);
        return ResponseEntity.status(HttpStatus.CREATED).body(service);
    }

    /**
     * PUT /api/services/{id}
     * Обновить данные маршрута по ID
     */
    @PutMapping("/{id}")
    public ResponseEntity<TransportService> updateService(@PathVariable Long id, @RequestBody TransportService updatedService) {
        for (int i = 0; i < serviceList.size(); i++) {
            if (serviceList.get(i).getId().equals(id)) {
                updatedService.setId(id);
                serviceList.set(i, updatedService);
                return ResponseEntity.ok(updatedService);
            }
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * DELETE /api/services/{id}
     * Удалить маршрут по ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteService(@PathVariable Long id) {
        boolean removed = serviceList.removeIf(s -> s.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("Маршрут с ID " + id + " успешно удалён.");
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * GET /api/services/route?from=Алматы&to=Астана
     * Найти маршрут по направлению
     */
    @GetMapping("/route")
    public ResponseEntity<List<TransportService>> getServicesByRoute(
            @RequestParam String from,
            @RequestParam String to) {
        List<TransportService> result = serviceList.stream()
                .filter(s -> s.getRouteFrom().equalsIgnoreCase(from) && s.getRouteTo().equalsIgnoreCase(to))
                .toList();
        if (result.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/services/cheap?maxPrice=5000
     * Найти маршруты дешевле указанной цены
     */
    @GetMapping("/cheap")
    public ResponseEntity<List<TransportService>> getCheapServices(@RequestParam double maxPrice) {
        List<TransportService> result = serviceList.stream()
                .filter(s -> s.getPrice() <= maxPrice)
                .toList();
        return ResponseEntity.ok(result);
    }
}
