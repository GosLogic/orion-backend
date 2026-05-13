package com.goslogic.orion.orionapi.fleet.presentation;

import com.goslogic.orion.orionapi.fleet.presentation.dto.*;
import com.goslogic.orion.orionapi.fleet.services.AssetManagerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/fleet")
public class FleetController {

    private final AssetManagerService assetManagerService;

    public FleetController(AssetManagerService assetManagerService) {
        this.assetManagerService = assetManagerService;
    }

    // ── Vehicles ──────────────────────────────────────────────────────────────

    @GetMapping("/vehicles")
    public ResponseEntity<List<VehicleResponse>> getAllVehicles() {
        List<VehicleResponse> list = assetManagerService.findAllVehicles().stream()
                .map(VehicleResponse::from).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/vehicles/{id}")
    public ResponseEntity<VehicleResponse> getVehicle(@PathVariable Long id) {
        return ResponseEntity.ok(VehicleResponse.from(assetManagerService.findVehicleById(id)));
    }

    @PostMapping("/vehicles")
    public ResponseEntity<VehicleResponse> createVehicle(@Valid @RequestBody VehicleRequest req) {
        VehicleResponse resp = VehicleResponse.from(
                assetManagerService.createVehicle(req.tenantId(), req.vehicleTypeId(), req.plate(),
                        req.brand(), req.model(), req.year(), req.loadCapacityTn())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @PutMapping("/vehicles/{id}")
    public ResponseEntity<VehicleResponse> updateVehicle(@PathVariable Long id,
                                                          @Valid @RequestBody VehicleRequest req) {
        return ResponseEntity.ok(VehicleResponse.from(
                assetManagerService.updateVehicle(id, req.brand(), req.model(), req.year(), req.loadCapacityTn())
        ));
    }

    @PatchMapping("/vehicles/{id}/status")
    public ResponseEntity<VehicleResponse> changeStatus(@PathVariable Long id,
                                                         @Valid @RequestBody StatusChangeRequest req) {
        return ResponseEntity.ok(VehicleResponse.from(
                assetManagerService.changeVehicleStatus(id, req.status())
        ));
    }

    @DeleteMapping("/vehicles/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        assetManagerService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }

    // ── Drivers ──────────────────────────────────────────────────────────────

    @GetMapping("/drivers")
    public ResponseEntity<List<DriverResponse>> getAllDrivers() {
        List<DriverResponse> list = assetManagerService.findAllDrivers().stream()
                .map(DriverResponse::from).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/drivers/{id}")
    public ResponseEntity<DriverResponse> getDriver(@PathVariable Long id) {
        return ResponseEntity.ok(DriverResponse.from(assetManagerService.findDriverById(id)));
    }

    @PostMapping("/drivers")
    public ResponseEntity<DriverResponse> createDriver(@Valid @RequestBody DriverRequest req) {
        DriverResponse resp = DriverResponse.from(
                assetManagerService.createDriver(req.tenantId(), req.userId(),
                        req.licenseNumber(), req.licenseCategory())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @PutMapping("/drivers/{id}")
    public ResponseEntity<DriverResponse> updateDriver(@PathVariable Long id,
                                                        @Valid @RequestBody DriverRequest req) {
        return ResponseEntity.ok(DriverResponse.from(
                assetManagerService.updateDriver(id, req.licenseNumber(), req.licenseCategory())
        ));
    }

    @DeleteMapping("/drivers/{id}")
    public ResponseEntity<Void> deleteDriver(@PathVariable Long id) {
        assetManagerService.deleteDriver(id);
        return ResponseEntity.noContent().build();
    }
}
