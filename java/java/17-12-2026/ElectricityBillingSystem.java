
class Consumer {

    static double ratePerUnit = 5.50;

    int consumerNumber;
    double unitsConsumed;

    Consumer(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    static void setRatePerUnit(double rate) {
        ratePerUnit = rate;
    }

    static double calculateBill(double units) {
        return units * ratePerUnit;
    }

    void displayDetails() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.printf("Electricity Bill: Rs. %.2f%n",
                calculateBill(unitsConsumed));
        System.out.println("-------------------------");
    }
}

public class ElectricityBillingSystem {

    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 150);
        Consumer c3 = new Consumer(103, 200);

        System.out.println("Initial Rate: Rs. "
                + Consumer.ratePerUnit + " per unit");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        Consumer.setRatePerUnit(6.00);

        System.out.println("Revised Rate: Rs. "
                + Consumer.ratePerUnit + " per unit");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        System.out.println("Bill without creating consumer object: Rs. "
                + Consumer.calculateBill(50));
    }
}
