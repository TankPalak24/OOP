import java.util.Scanner;

class Game {
    void play()
    {
        System.out.println("indoor-outdoor");
    }

}
class Cricket extends Game{
    void play()
    {
        System.out.println("outdoor");
    }
}
class Badminton extends Game{
    void play()
    {
        System.out.println("indoor");
    }
}
class Tennis extends Game{
    void play()
    {
        System.out.println("mix");
    }
}
public class dmdfor {

    public static void main(String[] args) {
        Game g=new Game();
        Cricket c=new Cricket();
        Badminton b=new Badminton();
        Tennis t=new Tennis();
        Scanner s=new Scanner(System.in);
        System.out.println("enter game= ");
        String op=s.nextLine();
        if(op.equals("cricket"))
        {
            g=c;
        }
        else if(op.equals("badminton"))
        {
            g=b;
        }
        else if(op.equals("tennis"))
        {
            g=t;
        }
        g.play();

    }
    
}