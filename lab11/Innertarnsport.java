package leb11;

interface tarnsport {
void deliver();
    
}
abstract class Animal
{
    abstract void come();
  

}
class Tiger extends Animal{
void come(){
    System.out.println("tiger is come");
}

}
class Camel extends Animal implements tarnsport{
     void come()
    {
System.out.println("camel is come");
    }
    public void deliver()
    {
        System.out.println("camel");
    }
}
class Deer extends Animal{
    void come(){
        System.out.println("deer is come");
    }
}
class Donkey extends Animal implements tarnsport{
     void come()
    {
 System.out.println("camel is come");
    }
    public void deliver()
    {
        System.out.println("donkey");
    }

}
public class Innertarnsport {

    public static void main(String[] args) {
    Animal[] animals=new Animal[4];
    animals[0]=new Tiger();
    animals[1]=new Camel();
    animals[2]=new Deer();
    animals[3]=new Donkey();

        ((tarnsport) animals[1]).deliver();
        ((tarnsport) animals[3]).deliver();

    
    
    animals[0].come();
    animals[1].come();
    animals[2].come();
    animals[3].come();
    
    
    

    }
}
