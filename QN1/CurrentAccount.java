// CurrentAccount
public class CurrentAccount implements Account {
    private final double overdraftLimit;
    private final String accNo;
    private double balance;

    public CurrentAccount(String accNo, double bal, double limit) {
        this.accNo = accNo;
        this.balance = bal;
        this.overdraftLimit = limit;
    }

    public void withdraw(double amount) {
        if (balance - amount >= -overdraftLimit) {
            balance -= amount;
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public String generateStatement() {
        return "Account No: " + accNo + "\n" +
               "Balance: " + balance + "\n" +
               "Overdraft Limit: " + overdraftLimit;
    }
}
