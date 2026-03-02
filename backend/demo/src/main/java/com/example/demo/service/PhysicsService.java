package com.example.demo.service; // This must match the folder path

import org.springframework.stereotype.Service;

@Service // This tells Spring Boot to manage this class
public class PhysicsService {

    // Projectile Motion Calculation
    public double calculateRange(double velocity, double angle) {
        double g = 9.8;
        double radians = Math.toRadians(angle);
        return (velocity * velocity * Math.sin(2 * radians)) / g;
    }

    // Orbital Velocity Calculation
    public double calculateOrbitalVelocity(double mass, double radius) {
        double G = 6.674e-11;
        return Math.sqrt((G * mass) / radius);
    }
}