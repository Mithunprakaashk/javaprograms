class BankAccount {

    static double annualInterestRate = 6.0;

    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setInterestRate(double rate) {
        annualInterestRate = rate;
    }

    static double calculateInterest(BankAccount account) {
        return account.balance * annualInterestRate / 100;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(this));
        System.out.println("-------------------------");
    }
}

public class BankAccountManagementSystem {

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("Initial Interest Rate: "
                + BankAccount.annualInterestRate + "%");

        a1.displayDetails();
        a2.displayDetails();

        BankAccount.setInterestRate(8.0);

        System.out.println("Revised Interest Rate: "
                + BankAccount.annualInterestRate + "%");

        a1.displayDetails();
        a2.displayDetails();

        BankAccount a3 = new BankAccount(103, 15000);

        a3.displayDetails();
    }
}