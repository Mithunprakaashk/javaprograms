class FundTransfer {

    void transfer(long accNo, double amount) {
        System.out.println("NEFT Transfer");
        System.out.println("Account Number: " + accNo);
        System.out.println("Amount: " + amount);
        System.out.println("Transaction Fee: 0");
    }

    
    void transfer(String upiId, double amount) {
        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected");
        } else {
            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: " + amount);
        }
    }

    
    void transfer(long accNo, double amount, boolean isImmediate) {
        if (isImmediate == true) {
            double fee = 5 + (5 * 18 / 100.0);
            System.out.println("IMPS Transfer");
            System.out.println("Amount: " + amount);
            System.out.println("Extra Fee: " + fee);
            System.out.println("Total: " + (amount + fee));
        } else {
            transfer(accNo, amount);
        }
    }

    
    void transfer(String mobile, int amount) {
        System.out.println("Mobile Transfer");
        System.out.println("Mobile Number: " + mobile);
        System.out.println("Amount: " + amount);
    }

    public static void main(String[] args) {

        FundTransfer obj = new FundTransfer();

        obj.transfer(123456L, 5000.0);

        obj.transfer("abc@upi", 50000.0);

        obj.transfer(123456L, 10000.0, true);

        obj.transfer(123456L, 2000.0, false);

        obj.transfer("9876543210", 3000);
    }
}