package DesignPrinciples.OCP.model;

public class Diwali implements FestivalType{
    private static final double diwaliRate=7.0;

    @Override
    public double getRate() {
        return diwaliRate;
    }

    @Override
    public String toString() {
        return "Diwali";
    }
}
