class BankAccount {
    private String accountName;
    private double balance;

    // Constructor
    BankAccount(String accountName, double balance) {
        this.accountName = accountName;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Display account details
    public void display() {
        System.out.println("Account Name: " + accountName);
        System.out.println("Balance: " + balance);
    }
}

public class Task64 {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("John", 5000);

        System.out.println("Initial Account:");
        account.display();

        System.out.println("\nAfter Deposit:");
        account.deposit(2000);
        account.display();

        System.out.println("\nAfter Withdrawal:");
        account.withdraw(1000);
        account.display();

        System.out.println("\nAttempting Overdraft:");
        account.withdraw(10000);
        account.display();
    }
}