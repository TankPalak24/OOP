import java.util.InputMismatchException;
import java.util.Scanner;
public class inputmismatch
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("enter a num= ");
            int n=sc.nextInt();
            System.out.println(n);
        }
        catch(InputMismatchException ie)
        {
            System.out.println("it is InputMismatchException"+"\n"+ie.toString());
        }
       
    }
}