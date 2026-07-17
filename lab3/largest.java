import java.util.Scanner;
public class largest
{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a= ");
        int a=sc.nextInt();
         System.out.println("enter b= ");
        int b=sc.nextInt();
         System.out.println("enter c= ");
        int c=sc.nextInt();
        if(a>b)
        {
            if(a>c)
            {
                System.out.println("largest= "+a);
            }
            else
            {
                System.out.println("largest= "+c);
            }
        }
        else

            {
                if(b>c)
                {
                    System.out.println("largest= "+b);
                }
                else
                {
                    System.out.println("largest= "+c);
                }
            }

    } 
}