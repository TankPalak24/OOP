package lab14;

import java.io.FileOutputStream;
import java.io.IOException;

public class IOfirst {
    public static void main(String[] args) throws IOException {
        FileOutputStream file1=new FileOutputStream(text.);
        String str = "Btech CSE";
        byte []b=str.getBytes();
        file1.write(b);
        file1.close();
        
    }
}
