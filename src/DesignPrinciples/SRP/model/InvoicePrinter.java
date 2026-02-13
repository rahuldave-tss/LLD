package DesignPrinciples.SRP.model;

public class InvoicePrinter {
    private InvoiceTaxCalculator invoiceTaxCalculator;

    public InvoicePrinter(InvoiceTaxCalculator invoiceTaxCalculator) {
        this.invoiceTaxCalculator = invoiceTaxCalculator;
    }

    public void printInvoice(){
        System.out.println();
        System.out.println("===Invoice Generated===");
        System.out.println("Invoice ID: "+ invoiceTaxCalculator.getInvoice().getId());
        System.out.println("Invoice Description: "+ invoiceTaxCalculator.getInvoice().getDescription());
        System.out.println("Invoice Amount: "+ invoiceTaxCalculator.getInvoice().getAmount());
        System.out.println("Tax Percentage: "+ invoiceTaxCalculator.getInvoice().getTaxPercentage()+"%");
        System.out.println("Tax for the Invoice: "+ invoiceTaxCalculator.calculateTax());
        System.out.println("Total Bill: "+(invoiceTaxCalculator.getInvoice().getAmount()+ invoiceTaxCalculator.calculateTax()));

    }
}
