import java.util.Scanner;
public class scannersum
{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter i =");
        int i=sc.nextInt();
        System.out.println("enter j= ");
        int j=sc.nextInt();
        System.out.println("enter float= ");
        float f=sc.nextFloat();
        System.out.println("enter double= ");
        double d=sc.nextDouble();
        System.out.println("enter character= ");
        char ch=sc.next().charAt(0);
        System.out.println("enter word= ");
        String w=sc.nextLine();
        System.out.println("enter booloean= ");
        boolean b=sc.nextBoolean();
        sc.nextLine();
        System.out.println("enter sentence= ");
        String sen=sc.nextLine();


        System.out.println("sum= "+(i+j));
        System.out.println("float= "+f);
        System.out.println("double= "+d);
        System.out.println("character = "+ch);
        System.out.println("word = "+w);
        System.out.println("boolean= "+b);
        System.out.println("sentence = "+sen);




        }
    }
    class SumCommandLine {
    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);

        int sum = num1 + num2;

        System.out.println("Sum = " + sum);
    }
}






