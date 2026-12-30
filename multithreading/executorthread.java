package multithreading;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Executor implements Runnable{
   public void run()
{
    System.out.println("Thread is working "+Thread.currentThread().getName());
}
}
public class executorthread{
    public static void main(String[] args) {
        ExecutorService executor=Executors.newFixedThreadPool(3);
        for(int i=1;i<=5;i++)
        {
            Executor e1=new Executor();
            executor.execute(e1);
        }
        executor.close();
    }
}