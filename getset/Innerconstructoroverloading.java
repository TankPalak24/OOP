import java.util.Scanner;
class constructoroverloading {
    double amount;

    constructoroverloading(double amount)
    {
        this.amount=amount;
    }
    constructoroverloading(int no,int cvv)
    {
        this.amount=amount;
    }
    constructoroverloading(String upid,double amount)
    {
        this.amount=amount;
    }
    double getter()
    {
        return amount;
    }

    
}
public class Innerconstructoroverloading {

   public static void main(String[] args)
    {
        constructoroverloading c1=new constructoroverloading(10000);
        constructoroverloading c2=new constructoroverloading(20000);

    Scanner sc=new Scanner(System.in);
    System.out.println(" "+c1.getter());
    System.out.println(" "+c2.getter());
   
   } 
}
