import java.util.Scanner;
class thisdemo {
    int rollno;
    String name;
    int age;

    void setter(int rollno,String name,int age)
    {
        this.rollno=rollno;
        this.name=name;
        this.age=age;
    }
    int rgetter()
    {
        return rollno;
    }
    String ngatter()
    {
        return name;
    }
    int agatter()
    {
        return age;
    }
}
public class Innerthisdemo {

    public static void main(String[] args) {
        thisdemo t1=new thisdemo();
        thisdemo t2=new thisdemo();

        Scanner sc=new Scanner(System.in);
        t1.setter(232,"Palak",19);
        t2.setter(189,"Krishan",19);

        System.out.println(" for student 1= " +"\n" +t1.rgetter()+"\n" +t1.ngatter()+"\n" +t1.agatter());
        System.out.println("for student 2=  " +"\n" +t2.rgetter()+"\n" +t2.ngatter()+"\n" +t2.agatter());
    
    }
}
