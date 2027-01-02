package com.inventory.InventoryService.service;

import com.inventory.InventoryService.Entity.InventoryUser;
import com.inventory.InventoryService.repository.InventoryUserRepo;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class InventoryUserDetailsService implements UserDetailsService {

    private InventoryUserRepo inventoryUserRepo;
    PasswordEncoder passwordEncoder;

    public InventoryUserDetailsService(InventoryUserRepo inventoryUserRepo, PasswordEncoder passwordEncoder) {
        this.inventoryUserRepo = inventoryUserRepo;
        this.passwordEncoder = passwordEncoder;

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        InventoryUser inventoryUser = inventoryUserRepo.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found with username: " + username));

        UserDetails userDetails = User.withUsername(inventoryUser.getUsername())
                .password(inventoryUser.getPasswordHash())
                .roles(inventoryUser.getRole())
                .disabled(!inventoryUser.isEnabled())
                .build();

        boolean matches = passwordEncoder.matches(
                "password",
                inventoryUser.getPasswordHash()
        );
        System.out.println("Matches : " + matches);
        System.out.println("Password hash: " + passwordEncoder.encode("password"));
        return userDetails;
    }
}
