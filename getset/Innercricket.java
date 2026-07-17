import java.util.Scanner;
class cricket {
    int typematch;
    int numover;


    void setter(int t,int o)
    {
        typematch=t;
        numover=o;

    }
    void getter(int t)
    {
        if(typematch==t)
        {
            System.out.println(" num of over= "+numover);
        }
        else
        {
            System.out.println("no match");
        }
    }

}
public class Innercricket {

    public static void main(String[] args) {
        cricket c1=new cricket();
        cricket c2=new cricket();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter type of match= ");

c1.setter(2020,20);
c2.setter(5050,50);


c1.getter(sc.nextInt());
c2.getter(sc.nextInt());





        

    }
}
