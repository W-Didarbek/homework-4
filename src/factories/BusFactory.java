package factories;

import vehicles.Bus;
import interfaces.IVehicle;

public class BusFactory extends VehicleFactory {
    private int passengerCapacity;
    private String company;

    public BusFactory(int passengerCapacity, String company) {
        this.passengerCapacity = passengerCapacity;
        this.company = company;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(passengerCapacity, company);
    }
}