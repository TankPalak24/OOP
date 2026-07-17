package lab5;
import java.util.Scanner;

public class rotate
{
    public static void main(String[] args) {
        int arr[]={5,6,7,8,9};
        int k=3;
        for(int i=0;i<k;i++)
        {
            int temp=arr[arr.length-1];
            for(int j=arr.length-1;j>0;j--)
            {
               arr[j]=arr[j-1];

            }
            arr[0]=temp;
        }
       for(int i=0;i<k;i++)
       {
        System.out.println(arr[i]);
       }
        
    }
}