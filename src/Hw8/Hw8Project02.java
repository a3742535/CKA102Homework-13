package Hw8;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

class Train implements Comparable<Train>{
    private int number;
    private String type;
    private String start;
    private String dest;
    private double price;

    public Train(int number, String type, String start, String dest, double price) {
        this.number = number;
        this.type = type;
        this.start = start;
        this.dest = dest;
        this.price = price;
    }

    public void printInfo() {
        System.out.println("車號: " + number + ", 車種: " + type + ", 起點: " + start + ", 終點: " + dest + ", 票價: " + price);
    }

    @Override
    public int compareTo(Train other) {
        if( number == other.number ){
            return 0;
        }

        if( number < other.number ){
            return 1;
        } else {
            return -1;
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Train other = (Train) obj;
        return number == other.number;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + number;
        result = prime * result + ((type == null) ? 0 : type.hashCode());
        return result;
    }
}

public class Hw8Project02 {
    public static void main(String[] args) {
        Set<Train> ts = new TreeSet<>();
        
        ts.add(new Train(202, "普悠瑪", "樹林", "花蓮", 400));
        ts.add(new Train(1254, "區間", "屏東", "基隆", 700));
        ts.add(new Train(118, "自強", "高雄", "台北", 500));
        ts.add(new Train(1288, "區間", "新竹", "基隆", 400));
        ts.add(new Train(122, "自強", "台中", "花蓮", 600));
        ts.add(new Train(1222, "區間", "樹林", "七堵", 300));
        ts.add(new Train(1254, "區間", "屏東", "基隆", 700));

        // printList(ts, "iterator");
        // printList(ts, "for");
        printList(ts, "for-each");
    }

    public static void printList(Set<Train> list, String type) {
        
        if (type.equals("iterator")) {
            Iterator<Train> iterator = list.iterator();
            while (iterator.hasNext()) {
                iterator.next().printInfo();
            }
            return;
        }else if (type.equals("for-each")) {
            for (Train obj : list) {
                obj.printInfo();
            }
        }else if (type.equals("for")) {
            for (int i = 0; i < list.size(); i++) {
                ((Train)list.toArray(new Train[0])[i]).printInfo();
            }
        }
    }
}
