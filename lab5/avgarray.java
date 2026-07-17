package lab5;
import java.util.Scanner;

public class avgarray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
         System.out.println("enter size");
         int size=sc.nextInt();
         int arr[]=new int[size];
         int sum=0;
         for(int i=0;i<size;i++)
         {
            System.out.println("enter element= ");
            arr[i]=sc.nextInt();
         }
         int avg=0;
         for(int i=0;i<size;i++)
         {
            sum=sum+arr[i];
            avg=sum/size;

            
            
         }
         System.out.println("avg= "+avg);
         

    }
}