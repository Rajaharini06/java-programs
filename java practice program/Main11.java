
class BankAccount {
    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(this));
    }

    static double calculateInterest(BankAccount acc) {
        return acc.balance * interestRate / 100;
    }

    static void changeRate(double rate) {
        interestRate = rate;
    }
}

public class Main11 {
    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("Old Interest Rate: " + BankAccount.interestRate);

        a1.display();
        a2.display();

        BankAccount.changeRate(8.0);

        System.out.println("\nNew Interest Rate: " + BankAccount.interestRate);

        a1.display();
        a2.display();
    }
}
