
import java.util.*;

class TreeMapDemo {

    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>();
        tm.put(39, "ravi");
        tm.put(45, "kishu");
        tm.put(29, "ragu");
        System.out.println(tm);

        System.out.println("Advanced for loop");
        for (Map.Entry<Integer, String> entry : tm.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}
