package com.goslogic.orion.orionapi.iam.domain.model;

import java.time.Instant;

public class Tenant {

    private Long id;
    private String name;
    private String ruc;
    private TenantStatus status;
    private Instant createdAt;
    private Instant updatedAt;

    public Tenant() {}

    public Tenant(Long id, String name, String ruc) {
        this.id = id;
        this.name = name;
        this.ruc = ruc;
        this.status = TenantStatus.ACTIVE;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public TenantStatus getStatus() { return status; }
    public void setStatus(TenantStatus status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
