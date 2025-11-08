package com.codegym.controller;

import com.codegym.model.ServiceProvider;
import com.codegym.service.ServiceProviderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/user")
public class UserController {
    private final ServiceProviderService serviceProviderService;

    public UserController(ServiceProviderService serviceProviderService) {
        this.serviceProviderService = serviceProviderService;
    }

    @PostMapping("/register")
    public ResponseEntity<ServiceProvider> register(@Valid @RequestBody ServiceProvider serviceProvider) {
        ServiceProvider registered = serviceProviderService.register(serviceProvider);
        return ResponseEntity.ok(registered);
    }
}
