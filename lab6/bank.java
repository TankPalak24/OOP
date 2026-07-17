import java.util.Scanner;
class bankDemo {
    int accountnum;
    String accounttype;
    double balance;



    void setter(int n,String t,double b)
    {
        accountnum=n;
        accounttype=t;
        balance=b;
    }
    int ngetter()
    {
        return accountnum;
    }
    String tgetter()
    {
        return accounttype;
    }
    double bgetter()
    {
        return balance;
    }

}
public class bank {

    public static void main(String[] args) {
        bankDemo b1=new bankDemo();
        bankDemo b2=new bankDemo();
        bankDemo b3=new bankDemo();
        Scanner sc=new Scanner(System.in);

        b1.setter(1111,"current",10000);
        b2.setter(2222,"saving",20000);
        b3.setter(3333,"failed",30000);

        System.out.println("enter details for b1= ");
        System.out.println(" "+b1.ngetter()+"\n" +b1.tgetter()+"\n" +b1.bgetter()+"\n");

        System.out.println("enter details for b2= ");
        System.out.println(" "+b2.ngetter()+"\n" +b2.tgetter()+"\n" +b2.bgetter()+"\n");

        System.out.println("enter details for b3= ");
        System.out.println(" "+b3.ngetter()+"\n" +b3.tgetter()+"\n" +b3.bgetter()+"\n");

    }
}
