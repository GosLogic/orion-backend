package com.goslogic.orion.orionapi.iam.services.impl;

import com.goslogic.orion.orionapi.iam.domain.model.Tenant;
import com.goslogic.orion.orionapi.iam.domain.repository.TenantRepository;
import com.goslogic.orion.orionapi.iam.services.TenantService;
import com.goslogic.orion.orionapi.shared.domain.DomainException;
import com.goslogic.orion.orionapi.shared.domain.NotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TenantServiceImpl implements TenantService {

    private final TenantRepository tenantRepository;

    public TenantServiceImpl(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    @Override
    public Tenant create(String name, String ruc) {
        if (name == null || name.isBlank()) {
            throw new DomainException("Tenant name cannot be blank");
        }
        if (ruc == null || ruc.length() != 11) {
            throw new DomainException("RUC must be exactly 11 digits");
        }
        Tenant tenant = new Tenant(null, name, ruc);
        return tenantRepository.save(tenant);
    }

    @Override
    public Tenant findById(Long id) {
        return tenantRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tenant", id));
    }

    @Override
    public List<Tenant> findAll() {
        return tenantRepository.findAll();
    }

    @Override
    public Tenant update(Long id, String name, String ruc) {
        Tenant tenant = findById(id);
        tenant.setName(name);
        tenant.setRuc(ruc);
        tenant.setUpdatedAt(Instant.now());
        return tenantRepository.save(tenant);
    }

    @Override
    public void delete(Long id) {
        if (!tenantRepository.existsById(id)) {
            throw new NotFoundException("Tenant", id);
        }
        tenantRepository.deleteById(id);
    }
}
