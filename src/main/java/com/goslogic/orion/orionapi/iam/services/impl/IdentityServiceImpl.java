package com.goslogic.orion.orionapi.iam.services.impl;

import com.goslogic.orion.orionapi.iam.domain.model.User;
import com.goslogic.orion.orionapi.iam.domain.repository.UserRepository;
import com.goslogic.orion.orionapi.iam.services.IdentityService;
import com.goslogic.orion.orionapi.shared.domain.DomainException;
import com.goslogic.orion.orionapi.shared.domain.NotFoundException;
import org.springframework.stereotype.Service;

@Service
public class IdentityServiceImpl implements IdentityService {

    private final UserRepository userRepository;

    public IdentityServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User register(Long tenantId, String email, String password, String firstName, String lastName) {
        if (userRepository.existsByEmail(email)) {
            throw new DomainException("Email already registered: " + email);
        }
        // In a real implementation, hash the password with BCrypt
        String passwordHash = "hash:" + password;
        User user = new User(null, tenantId, email, passwordHash, firstName, lastName);
        return userRepository.save(user);
    }

    @Override
    public User authenticate(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new DomainException("Invalid credentials"));
        if (!user.isActive()) {
            throw new DomainException("User account is inactive");
        }
        String expectedHash = "hash:" + password;
        if (!expectedHash.equals(user.getPasswordHash())) {
            throw new DomainException("Invalid credentials");
        }
        return user;
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User", id));
    }
}
