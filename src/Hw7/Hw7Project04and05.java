package Hw7;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
public class Hw7Project04and05 {
    public static void main(String[] args) {
        Object[] obj = new Object[4];

        obj[0]  = new Dog("狗1");
        obj[1]  = new Dog("狗2");
        obj[2]  = new Cat("貓1");
        obj[3]  = new Cat("貓2");

        File tar = new File("./src/Hw7/Object.ser");
        outputObjects(obj, tar);
        inputObjects(tar);
    }

    public static void inputObjects(File tar) {
        try {
            FileInputStream fis = new FileInputStream(tar);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    Object obj = ois.readObject();
                    if (obj == null) break;
                    if (obj instanceof Dog) {
                        ((Dog) obj).speak();
                    } else if (obj instanceof Cat) {
                        ((Cat) obj).speak();
                    }
                } catch (IOException e) {
                    break;
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                    break;
                }
            }

            ois.close();
            fis.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void outputObjects(Object[] obj, File tar) {
        try {
            FileOutputStream fos = new FileOutputStream(tar);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            for (Object o : obj) {
                oos.writeObject(o);
            }

            oos.writeObject(obj);
            oos.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
