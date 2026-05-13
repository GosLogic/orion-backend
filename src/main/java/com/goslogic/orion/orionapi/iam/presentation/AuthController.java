package com.goslogic.orion.orionapi.iam.presentation;

import com.goslogic.orion.orionapi.iam.domain.model.User;
import com.goslogic.orion.orionapi.iam.infrastructure.security.MockTokenProvider;
import com.goslogic.orion.orionapi.iam.presentation.dto.*;
import com.goslogic.orion.orionapi.iam.services.IdentityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/iam/auth")
public class AuthController {

    private final IdentityService identityService;
    private final MockTokenProvider tokenProvider;

    public AuthController(IdentityService identityService, MockTokenProvider tokenProvider) {
        this.identityService = identityService;
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        User user = identityService.authenticate(request.email(), request.password());
        String token = tokenProvider.generateToken(user);
        return ResponseEntity.ok(TokenResponse.of(token, user.getId(), user.getTenantId()));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
        User user = identityService.register(
                request.tenantId(),
                request.email(),
                request.password(),
                request.firstName(),
                request.lastName()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(user));
    }
}
