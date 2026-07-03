// Statement interface
interface Statement {
    String generateStatement();
}
// Abstract Account class
public abstract class Account implements Statement {
    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public abstract void withdraw(double amount);

    @Override
    public String generateStatement() {
        return "Account: " + accountNumber + ", Balance: " + balance;
    }
}
