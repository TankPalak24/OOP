public class stringoutofbound {

    public static void main(String[] args) {
        String str1="abcd";
        String str2=" ";
        try{
        System.out.println(str1.charAt(5));
        System.out.println(str2.toLowerCase());
        }
        catch(StringIndexOutOfBoundsException se){
System.out.println("string out of bound exc."+"\n"+se.toString());
        }
        finally{
            System.out.println("string over");
        }
        
    }
}