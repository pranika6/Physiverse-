const BASE_URL = "http://localhost:8080/api/physics";

function calculateProjectile() {
    let velocity = document.getElementById("velocity").value;
    let angle = document.getElementById("angle").value;

    fetch(`${BASE_URL}/projectile?velocity=${velocity}&angle=${angle}`)
        .then(response => response.text())
        .then(data => {
            document.getElementById("projectileResult").innerText =
                "Range: " + data + " meters";
        });
}

function calculateOrbital() {
    let mass = document.getElementById("mass").value;
    let radius = document.getElementById("radius").value;

    fetch(`${BASE_URL}/orbital?mass=${mass}&radius=${radius}`)
        .then(response => response.text())
        .then(data => {
            document.getElementById("orbitalResult").innerText =
                "Velocity: " + data + " m/s";
        });
}