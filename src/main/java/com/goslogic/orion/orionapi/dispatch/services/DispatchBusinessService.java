package com.goslogic.orion.orionapi.dispatch.services;

import com.goslogic.orion.orionapi.dispatch.domain.model.RouteSheet;
import com.goslogic.orion.orionapi.dispatch.domain.model.TripStop;

import java.time.LocalDate;
import java.util.List;

public interface DispatchBusinessService {
    RouteSheet createRouteSheet(Long tenantId, LocalDate date, Long vehicleId, Long driverId);
    RouteSheet findById(Long id);
    List<RouteSheet> findAll();
    RouteSheet updateRouteSheet(Long id, LocalDate date, Long vehicleId, Long driverId);
    RouteSheet addStop(Long routeSheetId, Long locationId);
    RouteSheet optimizeRoute(Long routeSheetId);
    void delete(Long id);
}
