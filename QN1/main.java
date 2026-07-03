import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        // Create a SavingsAccount instance
        SavingsAccount savingsAccount = new SavingsAccount("SA123", 1000.0, 0.05);
        System.out.println(savingsAccount.generateStatement());
        savingsAccount.withdraw(200.0);
        System.out.println(savingsAccount.generateStatement());

        // Create a CurrentAccount instance
        CurrentAccount currentAccount = new CurrentAccount("CA456", 500.0, 100.0);
        System.out.println(currentAccount.generateStatement());
        currentAccount.withdraw(600.0); // This should trigger an overdraft
        System.out.println(currentAccount.generateStatement());
        // Create a Customer instance and add accounts
        Customer customer = new Customer("Jamil Ibrahim");
        customer.addAccount(savingsAccount);
        customer.addAccount(currentAccount);
        System.out.println("Total worth of customer " + customer.getName() + ": " + customer.totalWorth());
    }
}

interface Account {
    double getBalance();
    String generateStatement();
}

class SavingsAccount implements Account {
    private final String accountNumber;
    private double balance;
    private final double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public String generateStatement() {
        return "SavingsAccount{" + "accountNumber='" + accountNumber + '\'' + ", balance=" + balance + ", interestRate=" + interestRate + '}';
    }
}

class CurrentAccount implements Account {
    private final String accountNumber;
    private double balance;
    private final double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
    }

    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public String generateStatement() {
        return "CurrentAccount{" + "accountNumber='" + accountNumber + '\'' + ", balance=" + balance + ", overdraftLimit=" + overdraftLimit + '}';
    }
}
class Customer {
    private final String name;
    private final ArrayList<Account> accounts = new ArrayList<>();

    public Customer(String name) { this.name = name; }
    public String getName() { return name; }
    public void addAccount(Account acc) { accounts.add(acc); }
    public double totalWorth() {
        double sum = 0;
        for(Account acc : accounts) sum += acc.getBalance();
        return sum;
    }
}
