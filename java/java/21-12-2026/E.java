
abstract class Payment {
    private final String transactionId;
    private double amount;
    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }
    boolean validateTransaction() {
        return transactionId != null
                && !transactionId.trim().isEmpty()
                && amount > 0;
    }
    void displayDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: " + amount);
    }
    abstract void processPayment();
}
class CreditCard extends Payment {

    CreditCard(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("\n===== CREDIT CARD PAYMENT =====");

        if (validateTransaction()) {
            displayDetails();
            System.out.println("Transaction validation successful.");
            System.out.println("Credit Card payment processed successfully.");
        } else {
            System.out.println("Invalid transaction!");
        }
    }
}

class UPI extends Payment {

    UPI(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("\n===== UPI PAYMENT =====");

        if (validateTransaction()) {
            displayDetails();
            System.out.println("Transaction validation successful.");
            System.out.println("UPI payment processed successfully.");
        } else {
            System.out.println("Invalid transaction!");
        }
    }
}

class NetBanking extends Payment {

    NetBanking(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("\n===== NET BANKING PAYMENT =====");

        if (validateTransaction()) {
            displayDetails();
            System.out.println("Transaction validation successful.");
            System.out.println("Net Banking payment processed successfully.");
        } else {
            System.out.println("Invalid transaction!");
        }
    }
}
public class E {
    public static void main(String[] args) {

        Payment p1 = new CreditCard("TXN101", 5000);
        Payment p2 = new UPI("TXN102", 2500);
        Payment p3 = new NetBanking("TXN103", 3000);

        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
    }
}
