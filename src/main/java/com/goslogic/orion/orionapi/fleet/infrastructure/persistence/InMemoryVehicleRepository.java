package com.goslogic.orion.orionapi.fleet.infrastructure.persistence;

import com.goslogic.orion.orionapi.fleet.domain.model.Vehicle;
import com.goslogic.orion.orionapi.fleet.domain.model.VehicleStatus;
import com.goslogic.orion.orionapi.fleet.domain.repository.VehicleRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryVehicleRepository implements VehicleRepository {

    private final Map<Long, Vehicle> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @PostConstruct
    void seed() {
        Vehicle v1 = new Vehicle(sequence.getAndIncrement(), 1L, 1L,
                "ABC-123", "Volvo", "FH16", 2022, new BigDecimal("15.0"));
        Vehicle v2 = new Vehicle(sequence.getAndIncrement(), 1L, 1L,
                "XYZ-456", "Mercedes", "Actros", 2021, new BigDecimal("12.5"));
        store.put(v1.getId(), v1);
        store.put(v2.getId(), v2);
    }

    @Override
    public Vehicle save(Vehicle vehicle) {
        if (vehicle.getId() == null) {
            vehicle.setId(sequence.getAndIncrement());
        }
        store.put(vehicle.getId(), vehicle);
        return vehicle;
    }

    @Override
    public Optional<Vehicle> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Vehicle> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Vehicle> findByTenantId(Long tenantId) {
        return store.values().stream()
                .filter(v -> v.getTenantId().equals(tenantId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Vehicle> findByStatus(VehicleStatus status) {
        return store.values().stream()
                .filter(v -> v.getStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    @Override
    public boolean existsByPlate(String plate) {
        return store.values().stream()
                .anyMatch(v -> v.getPlate().equalsIgnoreCase(plate));
    }
}
