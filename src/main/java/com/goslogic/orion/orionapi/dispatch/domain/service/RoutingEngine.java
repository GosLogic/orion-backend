package com.goslogic.orion.orionapi.dispatch.domain.service;

import com.goslogic.orion.orionapi.dispatch.domain.model.Location;
import com.goslogic.orion.orionapi.dispatch.domain.model.TripStop;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * RoutingEngine — Domain Service (Business Component in C4).
 * Calculates the optimal ordering of stops based on a nearest-neighbor
 * heuristic using Euclidean distance from the origin (0,0 reference point).
 * In production, replace with a proper routing algorithm or Google Maps Routes API.
 */
@Component
public class RoutingEngine {

    public List<TripStop> optimize(List<TripStop> stops, Map<Long, Location> locationIndex) {
        if (stops == null || stops.isEmpty()) {
            return List.of();
        }

        List<TripStop> sorted = new ArrayList<>(stops);
        sorted.sort(Comparator.comparingDouble(stop -> {
            Location loc = locationIndex.get(stop.getLocationId());
            if (loc == null) return Double.MAX_VALUE;
            return euclideanDistance(0, 0, loc.getLatitude(), loc.getLongitude());
        }));

        for (int i = 0; i < sorted.size(); i++) {
            sorted.get(i).setStopOrder(i + 1);
        }
        return sorted;
    }

    private double euclideanDistance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
