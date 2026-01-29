package Oops;

public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(String accNo, String name, double overdraftLimit) {
        super(accNo, name);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0) {
            double newBalance = getBalance() - amount;

            if (newBalance >= -overdraftLimit) {
                setBalance(newBalance);
                System.out.println("Withdrawn: $" + amount + " (Overdraft allowed)");
            } else {
                System.out.println("Overdraft limit exceeded.");
            }
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    @Override
    public String getAccountDetails() {
        return "Checking Account #" + getAccountNumber() +
                ", Balance: $" + String.format("%.2f", getBalance()) +
                ", Limit: $" + overdraftLimit;
    }
}