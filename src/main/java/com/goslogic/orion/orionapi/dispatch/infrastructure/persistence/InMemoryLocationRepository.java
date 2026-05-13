package com.goslogic.orion.orionapi.dispatch.infrastructure.persistence;

import com.goslogic.orion.orionapi.dispatch.domain.model.Location;
import com.goslogic.orion.orionapi.dispatch.domain.repository.LocationRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryLocationRepository implements LocationRepository {

    private final Map<Long, Location> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @PostConstruct
    void seed() {
        Location l1 = new Location(sequence.getAndIncrement(), 1L, "Almacén Central",
                "Av. Industrial 123, Lima", -12.0464, -77.0428);
        Location l2 = new Location(sequence.getAndIncrement(), 1L, "Cliente Norte",
                "Av. Túpac Amaru 500, Lima", -11.9800, -77.0750);
        Location l3 = new Location(sequence.getAndIncrement(), 1L, "Cliente Sur",
                "Panamericana Sur Km 15, Lima", -12.1800, -76.9800);
        store.put(l1.getId(), l1);
        store.put(l2.getId(), l2);
        store.put(l3.getId(), l3);
    }

    @Override
    public Location save(Location location) {
        if (location.getId() == null) {
            location.setId(sequence.getAndIncrement());
        }
        store.put(location.getId(), location);
        return location;
    }

    @Override
    public Optional<Location> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Location> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Location> findByTenantId(Long tenantId) {
        return store.values().stream()
                .filter(l -> l.getTenantId().equals(tenantId))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
