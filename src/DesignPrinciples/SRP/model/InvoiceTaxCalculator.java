package DesignPrinciples.SRP.model;

public class InvoiceTaxCalculator {
    private Invoice invoice;

    public InvoiceTaxCalculator(Invoice invoice) {
        this.invoice = invoice;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public double calculateTax(){
        double totalTax= (invoice.getTaxPercentage()* invoice.getAmount())/100;
        return totalTax;
    }
}

