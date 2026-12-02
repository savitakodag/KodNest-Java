
import java.util.*;

class LinkedHashMapDemo {

    public static void main(String[] args) {
        LinkedHashMap<Integer, String> lhm = new LinkedHashMap();

        lhm.put(30, "Ravi");
        lhm.put(10, "savi");
        lhm.put(40, "dhavi");
        System.out.println(lhm);
        System.out.println("Advanced for loop");
        for (Map.Entry<Integer, String> entry : lhm.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }

    }
}
