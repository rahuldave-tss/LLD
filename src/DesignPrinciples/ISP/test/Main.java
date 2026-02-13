package DesignPrinciples.ISP.test;

import DesignPrinciples.ISP.model.HumanWorker;
import DesignPrinciples.ISP.model.RobotWroker;

public class Main {
    public static void main(String[] args) {
        HumanWorker humanWorker=new HumanWorker();
        humanWorker.eat();
        humanWorker.doWork();
        humanWorker.rest();

        RobotWroker robotWroker=new RobotWroker();
        robotWroker.charge();
        robotWroker.doWork();
    }
}
