package com.inventory.InventoryService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory/v1")
public class InventoryController {

    @GetMapping("/getInventoryDetails")
    public ResponseEntity<String> getInventoryDetails(){
        return ResponseEntity.ok("System is working");
    }
}
