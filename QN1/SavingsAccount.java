// SavingsAccount
interface Account {
    double getBalance();
    String generateStatement();
}

public class SavingsAccount implements Account {
    private final double interestRate;
    private final String accNo;
    protected double balance;

    public SavingsAccount(String accNo, double bal, double interestRate) {
        this.accNo = accNo;
        this.balance = bal;
        this.interestRate = interestRate;
    }

    public void withdraw(double amount) {
        if (balance - amount >= 0) balance -= amount;
        else System.out.println("Insufficient funds!");
    }

    public void addInterest() {
        balance += balance * interestRate / 100;
    }

    // basic accessors in case other code expects them
    public String getAccNo() { return accNo; }
    @Override
    public double getBalance() { return balance; }

    @Override
    public String generateStatement() {
        StringBuilder sb = new StringBuilder();
        sb.append("Account Statement\n");
        sb.append("Account No: ").append(accNo).append('\n');
        sb.append("Balance: ").append(balance).append('\n');
        sb.append("Interest Rate: ").append(interestRate).append("%");
        return sb.toString();
    }
}