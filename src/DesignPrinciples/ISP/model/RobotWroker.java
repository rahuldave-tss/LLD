package DesignPrinciples.ISP.model;

public class RobotWroker implements IRobot{

    @Override
    public void charge() {
        System.out.println("Robot charging...");
    }

    @Override
    public void doWork() {
        System.out.println("Robot working...");
    }
}
