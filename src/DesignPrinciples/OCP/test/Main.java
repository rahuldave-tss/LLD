package DesignPrinciples.OCP.test;

import DesignPrinciples.OCP.model.*;

public class Main {
    public static void main(String[] args) {
        FixedDeposit fd1=new FixedDeposit(1,1,5000,new NewYear());
        FixedDeposit fd2=new FixedDeposit(2,2.5,10000,new Diwali());
        FixedDeposit fd3=new FixedDeposit(3,3,7000,new Holi());

        FixedDepositService fds1=new FixedDepositService(fd1);
        FixedDepositService fds2=new FixedDepositService(fd2);
        FixedDepositService fds3=new FixedDepositService(fd3);

        fds1.printFixedDepositDetails();
        fds2.printFixedDepositDetails();
        fds3.printFixedDepositDetails();



    }
}
