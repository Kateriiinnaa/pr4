package ru.mirea.katerina.pr4.dalshe.transport;

public class Ship extends Transport {

    public Ship(double speed, double costPerKm) {
        super(speed, costPerKm);
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed;
    }

    @Override
    public double calculateCost(double distance, double weight) {
        return distance * costPerKm * (weight / 1000);
    }
}
