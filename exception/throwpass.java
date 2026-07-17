import java.util.Scanner;
public class throwpass
{
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    try{
        System.out.println("enter age= ");
        int age=sc.nextInt();
        if(age<18)
        {
            throw new ArithmeticException("you are not eligible for voting");
        }
        else{
            System.out.println("you are eligible for voting");
        }
    
    }
    catch(Exception e)
    {
        System.out.println(""+e.getMessage());
    }
}

}