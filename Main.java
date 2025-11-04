import java.util.*;

class Account {
    private int id;
    private String name;
    private double balance;

    public Account(int id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) {
        balance -= amount;
    }
}

class TransactionService {
    private Map<Integer, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {
        accounts.put(account.getId(), account);
    }

    public void transferMoney(int fromId, int toId, double amount) {
        System.out.println("Transaction started");
        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);
        if (from == null || to == null) {
            System.out.println("One or both accounts not found");
            return;
        }
        if (from.getBalance() < amount) {
            System.out.println("Insufficient balance");
            return;
        }
        try {
            from.withdraw(amount);
            to.deposit(amount);
            System.out.println("Transaction successful: " + amount + " transferred from " + from.getName() + " to " + to.getName());
        } catch (Exception e) {
            System.out.println("Transaction failed, rolling back");
            from.deposit(amount);
        }
        System.out.println("Transaction ended");
    }

    public void showAccounts() {
        for (Account a : accounts.values()) {
            System.out.println("ID: " + a.getId() + ", Name: " + a.getName() + ", Balance: " + a.getBalance());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        TransactionService service = new TransactionService();
        service.addAccount(new Account(1, "Alice", 5000));
        service.addAccount(new Account(2, "Bob", 3000));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. View Accounts");
            System.out.println("2. Transfer Money");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            if (choice == 1) {
                service.showAccounts();
            } else if (choice == 2) {
                System.out.print("Enter From Account ID: ");
                int from = sc.nextInt();
                System.out.print("Enter To Account ID: ");
                int to = sc.nextInt();
                System.out.print("Enter Amount: ");
                double amt = sc.nextDouble();
                service.transferMoney(from, to, amt);
            } else if (choice == 3) {
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}
