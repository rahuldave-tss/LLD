package DesignPrinciples.OCP.model;

public class Holi implements FestivalType{
    private static final double holiRate=8.0;

    @Override
    public double getRate() {
        return holiRate;
    }

    @Override
    public String toString() {
        return "Holi";
    }
}
