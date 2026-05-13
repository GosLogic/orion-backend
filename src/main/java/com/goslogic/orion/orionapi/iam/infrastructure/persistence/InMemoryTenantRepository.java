package com.goslogic.orion.orionapi.iam.infrastructure.persistence;

import com.goslogic.orion.orionapi.iam.domain.model.Tenant;
import com.goslogic.orion.orionapi.iam.domain.model.TenantStatus;
import com.goslogic.orion.orionapi.iam.domain.repository.TenantRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryTenantRepository implements TenantRepository {

    private final Map<Long, Tenant> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @PostConstruct
    void seed() {
        Tenant demo = new Tenant(sequence.getAndIncrement(), "Orion Demo Corp", "20123456789");
        demo.setStatus(TenantStatus.ACTIVE);
        store.put(demo.getId(), demo);
    }

    @Override
    public Tenant save(Tenant tenant) {
        if (tenant.getId() == null) {
            tenant.setId(sequence.getAndIncrement());
        }
        store.put(tenant.getId(), tenant);
        return tenant;
    }

    @Override
    public Optional<Tenant> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Tenant> findAll() {
        return new ArrayList<>(store.values());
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
