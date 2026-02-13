package DesignPrinciples.OCP.model;

public class NewYear implements FestivalType{
    private static final double newYearRate=8.5;

    @Override
    public double getRate() {
        return newYearRate;
    }

    @Override
    public String toString() {
        return "New Year";
    }
}
