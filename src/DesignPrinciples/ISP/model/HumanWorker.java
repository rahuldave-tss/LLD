package DesignPrinciples.ISP.model;

public class HumanWorker implements IHuman{

    @Override
    public void eat() {
        System.out.println("Human eating...");
    }

    @Override
    public void rest() {
        System.out.println("Human resting...");
    }

    @Override
    public void doWork() {
        System.out.println("Human working...");
    }
}
