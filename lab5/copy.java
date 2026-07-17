package lab5;

import java.util.Scanner;

import lab13.array;

public class copy {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter size= ");
    int size = sc.nextInt();
    int arr[] = new int[size];

    for (int i = 0; i < size; i++) {
      System.out.println("enter ele= ");
      arr[i] = sc.nextInt();
    }
    for (int i = 0; i < size; i++) {
      System.out.println("arr[" + i + "]= " + arr[i]);
    }

    System.out.println("array2");
    int arr2[] = new int[arr.length];

    for (int i = 0; i < arr2.length; i++) {
      arr2[i]=arr[i];
      System.out.println("arr[" + i + "]= " + arr2[i]);
    }
  }
}