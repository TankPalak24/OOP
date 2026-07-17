import java.util.Scanner;
public class divide
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("enter first num= ");
             String n1=sc.next();
             int i=Integer.parseInt(n1);

             System.out.println("enter second num= ");
             String n2=sc.next();
             int j=Integer.parseInt(n2);

             int ans=i/j;
             System.out.println(ans);

        
        }
        catch(NumberFormatException ne)
        {
            System.out.println("it is not an int"+"\n"+ne.toString());
        }
        catch(ArithmeticException ae){
            System.out.println("can't any num divide by 0"+"\n"+ae.toString());
        }

    }
}