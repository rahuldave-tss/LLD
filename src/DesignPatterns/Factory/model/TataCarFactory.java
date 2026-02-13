package DesignPatterns.Factory.model;

public class TataCarFactory implements CarFactory{

    @Override
    public Car getCar() {
        return new TataCar();
    }
}
