package com.goslogic.orion.orionapi.fleet.domain.model;

import java.time.LocalDate;

public class Driver {

    private Long id;
    private Long userId;
    private Long tenantId;
    private String licenseNumber;
    private String licenseCategory;
    private LocalDate licenseExpiry;
    private DriverStatus status;

    public Driver() {}

    public Driver(Long id, Long userId, Long tenantId, String licenseNumber, String licenseCategory) {
        this.id = id;
        this.userId = userId;
        this.tenantId = tenantId;
        this.licenseNumber = licenseNumber;
        this.licenseCategory = licenseCategory;
        this.status = DriverStatus.AVAILABLE;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getTenantId() { return tenantId; }
    public void setTenantId(Long tenantId) { this.tenantId = tenantId; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public String getLicenseCategory() { return licenseCategory; }
    public void setLicenseCategory(String licenseCategory) { this.licenseCategory = licenseCategory; }

    public LocalDate getLicenseExpiry() { return licenseExpiry; }
    public void setLicenseExpiry(LocalDate licenseExpiry) { this.licenseExpiry = licenseExpiry; }

    public DriverStatus getStatus() { return status; }
    public void setStatus(DriverStatus status) { this.status = status; }
}
