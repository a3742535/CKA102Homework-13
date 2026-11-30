package Hw7;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
public class Hw7Project02 {
    public static void main(String[] args) throws IOException {
        File tgr = new File("./src/Hw7/Data.txt");

        String content = tgr.exists() ? tgr.length() > 0 ? "\n" : "" : "";
        for(int i = 0; i <= 10; i++){
            int rdn = (int)(Math.random() * 1000);
            content += rdn + " ";
        }

        FileOutputStream out = new FileOutputStream(tgr,true);
        out.write(content.getBytes());
        out.close();
    }
}
