
class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    // Parameterized constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Display account details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;
    double minimumBalance;

    // Copy constructor
    SavingsAccount(BankAccount account, double interestRate,
                   double minimumBalance) {

        super(account.accountNumber, account.holderName, account.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Withdrawal method
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {

            balance = balance - amount;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);

        } else {

            System.out.println("Withdrawal Rejected");
            System.out.println("Minimum Balance Must Be Maintained");
        }
    }

    // Credit interest method
    void creditInterest() {

        double interest = balance * interestRate / 100;

        balance = balance + interest;

        System.out.println("Interest Credited: " + interest);
        System.out.println("New Balance: " + balance);
    }
}

class AccountUpgrade {

    public static void main(String[] args) {

        // Creating existing bank account
        BankAccount b1 = new BankAccount(101, "Arun", 10000);

        // Creating savings account by copying existing account
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("Savings Account Details");
        s1.display();

        System.out.println("\nSuccessful Withdrawal");
        s1.withdraw(3000);

        System.out.println("\nRejected Withdrawal");
        s1.withdraw(6000);

        System.out.println("\nCredit Interest");
        s1.creditInterest();
    }
}
