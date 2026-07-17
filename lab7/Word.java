import java.util.Scanner;

 class Word {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    int totalA = 0;
    int totalE = 0;
    int totalI = 0;
    int totalO = 0;
    int totalU = 0;+++++++++++++++++++

    while(true)
    {
        System.out.println("enter a string= ");
        String s = sc.nextLine();
        if (s.equalsIgnoreCase("quit")) {
            break;
        }
        s=s.toLowerCase();
        int a = 0;
        int e = 0;
        int i = 0;
        int o = 0;
        int u = 0;
        for (int j = 0; j< s.length(); j++) {
            char ch = s.charAt(j);
            switch (ch) {
                case 'a':
                    a++;
                    totalA++;
                    break;
                case 'e':
                    e++;
                    totalE++;
                    break;
                case 'i':
                    i++;
                    totalI++;
                    break;
                case 'o':
                    o++;
                    totalO++;
                    break;
                case 'u':
                    u++;
                    totalU++;
                    break;

            }
        }
            
            System.out.println("count vowel in each sentence");
            System.out.println("a= "+a);
            System.out.println("e= "+e);
            System.out.println("i= "+i);
            System.out.println("o= "+o);
            System.out.println("u= "+u);
    }
            System.out.println("total vowel count");
            System.out.println("A= "+totalA);
            System.out.println("E= "+totalE);
            System.out.println("I= "+totalI);
            System.out.println("O= "+totalO);
            System.out.println("U= "+totalU);

            }
        
            }
        
 

