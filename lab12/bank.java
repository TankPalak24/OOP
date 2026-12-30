import java.util.Scanner;
class BankerrorException extends Exception {
    public BankerrorException(String msg) {
        super(msg);
    }
}

class Bankdetails {
    double balance;

    Bankdetails(double balance) {
        this.balance = balance;
    }

    void deposite(double amount) {
        balance = balance + amount;
        System.out.println(amount);
        System.out.println(balance);

    }
    void withdraw(double amount)throws InSufficientFundException
    {
       if(balance-amount<10000)
       {
       throw new InSufficientFundException("not sufficent balance")
       }
       balance=balance-amount;
       System.out.println(amount);
       System.out.println(balance);
    }
}
public class bank
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Bankdetails b=new Bankdetails(5000);
        try{
            System.out.println("enter damt= ");
            double d=sc.nextDouble();
            b.deposite(d);

            System.out.println("enter wamt= ");
            double w=sc.nextDouble();
            b.withdraw(w);
        }
        catch(InSufficientFundException f)
        {
            System.out.println("msg= "+f.getMessage());
        }
       
    }
}
    
