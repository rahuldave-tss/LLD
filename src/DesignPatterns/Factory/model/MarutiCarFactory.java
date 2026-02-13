package DesignPatterns.Factory.model;

public class MarutiCarFactory implements CarFactory{
    @Override
    public Car getCar() {
        return new MarutiCar();
    }
}
