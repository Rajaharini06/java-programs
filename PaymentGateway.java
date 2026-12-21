
abstract class Payment {
    final int transactionID;
    double amount;

    Payment(int transactionID, double amount) {
        this.transactionID = transactionID;
        this.amount = amount;
    }

    // Common validation method
    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction validation successful.");
        } else {
            System.out.println("Invalid payment amount.");
        }
    }

    // Different processing for each payment method
    abstract void processPayment();
}

class CreditCard extends Payment {
    CreditCard(int transactionID, double amount) {
        super(transactionID, amount);
    }

    void processPayment() {
        System.out.println("Processing Credit Card Payment...");
        validateTransaction();

        if (amount > 0) {
            System.out.println("Credit Card Payment Successful.");
        }
    }
}

class UPI extends Payment {
    UPI(int transactionID, double amount) {
        super(transactionID, amount);
    }

    void processPayment() {
        System.out.println("Processing UPI Payment...");
        validateTransaction();

        if (amount > 0) {
            System.out.println("UPI Payment Successful.");
        }
    }
}

class NetBanking extends Payment {
    NetBanking(int transactionID, double amount) {
        super(transactionID, amount);
    }

    void processPayment() {
        System.out.println("Processing Net Banking Payment...");
        validateTransaction();

        if (amount > 0) {
            System.out.println("Net Banking Payment Successful.");
        }
    }
}

class PaymentGatewayMain {
    public static void main(String[] args) {

        CreditCard c = new CreditCard(101, 2500);
        UPI u = new UPI(102, 1500);
        NetBanking n = new NetBanking(103, 3000);

        System.out.println("CREDIT CARD PAYMENT");
        c.processPayment();

        System.out.println();

        System.out.println("UPI PAYMENT");
        u.processPayment();

        System.out.println();

        System.out.println("NET BANKING PAYMENT");
        n.processPayment();
    }
}
