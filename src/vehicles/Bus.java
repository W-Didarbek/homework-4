package vehicles;

import interfaces.IVehicle;

public class Bus implements IVehicle {
    private int passengerCapacity;
    private String company;

    public Bus(int passengerCapacity, String company) {
        this.passengerCapacity = passengerCapacity;
        this.company = company;
    }

    @Override
    public void drive() {
        System.out.println("Автобус компании " + company + " везет " + passengerCapacity + " пассажиров.");
    }

    @Override
    public void refuel() {
        System.out.println("Автобус заправляется на заправке.");
    }
}