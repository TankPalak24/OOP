class staticmethod {
     void multiplication(int a,int b)
     {
        System.out.println("a*b= "+(a*b));
     }
     static void division(int a,int b)
     {
System.out.println("a/b= "+(a/b));
     }
     void addition(int a,int b)
     {
          System.out.println("a+b= "+(a+b));
     }
     static void sub(int a,int b)
     {
          System.out.println("a-b= "+(a-b));
     }
}


public class Innerstaticmethod {

    public static void main(String[] args) {
     //for nonstatic method-----------------
     staticmethod s1=new staticmethod();
     s1.multiplication(10, 10);
     //for static method------------------------
     new staticmethod().division(100, 20);
     //for nonstatic method----------------------
     staticmethod s2=new staticmethod();
     s1.addition(12, 30);
     //for static method--------------------
     new staticmethod().sub(45,25);
    }
}

     

  

