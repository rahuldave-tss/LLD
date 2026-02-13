package DesignPrinciples.OCP.model;

public class FixedDeposit {
    private long accountNumber;
    private double duration;
    private double principalAmount;
    private FestivalType festivalType;

    public FixedDeposit(long accountNumber, double duration, double principalAmount, FestivalType festivalType) {
        this.accountNumber = accountNumber;
        this.duration = duration;
        this.principalAmount = principalAmount;
        this.festivalType = festivalType;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getDuration() {
        return duration;
    }

    public double getPrincipalAmount() {
        return principalAmount;
    }

    public FestivalType getFestivalType() {
        return festivalType;
    }


}
