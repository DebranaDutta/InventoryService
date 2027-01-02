package com.inventory.InventoryService.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Configuration
public class JWTConfig {
    @Bean
    SecretKey jwtSecretKey(@Value("${jwt.secret}") String secret) {
        byte[] keyBytes = Base64.getDecoder().decode(secret);

        if (keyBytes.length < 32) {
            throw new IllegalArgumentException("JWT_SECRET must be 32 bytes long");
        }

        return new SecretKeySpec(keyBytes, "HmacsSHA256");
    }

    @Bean
    JwtEncoder jwtEncoder(SecretKey secretKey) {
        NimbusJwtEncoder nimbusJwtEncoder = NimbusJwtEncoder.withSecretKey(secretKey).algorithm(MacAlgorithm.HS256).build();
        return nimbusJwtEncoder;
    }

    @Bean
    JwtDecoder jwtDecoder(SecretKey secretKey, @Value("${jwt.issuer}") String jwtIssuer) {
        NimbusJwtDecoder nimbusJwtDecoder = NimbusJwtDecoder.withSecretKey(secretKey).macAlgorithm(MacAlgorithm.HS256).build();
        nimbusJwtDecoder.setJwtValidator(JwtValidators.createDefaultWithIssuer(jwtIssuer));
        return nimbusJwtDecoder;
    }
}
