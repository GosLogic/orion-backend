package com.goslogic.orion.orionapi.iam.domain.model;

import java.util.HashSet;
import java.util.Set;

public class Role {

    private Long id;
    private String name;
    private String description;
    private Set<Permission> permissions = new HashSet<>();

    public Role() {}

    public Role(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Set<Permission> getPermissions() { return permissions; }
    public void setPermissions(Set<Permission> permissions) { this.permissions = permissions; }
}
