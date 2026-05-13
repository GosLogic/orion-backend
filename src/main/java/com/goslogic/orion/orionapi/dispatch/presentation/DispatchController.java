package com.goslogic.orion.orionapi.dispatch.presentation;

import com.goslogic.orion.orionapi.dispatch.presentation.dto.*;
import com.goslogic.orion.orionapi.dispatch.services.DispatchBusinessService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/dispatch")
public class DispatchController {

    private final DispatchBusinessService dispatchService;

    public DispatchController(DispatchBusinessService dispatchService) {
        this.dispatchService = dispatchService;
    }

    @GetMapping("/route-sheets")
    public ResponseEntity<List<RouteSheetResponse>> getAll() {
        List<RouteSheetResponse> list = dispatchService.findAll().stream()
                .map(RouteSheetResponse::from).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/route-sheets/{id}")
    public ResponseEntity<RouteSheetResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(RouteSheetResponse.from(dispatchService.findById(id)));
    }

    @PostMapping("/route-sheets")
    public ResponseEntity<RouteSheetResponse> create(@Valid @RequestBody RouteSheetRequest req) {
        RouteSheetResponse resp = RouteSheetResponse.from(
                dispatchService.createRouteSheet(req.tenantId(), req.date(), req.vehicleId(), req.driverId())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @PutMapping("/route-sheets/{id}")
    public ResponseEntity<RouteSheetResponse> update(@PathVariable Long id,
                                                      @Valid @RequestBody RouteSheetRequest req) {
        return ResponseEntity.ok(RouteSheetResponse.from(
                dispatchService.updateRouteSheet(id, req.date(), req.vehicleId(), req.driverId())
        ));
    }

    @PostMapping("/route-sheets/{id}/stops")
    public ResponseEntity<RouteSheetResponse> addStop(@PathVariable Long id,
                                                       @Valid @RequestBody AddStopRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                RouteSheetResponse.from(dispatchService.addStop(id, req.locationId()))
        );
    }

    @PostMapping("/route-sheets/{id}/optimize")
    public ResponseEntity<RouteSheetResponse> optimize(@PathVariable Long id) {
        return ResponseEntity.ok(RouteSheetResponse.from(dispatchService.optimizeRoute(id)));
    }

    @DeleteMapping("/route-sheets/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dispatchService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
