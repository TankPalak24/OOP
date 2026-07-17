import java.util.Scanner;
class bank{
    int accnum;
    double balance;
    private int pin;


    void setter(int n,double b,int p)
    {
        accnum=n;
        balance=b;
        pin=p;
    }
    void getter(int p)
    {
        if(pin==p)
        {
            System.out.println("balance= "+balance);
        }
        else
        {
            System.out.println("wrong pin");
        }
    }

}
 public class bankk{
    public static void main(String arr[])
    {
        bank b1=new bank();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter pin for b1= ");
        b1.setter(1111,10,9737);
    System.out.println("want to check balance in b1?");
    b1.getter(sc.nextInt());

    }
 }

    
  

