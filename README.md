# PhysiVerse 
### Interactive Web-Based Physics Simulation Platform

An interactive full-stack application designed to simulate and visualize fundamental physics phenomena like projectile motion and orbital mechanics using real-time backend computations.

---

## Project Overview
PhysiVerse bridges the gap between theoretical equations and visual understanding. The project performs high-precision calculations on a Java-based backend and renders the results dynamically on a web interface.

The platform visualizes and calculates parameters for:
* **Projectile Motion:** Range, height, and trajectory based on velocity and angle.
* **Orbital Mechanics:** Stable orbital velocities and gravitational influences.
* **Elastic Collisions:** (Planned) Real-time momentum and energy transfer simulations.

---

## Features
* **Real-Time Backend Processing:** Offloads complex physics math to a dedicated Java service for high precision.
* **Dynamic Visualization:** Interactive UI that updates live based on user input parameters.
* **REST API Architecture:** Seamless data flow between the JavaScript frontend and Spring Boot backend.
* **Secure Data Management:** Integrated Spring Security for user access and MySQL for simulation history.
* **Modular Engine:** A scalable codebase allowing for the easy addition of new physics modules.

---

## Technologies Used
* **Backend:** Java, Spring Boot (Spring Web, Spring Data JPA, Spring Security)
* **Frontend:** HTML5, CSS3, JavaScript (ES6)
* **Database:** MySQL (Relational data storage)
* **Mapping/Logic:** Math.js / Custom Physics Algorithms
* **API:** RESTful Web Services

---

## Data Handling
* **PhysicsService.java:** Core engine performing kinematic and gravitational calculations.
* **PhysicsController.java:** Manages API endpoints (`/api/physics/projectile`, etc.) for frontend requests.
* **SimulationResult.java:** (Entity) Maps simulation inputs and outcomes to the MySQL database.
* **application.properties:** Configures the connection between the Java environment and the local/cloud database.



---

     
