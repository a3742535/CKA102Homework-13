package Hw7;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
public class Hw7Project01 {
    public static void main(String[] args) {
        File file = new File("./src/Hw7/Sample.txt");
        
        // System.out.println( file.getAbsolutePath() );
        
        try {
            FileReader in = new FileReader(file);
            int c;
            int charCount = 0;
            while ((c = in.read()) != -1) {
                charCount++;
            }
            
            int lineCount = 0;
            FileReader in2 = new FileReader(file);
            BufferedReader reader = new BufferedReader(in2);
            while (reader.readLine() != null) {
                lineCount++;
            }
            reader.close();
            in2.close();
            in.close();

            System.out.print( "Sample.txt 檔案共有 " + file.length() + " 個位元組" );
            System.out.print( " 共有 " + charCount + " 個字元" );
            System.out.print( " 共有 " + lineCount + " 列資料" );
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
}
