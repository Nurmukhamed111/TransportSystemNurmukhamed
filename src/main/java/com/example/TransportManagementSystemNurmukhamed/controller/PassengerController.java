package com.example.TransportManagementSystemNurmukhamed.controller;

import com.example.TransportManagementSystemNurmukhamed.model.Passenger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    private final List<Passenger> passengerList = new ArrayList<>();
    private long idCounter = 1;

    public PassengerController() {
        passengerList.add(new Passenger(idCounter++, "Алибек", "Джаксыбеков", "alibek@mail.kz", "+77011234567", "MONTHLY"));
        passengerList.add(new Passenger(idCounter++, "Айгерим", "Нурланова", "aigerim@mail.kz", "+77029876543", "STUDENT"));
        passengerList.add(new Passenger(idCounter++, "Данияр", "Сейтжанов", "daniyar@mail.kz", "+77031112233", "SINGLE"));
    }

    @GetMapping
    public ResponseEntity<List<Passenger>> getAllPassengers() {
        return ResponseEntity.ok(passengerList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getPassengerById(@PathVariable Long id) {
        Optional<Passenger> passenger = passengerList.stream().filter(p -> p.getId().equals(id)).findFirst();
        return passenger.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Passenger> createPassenger(@RequestBody Passenger passenger) {
        passenger.setId(idCounter++);
        passengerList.add(passenger);
        return ResponseEntity.status(HttpStatus.CREATED).body(passenger);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Passenger> updatePassenger(@PathVariable Long id, @RequestBody Passenger updatedPassenger) {
        for (int i = 0; i < passengerList.size(); i++) {
            if (passengerList.get(i).getId().equals(id)) {
                updatedPassenger.setId(id);
                passengerList.set(i, updatedPassenger);
                return ResponseEntity.ok(updatedPassenger);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePassenger(@PathVariable Long id) {
        boolean removed = passengerList.removeIf(p -> p.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("Пассажир с ID " + id + " успешно удалён.");
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/ticket/{ticketType}")
    public ResponseEntity<List<Passenger>> getPassengersByTicketType(@PathVariable String ticketType) {
        List<Passenger> result = passengerList.stream()
                .filter(p -> p.getTicketType().equalsIgnoreCase(ticketType))
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/count")
    public ResponseEntity<String> getPassengersCount() {
        return ResponseEntity.ok("Общее количество пассажиров: " + passengerList.size());
    }
}
