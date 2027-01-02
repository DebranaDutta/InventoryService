package com.inventory.InventoryService.controller;

import com.inventory.InventoryService.record.LoginRequest;
import com.inventory.InventoryService.record.TokenResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final String jwtIssuer;
    private final long expirationSeconds;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;

    public AuthController(JwtEncoder jwtEncoder,
                          AuthenticationManager authenticationManager,
                          @Value("${jwt.issuer}") String jwtIssuer,
                          @Value("${jwt.expiration-seconds}") long expirationSeconds
    ) {
        this.jwtEncoder = jwtEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtIssuer = jwtIssuer;
        this.expirationSeconds = expirationSeconds;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.username(),
                            loginRequest.password()
                    )
            );

            Instant now = Instant.now();

            JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                    .issuer(jwtIssuer)
                    .subject(authentication.getName())
                    .issuedAt(now)
                    .expiresAt(now.plusSeconds(expirationSeconds))
                    .build();

            JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256)
                    .type("JWT").build();

            String token = jwtEncoder.encode(
                    JwtEncoderParameters.from(jwsHeader, jwtClaimsSet)
            ).getTokenValue();

            return ResponseEntity.ok(new TokenResponse(token));
        } catch (AuthenticationException exception) {
            return ResponseEntity.status(401).build();
        }
    }
}
