package com.goslogic.orion.orionapi.iam.services;

import com.goslogic.orion.orionapi.iam.domain.model.Tenant;

import java.util.List;

public interface TenantService {
    Tenant create(String name, String ruc);
    Tenant findById(Long id);
    List<Tenant> findAll();
    Tenant update(Long id, String name, String ruc);
    void delete(Long id);
}
