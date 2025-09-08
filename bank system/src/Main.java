// Parent class
class BankAccount {
    private String accountHolder; // information hiding
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

// Child class (Inheritance)
class SavingsAccount extends BankAccount {
    private double interestRate; // e.g., 5%

    public SavingsAccount(String accountHolder, double balance, double interestRate) {
        super(accountHolder, balance);
        this.interestRate = interestRate;
    }

    // Method to apply interest
    public void applyInterest() {
        double interest = getBalance() * (interestRate / 100);
        deposit(interest);
    }
}

// Main program
public class Main {
    public static void main(String[] args) {
        // Array of accounts (advanced arrays)
        BankAccount[] accounts = {
                new SavingsAccount("Alice", 1000, 5),
                new SavingsAccount("Bob", 2000, 3),
                new SavingsAccount("Charlie", 1500, 4)
        };

        // Apply interest and print reports (loops)
        for (BankAccount acc : accounts) {
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).applyInterest();
            }
            System.out.println("----- Account Report -----");
            System.out.println("Holder: " + acc.getAccountHolder());
            System.out.println("Balance: $" + acc.getBalance());
            System.out.println("--------------------------\n");
        }
    }
}