package com.goslogic.orion.orionapi.dispatch.services.impl;

import com.goslogic.orion.orionapi.dispatch.domain.model.Location;
import com.goslogic.orion.orionapi.dispatch.domain.model.RouteSheet;
import com.goslogic.orion.orionapi.dispatch.domain.model.TripStop;
import com.goslogic.orion.orionapi.dispatch.domain.repository.LocationRepository;
import com.goslogic.orion.orionapi.dispatch.domain.repository.RouteSheetRepository;
import com.goslogic.orion.orionapi.dispatch.domain.service.RoutingEngine;
import com.goslogic.orion.orionapi.dispatch.services.DispatchBusinessService;
import com.goslogic.orion.orionapi.shared.domain.NotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class DispatchBusinessServiceImpl implements DispatchBusinessService {

    private final RouteSheetRepository routeSheetRepository;
    private final LocationRepository locationRepository;
    private final RoutingEngine routingEngine;
    private final AtomicLong stopSequence = new AtomicLong(1);

    public DispatchBusinessServiceImpl(RouteSheetRepository routeSheetRepository,
                                        LocationRepository locationRepository,
                                        RoutingEngine routingEngine) {
        this.routeSheetRepository = routeSheetRepository;
        this.locationRepository = locationRepository;
        this.routingEngine = routingEngine;
    }

    @Override
    public RouteSheet createRouteSheet(Long tenantId, LocalDate date, Long vehicleId, Long driverId) {
        RouteSheet sheet = new RouteSheet(null, tenantId, date, vehicleId, driverId);
        return routeSheetRepository.save(sheet);
    }

    @Override
    public RouteSheet findById(Long id) {
        return routeSheetRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("RouteSheet", id));
    }

    @Override
    public List<RouteSheet> findAll() {
        return routeSheetRepository.findAll();
    }

    @Override
    public RouteSheet updateRouteSheet(Long id, LocalDate date, Long vehicleId, Long driverId) {
        RouteSheet sheet = findById(id);
        sheet.setDate(date);
        sheet.setVehicleId(vehicleId);
        sheet.setDriverId(driverId);
        return routeSheetRepository.save(sheet);
    }

    @Override
    public RouteSheet addStop(Long routeSheetId, Long locationId) {
        RouteSheet sheet = findById(routeSheetId);
        locationRepository.findById(locationId)
                .orElseThrow(() -> new NotFoundException("Location", locationId));
        int order = sheet.getStops().size() + 1;
        TripStop stop = new TripStop(stopSequence.getAndIncrement(), routeSheetId, locationId, order);
        sheet.getStops().add(stop);
        return routeSheetRepository.save(sheet);
    }

    @Override
    public RouteSheet optimizeRoute(Long routeSheetId) {
        RouteSheet sheet = findById(routeSheetId);
        Map<Long, Location> locationIndex = locationRepository.findAll().stream()
                .collect(Collectors.toMap(Location::getId, l -> l));
        List<TripStop> optimized = routingEngine.optimize(sheet.getStops(), locationIndex);
        sheet.setStops(optimized);
        return routeSheetRepository.save(sheet);
    }

    @Override
    public void delete(Long id) {
        if (!routeSheetRepository.existsById(id)) {
            throw new NotFoundException("RouteSheet", id);
        }
        routeSheetRepository.deleteById(id);
    }
}
