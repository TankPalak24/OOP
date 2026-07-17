package lab13;

import java.util.Scanner;

class Ar1 extends Thread {

    int arr[][];
    int m;
    int n;

    Ar1(int arr[][], int m, int n) {
        this.arr = arr;
        this.m = m;
        this.n = n;

    }

    public void run() {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + arr[m][i];
        }
        System.out.println("sum= " + sum);
       try{
        Thread.sleep(3000);
       }
       catch(InterruptedException ie1)
       {
        ie1.printStackTrace();
       }
    }

}

public class array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows= ");
        int m = sc.nextInt();
        System.out.println("enter cols= ");
        int n = sc.nextInt();
        int arr[][]=new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.println("enter elemnet= ");
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<m;i++)

        {
            new Ar1(arr, i, n).start();

        }



    }
}
