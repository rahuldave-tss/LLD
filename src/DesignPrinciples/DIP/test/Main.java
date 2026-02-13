package DesignPrinciples.DIP.test;

import DesignPrinciples.DIP.model.DBLogger;
import DesignPrinciples.DIP.model.TaxCalculator;

public class Main {
    public static void main(String[] args) throws Exception {
        TaxCalculator taxCalculator1=new TaxCalculator(new DBLogger(true));
        TaxCalculator taxCalculator2=new TaxCalculator(new DBLogger(false));

        taxCalculator2.performTask("Calculating stipend tax");
        System.out.println();
        taxCalculator1.performTask("Calculating salary tax");
    }
}
