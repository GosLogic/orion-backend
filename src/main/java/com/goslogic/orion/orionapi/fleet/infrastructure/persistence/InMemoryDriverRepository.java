package com.goslogic.orion.orionapi.fleet.infrastructure.persistence;

import com.goslogic.orion.orionapi.fleet.domain.model.Driver;
import com.goslogic.orion.orionapi.fleet.domain.repository.DriverRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryDriverRepository implements DriverRepository {

    private final Map<Long, Driver> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @PostConstruct
    void seed() {
        Driver d1 = new Driver(sequence.getAndIncrement(), 1L, 1L, "Q0001234560", "A-IIIc");
        store.put(d1.getId(), d1);
    }

    @Override
    public Driver save(Driver driver) {
        if (driver.getId() == null) {
            driver.setId(sequence.getAndIncrement());
        }
        store.put(driver.getId(), driver);
        return driver;
    }

    @Override
    public Optional<Driver> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Driver> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Driver> findByTenantId(Long tenantId) {
        return store.values().stream()
                .filter(d -> d.getTenantId().equals(tenantId))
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
}
