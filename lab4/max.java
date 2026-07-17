import java.util.Scanner;
public class max{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a= ");
        int a=sc.nextInt();
        System.out.println("enter b= ");
        int b=sc.nextInt();
         System.out.println("enter c= ");
         int c=sc.nextInt();
         
        max check=new max();
        check.mcheck(a,b,c);
    
    }

         void mcheck(int a,int b,int c) 
         {
          int max=(a>b)?((a>c)?(a):(c)):(b>c?(b):(c));
System.out.println("max= "+max);

         }
        
        }
    
