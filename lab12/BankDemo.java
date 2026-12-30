import java.util.Scanner;

// Custom Exception
class InSufficientFundException extends Exception {
    public InSufficientFundException(String msg) {
        super(msg);
    }
}

// Account class
class Account {
    double balance;
    final double MIN_BALANCE = 1000;

    Account(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount deposited: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    void withdraw(double amount) throws InSufficientFundException {
        if (balance - amount < MIN_BALANCE) {
            throw new InSufficientFundException("Withdrawal not allowed! Insufficient balance.");
        } else {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
            System.out.println("Remaining Balance: " + balance);
        }
    }
}

// Main class
public class BankDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account a = new Account(5000);

        try {
            System.out.print("Enter amount to deposit: ");
            double d = sc.nextDouble();
            a.deposit(d);

            System.out.print("Enter amount to withdraw: ");
            double w = sc.nextDouble();
            a.withdraw(w);
        } 
        catch (InSufficientFundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}