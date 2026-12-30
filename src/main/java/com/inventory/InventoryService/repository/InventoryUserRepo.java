package com.inventory.InventoryService.repository;

import com.inventory.InventoryService.Entity.InventoryUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventoryUserRepo extends JpaRepository<InventoryUser, String> {
    Optional<InventoryUser> findByUsername(String username);
}
