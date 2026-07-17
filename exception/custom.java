import java.util.Scanner;
class AgeException extends Exception{
    AgeException(String s)
    {
        super(s);
    }
}
public class custom{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("enter age= ");
            int age=sc.nextInt();
            if(age<18)
            {
                throw new AgeException("not valid");
            }
            else
            {
                System.out.println("valid");
            }
        }
        catch(AgeException ae)
        {
            System.out.println(""+ae.getMessage());
        }
    }
}