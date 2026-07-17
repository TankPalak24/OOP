
import java.util.Scanner;

class student {
    String name;
    int rollno;
    double SPI;
    String course;

    void setter(String n, int r, double s, String c) {
        name = n;
        rollno = r;
        SPI = s;
        course = c;

    }

    String ngetter() {
        return name;
    }

    int rgetter() {
        return rollno;
    }

    double sgetter() {
        return SPI;
    }

    String cgetter() {
        return course;
    }
}

public class Innerstudent {
    public static void main(String[] args) {
        student s1 = new student();
        student s2 = new student();
        student s3 = new student();

        Scanner sc = new Scanner(System.in);
        s1.setter("Palak", 232, 10, "BTECH CSE");
        s2.setter("Krishna", 189, 10, "MBA");
        s3.setter("Aaditya", 123, 9, "IT");

        System.out.println("enter details of student 1= ");
        System.out.println(" " + s1.ngetter() + "\n" + s1.rgetter() + "\n" + s1.sgetter() + "\n" + s1.cgetter());

        System.out.println("enter details of student 2= ");
        System.out.println(" " + s2.ngetter() + "\n" + s2.rgetter() + "\n" + s2.sgetter() + "\n" + s2.cgetter());

        System.out.println("enter details of student 3= ");
        System.out.println(" " + s3.ngetter() + "\n" + s3.rgetter() + "\n" + s3.sgetter() + "\n" + s3.cgetter());
    }

}
