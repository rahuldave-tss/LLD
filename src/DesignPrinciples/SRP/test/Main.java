package DesignPrinciples.SRP.test;

import DesignPrinciples.SRP.model.Invoice;
import DesignPrinciples.SRP.model.InvoicePrinter;
import DesignPrinciples.SRP.model.InvoiceTaxCalculator;

public class Main {
    public static void main(String[] args) {
        Invoice invoice1=new Invoice(1,"Burger",50,5);
        Invoice invoice2=new Invoice(2,"Clothing",100,10);


        InvoicePrinter invoicePrinter=new InvoicePrinter(new InvoiceTaxCalculator(invoice1));
        InvoicePrinter invoicePrinter2=new InvoicePrinter(new InvoiceTaxCalculator(invoice2));
        invoicePrinter.printInvoice();
        invoicePrinter2.printInvoice();
    }
}
