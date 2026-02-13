package DesignPrinciples.OCP.model;

public class FixedDepositService {
    private FixedDeposit fixedDeposit;

    public FixedDepositService(FixedDeposit fixedDeposit) {
        this.fixedDeposit = fixedDeposit;
    }

    public double calculateSimpleInterest(){
        return (fixedDeposit.getPrincipalAmount()* fixedDeposit.getFestivalType().getRate()* fixedDeposit.getDuration())/100;
    }

    public void printFixedDepositDetails(){
        System.out.println();
        System.out.println("===Fixed Deposit Details===");
        System.out.println("Account Number: "+fixedDeposit.getAccountNumber());
        System.out.println("FD Duration in years: "+fixedDeposit.getDuration());
        System.out.println("Principal Amount: "+fixedDeposit.getPrincipalAmount());
        System.out.println("Current Festival: "+fixedDeposit.getFestivalType());
        System.out.println("Rate of Interest According to Festival: "+fixedDeposit.getFestivalType().getRate());
        System.out.println("Simple Interest generated: "+calculateSimpleInterest());
        System.out.println("Total Amount after FD matures: "+(fixedDeposit.getPrincipalAmount()+calculateSimpleInterest()));
    }
}
