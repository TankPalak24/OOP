package lab13;
import java.util.Random;

class Rn1 extends Thread{
    public void run()
    {
        Random r=new Random();

        int num=r.nextInt(100);

        System.out.println("num= "+num);
        if(num%2==0)
        {
            Square s=new Square(num);
            s.start();

        }
        else
        {
            Cube c=new Cube(num);
            c.start();

        }
        try{
            Thread.sleep(3000);
        }
        catch(InterruptedException ie1)
        {
            ie1.printStackTrace();
        }

    }
}
class Square extends Thread{
    Square(int num)
    {
        System.out.println("sq= "+(num*num));
    }
}
class Cube extends Thread{
    Cube(int num)
    {
        System.out.println("cube= "+(num*num*num));
    }
}
public class th{
    public static void main(String[] args) {
        Rn1 r1=new Rn1();
        r1.start();
    }
}