import java.util.Scanner;
class BankException extends Exception{
    BankException(String msg)
    {
        super(msg);
    }
}
class Bank
{
    double balance;
    int amount;
    Bank(double balance)
    {
        this.balance=1000;
        this.amount=amount;
    }
    void display(double balance)
    {
        System.out.println(balance);
    }
    void diposit(int amount)
    {
           this.balance=balance+amount;
           System.out.println(balance);
           System.out.println(amount);
    }
    void withdraw(int amount)
    {
        if(balance-amount<1000)
        {
            throw new BankException("can't withdraw");
        }
        else
        {
            this.balance=balance-amount;
        }
    }
}
public class custombank
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter choice");
        System.out.println("1 displaybalance");
        System.out.println("2 diposit balance");
        System.out.println("3 withdraw balance");
        Bank b=new Bank(1000);
        
          int i=sc.nextInt();
          switch (i) {
            case 1:
                System.out.println(b.display());
                break;
            case 2:
                System.out.println(b.diposit(20000));
                break;
             case 3:
                System.out.println(b.withdraw(30000));   
                
    
            default:
                break;
          }

        
    }
}