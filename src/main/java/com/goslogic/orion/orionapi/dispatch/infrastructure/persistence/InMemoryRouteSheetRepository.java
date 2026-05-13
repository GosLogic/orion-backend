package com.goslogic.orion.orionapi.dispatch.infrastructure.persistence;

import com.goslogic.orion.orionapi.dispatch.domain.model.RouteSheet;
import com.goslogic.orion.orionapi.dispatch.domain.repository.RouteSheetRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryRouteSheetRepository implements RouteSheetRepository {

    private final Map<Long, RouteSheet> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public RouteSheet save(RouteSheet routeSheet) {
        if (routeSheet.getId() == null) {
            routeSheet.setId(sequence.getAndIncrement());
        }
        store.put(routeSheet.getId(), routeSheet);
        return routeSheet;
    }

    @Override
    public Optional<RouteSheet> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<RouteSheet> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<RouteSheet> findByTenantId(Long tenantId) {
        return store.values().stream()
                .filter(r -> r.getTenantId().equals(tenantId))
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
