package org.example.designpatterns.factory;

public class VehicleTesting {
    static void main() {
        Vehicle selectedVehicle = VehicleFactory.getVehicle("Car");
        selectedVehicle.start();
        selectedVehicle.stop();
    }
}
