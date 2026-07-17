import java.util.Scanner;

class employee {
    String name;
    String jobtitle;
    int salary;

    void setter(String n, String t, int s) {
        name = n;
        jobtitle = t;
        salary = s;

    }

    int sgetter() {
        return salary;
    }

    int annuallygetter() {
        return salary * 12;
    }

    int updatesalarygetter() {
        Scanner sc = new Scanner(System.in);

        int salary = sc.nextInt();
        
        return salary;
    }

}

public class em1{
public static void main(String arr[]) {
    Scanner sc = new Scanner(System.in);

    employee e1 = new employee();

    e1.sgetter();
    e1.annuallygetter();
    e1.updatesalarygetter();
}


}
