package com.goslogic.orion.orionapi.iam.domain.model;

public class Permission {

    private Long id;
    private String resource;
    private AccessLevel accessLevel;

    public Permission() {}

    public Permission(Long id, String resource, AccessLevel accessLevel) {
        this.id = id;
        this.resource = resource;
        this.accessLevel = accessLevel;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getResource() { return resource; }
    public void setResource(String resource) { this.resource = resource; }

    public AccessLevel getAccessLevel() { return accessLevel; }
    public void setAccessLevel(AccessLevel accessLevel) { this.accessLevel = accessLevel; }
}
