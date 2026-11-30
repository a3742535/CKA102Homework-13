package Hw7;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Hw7Project03 {
    public static void main(String[] args) {
        copyFile("./src/Hw7/Sample.txt", "./src/Hw7/destination.txt");
    }

    public static void copyFile(String from, String to) {
        File fromFile = new File(from);
        File toFile = new File(to);

        if( !fromFile.exists() ){
            System.out.println("來源檔案不存在！");
            return;
        }
        if( !fromFile.isFile() ){
            System.out.println("來源不是檔案！");
            return;
        }
        
        try {
            FileReader fr = new FileReader(fromFile);
            FileWriter fw = new FileWriter(toFile);
            int c;
            while((c = fr.read()) != -1){
                fw.write(c);
            }
            fr.close();
            fw.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
