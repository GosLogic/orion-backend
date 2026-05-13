package com.goslogic.orion.orionapi.iam.presentation;

import com.goslogic.orion.orionapi.iam.presentation.dto.TenantRequest;
import com.goslogic.orion.orionapi.iam.presentation.dto.TenantResponse;
import com.goslogic.orion.orionapi.iam.services.TenantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/iam/tenants")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @GetMapping
    public ResponseEntity<List<TenantResponse>> getAll() {
        List<TenantResponse> list = tenantService.findAll().stream()
                .map(TenantResponse::from)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenantResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(TenantResponse.from(tenantService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<TenantResponse> create(@Valid @RequestBody TenantRequest request) {
        TenantResponse response = TenantResponse.from(
                tenantService.create(request.name(), request.ruc())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TenantResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody TenantRequest request) {
        TenantResponse response = TenantResponse.from(
                tenantService.update(id, request.name(), request.ruc())
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tenantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
