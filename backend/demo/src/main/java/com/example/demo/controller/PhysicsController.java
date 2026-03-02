package com.example.demo.controller; // This line must match your folder path

import com.example.demo.service.PhysicsService; // Correctly imports your service
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin // Allows your frontend (index.html) to talk to this backend
@RequestMapping("/api/physics")
public class PhysicsController {

    @Autowired
    private PhysicsService physicsService;

    @GetMapping("/projectile")
    public double projectile(
            @RequestParam double velocity,
            @RequestParam double angle) {

        return physicsService.calculateRange(velocity, angle); // Calls the logic in PhysicsService
    }

    @GetMapping("/orbital")
    public double orbital(
            @RequestParam double mass,
            @RequestParam double radius) {

        return physicsService.calculateOrbitalVelocity(mass, radius);
    }
}