package multithreading;

import java.time.LocalDate;
import java.time.LocalTime;

class Th1 extends Thread {
    int n1,n2;
    Th1(int n1,int n2)
    {
        this.n1=n1;
        this.n2=n2;
        start();
    }
    public void run()
    {
        for(int i=n1;i<=n2;i++)
        {
            if(i%2==0)
            {
                System.out.println("even "+i);
            }
        }
        try{
            Thread.sleep(500);
        }
        catch(InterruptedException ie1)
        {
            ie1.printStackTrace();
        }
    }
}
class Th2 extends Thread{
    int n1,n2;
    Th2(int n1,int n2)
    {
        this.n1=n1;
        this.n2=n2;
        start();
    }
    public void run()
    {
        for(int i=n1;i<=n2;i++)
        {
            if(i%2!=0)
            {
                System.out.println("odd "+i);
            }
        }
        try{
            Thread.sleep(500);
        }
        catch(InterruptedException ie2)
        {
            ie2.printStackTrace();
        }
    }
}
class Th3 implements Runnable{
    Thread t;
    Th3()
    {
        t=new Thread(this);
        t.start();
    }
    public void run()
    {
        for(int i=1;i<=3;i++)
        {
            System.out.println("TIME= "+LocalTime.now());
        }
        try{
            Thread.sleep(500);
        }
        catch(InterruptedException ie3)
        {
            ie3.printStackTrace();
        }
    }
}
class Th4 implements Runnable{
    int t1;
     Th4()
    {
      this.t1=t1;
      start();
    }
     private void start() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'start'");
    }
     public void run(){
        for(int i=1;i<=3;i++)
        {
            System.out.println("DATE= "+LocalDate.now());
        }
        try{
            Thread.sleep(500);
        }
        catch(InterruptedException ie4)
        {
            ie4.printStackTrace();
        }
        
     }
}

public class threeimplement
{
    public static void main(String[] args) {
        Th1 t1=new Th1(1 , 10);
        Th2 t2=new Th2(1, 10);
        Th3 t3=new Th3();
        Th4 t4=new Th4();
    }
}
