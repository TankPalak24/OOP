import java.util.Scanner;

public class percentage {
    public static void main(String arr[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter marks of maths= ");
        float m = sc.nextFloat();
        System.out.println("enter marks of phy= ");
        float p = sc.nextFloat();
        System.out.println("enter marks of chemi= ");
        float c = sc.nextFloat();
        System.out.println("enter marks of guj= ");
        float g = sc.nextFloat();
        System.out.println("enter marks of cs= ");
        float s = sc.nextFloat();
        float total = m + p + c + g + s;
        float percentage = (m + p + c + g + s) * 100 / 540;
        System.out.println("percentage= " + percentage);
        percentage check = new percentage();
        check.pcheck(percentage);
    }

    void pcheck(float percentage) {
        if (percentage <= 49 && percentage >= 40) {
            System.out.println("class third");
        } else if (percentage <= 59 && percentage >= 50) {
            System.out.println("class second");
        } else if (percentage >= 60) {
            System.out.println("class first");
        } else {
            System.out.println("fail");
        }
    }

}
