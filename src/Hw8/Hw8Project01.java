package Hw8;
import java.util.ArrayList;
import java.util.Iterator;
import java.math.BigInteger;
public class Hw8Project01 {
    public static void main(String[] args) {
        ArrayList<Object> list = new ArrayList<>();

        list.add((Integer) 100);
        list.add((Double) 3.14);
        list.add((Long) 21L);
        list.add((Short) (short) 100);
        list.add((Double) 5.1);
        list.add("Kitty");
        list.add((Integer) 100);
        list.add(new Object());
        list.add("Snoopy");
        list.add((BigInteger) BigInteger.valueOf(100));
        
        // 印出這個物件裡的所有元素(使用Iterator, 傳統for與foreach)
        // printList(list, "iterator");
        // printList(list, "for-each");
        // printList(list, "for");

        // 移除不是java.lang.Number相關的物件
        // removeNonNumbers(list);

        // 再次印出這個集合物件的所有元素,觀察是否已將非Number相關的物件移除成功
        // printList(list, "for-each");
    }

    public static void removeNonNumbers(ArrayList<Object> list) {
        for(int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            if(!(obj instanceof Number)) {
                list.remove(i);
                i--;
            }
        }
    }

    public static void printList(ArrayList<Object> list, String type) {
        
        if (type.equals("iterator")) {
            Iterator<Object> iterator = list.iterator();
            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
            return;
        }else if (type.equals("for-each")) {
            for (Object obj : list) {
                System.out.println(obj);
            }
        }else if (type.equals("for")) {
            for (int i = 0; i < list.size(); i++) {
                System.out.println(list.get(i));
            }
        }
    }
}
