
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}

// Savings Account
class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return balance;
        }

        if (balance - amount >= 5000) {
            balance = balance - amount;
            System.out.println("Savings Account: Withdrawal successful!");
        } else {
            System.out.println("Savings Account: Withdrawal rejected!");
            System.out.println("Minimum balance of Rs.5000 must be maintained.");
        }

        return balance;
    }
}

// Current Account
class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return balance;
        }

        if (balance - amount >= -50000) {
            balance = balance - amount;
            System.out.println("Current Account: Withdrawal successful!");
        } else {
            System.out.println("Current Account: Withdrawal rejected!");
            System.out.println("Overdraft limit of Rs.50000 exceeded.");
        }

        return balance;
    }
}

// Senior Citizen Account
class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return balance;
        }

        if (balance - amount >= -2000) {
            balance = balance - amount;
            System.out.println("Senior Citizen Account: Withdrawal successful!");
        } else {
            System.out.println("Senior Citizen Account: Withdrawal rejected!");
            System.out.println("Additional withdrawal benefit is Rs.2000.");
        }

        return balance;
    }
}

// Main Class
public class Main1 {

    public static void main(String[] args) {

        BankAccount b;

        // Savings Account
        b = new SavingsAccount(101, 20000);

        System.out.println("Account Number: 101");
        System.out.println("Initial Balance: Rs.20000");

        double result = b.withdraw(8000);
        System.out.println("Remaining Balance: Rs." + result);

        System.out.println("-----------------------------");

        // Current Account
        b = new CurrentAccount(102, 20000);

        System.out.println("Account Number: 102");
        System.out.println("Initial Balance: Rs.20000");

        result = b.withdraw(40000);
        System.out.println("Remaining Balance: Rs." + result);

        System.out.println("-----------------------------");

        // Senior Citizen Account
        b = new SeniorCitizenAccount(103, 10000);

        System.out.println("Account Number: 103");
        System.out.println("Initial Balance: Rs.10000");

        result = b.withdraw(12000);
        System.out.println("Remaining Balance: Rs." + result);
    }
}
