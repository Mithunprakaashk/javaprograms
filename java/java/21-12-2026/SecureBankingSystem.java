
abstract class Account {

    final int accountNumber;
    double balance;

    static final double MIN_BALANCE = 1000;
    
    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }


    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Withdrawal denied: Minimum balance must be maintained");
        }
    }
}


class CurrentAccount extends Account {

    final double overdraftLimit = 5000;

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Withdrawal denied: Overdraft limit exceeded");
        }
    }
}

public class SecureBankingSystem {
    public static void main(String[] args) {

        SavingsAccount savings =
            new SavingsAccount(101, 5000);

        CurrentAccount current =
            new CurrentAccount(102, 5000);

        System.out.println("===== SAVINGS ACCOUNT =====");

        savings.displayBalance();
        savings.deposit(2000);
        savings.withdraw(4500);
        savings.displayBalance();

        System.out.println("\n===== CURRENT ACCOUNT =====");

        current.displayBalance();
        current.deposit(3000);
        current.withdraw(10000);
        current.displayBalance();
    }
}
