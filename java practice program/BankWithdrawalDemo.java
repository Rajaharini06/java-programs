
class MyBankAccount {
    int accountNumber;
    double balance;

    MyBankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}

class MySavingsAccount extends MyBankAccount {

    MySavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance = balance - amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance of 5000 required");
        }
        return balance;
    }
}

class MyCurrentAccount extends MyBankAccount {

    MyCurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance = balance - amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
        return balance;
    }
}

class MySeniorAccount extends MyBankAccount {

    MySeniorAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            System.out.println("Senior citizen withdrawal successful");
        } else {
            System.out.println("Withdrawal limit exceeded");
        }
        return balance;
    }
}

public class BankWithdrawalDemo {

    public static void main(String[] args) {

        MyBankAccount account;

        account = new MySavingsAccount(101, 20000);
        System.out.println("Savings Balance: " + account.withdraw(10000));

        account = new MyCurrentAccount(102, 30000);
        System.out.println("Current Balance: " + account.withdraw(60000));

        account = new MySeniorAccount(103, 15000);
        System.out.println("Senior Balance: " + account.withdraw(16000));
    }
}
