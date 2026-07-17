package lab5;
import java.util.Scanner;
public class rev{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size= ");
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++)
        {
            System.out.println("enter ele= ");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<size;i++)
        {
            System.out.println("arr["+i+"]= "+arr[i]);
        }
        for(int i=arr.length-1;i>=0;i--)
        {
            System.out.println("arr["+i+"]= "+arr[i]);
        }
    }
}