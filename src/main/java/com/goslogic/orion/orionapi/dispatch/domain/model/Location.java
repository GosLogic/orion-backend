package com.goslogic.orion.orionapi.dispatch.domain.model;

public class Location {

    private Long id;
    private Long tenantId;
    private String name;
    private String address;
    private double latitude;
    private double longitude;

    public Location() {}

    public Location(Long id, Long tenantId, String name, String address, double latitude, double longitude) {
        this.id = id;
        this.tenantId = tenantId;
        this.name = name;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTenantId() { return tenantId; }
    public void setTenantId(Long tenantId) { this.tenantId = tenantId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
