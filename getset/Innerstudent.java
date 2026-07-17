import java.util.Scanner;
class student {
    String name;
    int rollno;
    String branch;
    String university;

void setter(String n,int r,String b,String u)
{
name=n;
rollno=r;
branch=b;
university=u;
}
String ngetter()
 {
return name;

 }
 String bgetter()
 {
    return branch;
 }
 String ugetter()
 {
    return university;
 }
 int rgetter()
 {
    return rollno;
 }

 }
 public class Innerstudent {
 public static void main(String[] args)
  {

    student s1=new student();
    student s2=new student();
    student s3=new student();

    Scanner sc=new Scanner(System.in);

    System.out.println("enter all details= ");
    s1.setter("Palak",232,"B.Tech","Darshan University");
    s2.setter("Urva",107,"B.Tech","Darshan University");
    s3.setter("Riddhi",166,"B.Tech","Darshan University");

    

    System.out.println("Student 1= "+s1.ngetter()+"\n" +s1.rgetter()+"\n"+s1.bgetter()+"\n"+s1.ugetter());
    System.out.println("Student 2= "+s2.ngetter()+"\n"+s2.rgetter()+"\n"+s2.bgetter()+"\n"+s2.ugetter());
    System.out.println("Student 3= "+s3.ngetter()+"\n"+s3.rgetter()+"\n"+s3.bgetter()+"\n"+s3.ugetter());

  }
 }
