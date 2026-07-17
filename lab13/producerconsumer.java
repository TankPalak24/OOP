class main{
    int data;
    boolean value=false;
    synchronized void produce(int x)
    {
        while (value) {
            try{
                wait();
            }
            catch(Exception e1)
            {
                e1.printStackTrace();
            }
            
        }
        data=x;
        System.out.println(data);
        value=true;
        notify();

    }
     synchronized void consume()
    {
        while (!value) {
            try{
                wait();
            }
            catch(Exception e1)
            {
                e1.printStackTrace();
            }
            
        }
        
        System.out.println(data);
        value=false;
        notify();

    }
}
class Producer extends Thread{
    main m1;
    Producer(main m1)
    {
        this.m1=m1;
        
    }
    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            m1.produce("first thread");
        }
    }

}
class Consumer extends Thread{
    main m2;
    Consumer(main m2)
    {
        this.m2=m2;
        
    }
    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            m2.consume();
        }
    }

}
public class producerconsumerpro
{
    public static void main(String[] args) {
        main m1=new main();
        Producer p1=new Producer(m1);
        Consumer c1=new Consumer();
        p1.start();
        c1.start();
    }
}
