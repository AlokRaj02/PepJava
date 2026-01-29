package Oops;

public class SavingsAccount extends BankAccount {

    private double interestRate;

    public SavingsAccount(String accNo, String name, double interestRate) {
        super(accNo, name);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest);
        System.out.println("Interest Applied: $" + interest);
    }

    @Override
    public String getAccountDetails() {
        return "Savings Account #" + getAccountNumber() +
                ", Balance: $" + String.format("%.2f", getBalance()) +
                ", Rate: " + (interestRate * 100) + "%";
    }
}