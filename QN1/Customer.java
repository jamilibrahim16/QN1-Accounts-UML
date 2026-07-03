// Customer
import java.util.ArrayList;
public class Customer {
    private final String name;
    private final ArrayList<Account> accounts = new ArrayList<>();

    public Customer(String name) { this.name = name; }
    public String getName() { return name; }
    void addAccount(Account acc) { accounts.add(acc); }
    public double totalWorth() {
        double sum = 0;
        for (Account acc : accounts) sum += acc.getBalance();
        return sum;
    }
}
