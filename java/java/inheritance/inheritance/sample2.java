package inheritance;
class BankAccount {
    long accountNumber;
    String holderName;
    double balance;

    BankAccount(long accountNumber, String holderName,
                double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }


    BankAccount(BankAccount b) {
        this.accountNumber = b.accountNumber;
        this.holderName = b.holderName;
        this.balance = b.balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(long number, String name, double balance,
                   double rate, double minimum) {

        super(number, name, balance);

        interestRate = rate;
        minimumBalance = minimum;
    }

    
    SavingsAccount(SavingsAccount s) {
        super(s);
        interestRate = s.interestRate;
        minimumBalance = s.minimumBalance;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
            System.out.println("Minimum Balance Required");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Added: " + interest);
    }

    void displaySavings() {
        display();
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class sample {
    public static void main(String[] args) {

        SavingsAccount s1 =
            new SavingsAccount(12345, "Arun", 10000, 5, 2000);

        System.out.println("Original Account");
        s1.displaySavings();

        s1.withdraw(3000);

        s1.withdraw(6000);

        s1.creditInterest();

        System.out.println("\nFinal Balance");
        s1.displaySavings();

        SavingsAccount s2 = new SavingsAccount(s1);

        System.out.println("\nCopied Account");
        s2.displaySavings();
    }
}
