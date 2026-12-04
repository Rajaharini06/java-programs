
class Account {
    double balance;

    Account(double balance) {
        this.balance = balance;
    }

    
    void transfer(double amount, Account to) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            to.balance += amount;
            System.out.println("Transfer successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // Transfer with remark
    void transfer(double amount, Account to, String remark) {
        transfer(amount, to);
        System.out.println("Remark: " + remark);
    }

    // Transfer with SMS notification option
    void transfer(double amount, Account to, boolean notifyBySms) {
        transfer(amount, to);
        if (notifyBySms) {
            System.out.println("SMS notification sent");
        }
    }

    // Transfer with reversed parameter order
    void transfer(Account to, double amount) {
        transfer(amount, to);
    }
}

class Main {
    public static void main(String[] args) {
        Account a1 = new Account(5000);
        Account a2 = new Account(2000);

        a1.transfer(500, a2);
        a1.transfer(300, a2, "College fees");
        a1.transfer(200, a2, true);
        a1.transfer(a2, 100);

        System.out.println("Account 1 balance: " + a1.balance);
        System.out.println("Account 2 balance: " + a2.balance);
    }
}


