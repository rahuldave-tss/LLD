package DesignPatterns.Factory.model;

public class HyundaiCarFactory implements CarFactory{
    @Override
    public Car getCar() {
        return new HyundaiCar();
    }
}
