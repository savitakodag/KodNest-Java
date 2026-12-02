
import java.util.*;

class HashMapDmeo1 {

    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap();
        hm.put(29, "ravi");
        hm.put(26, "sani");
        hm.put(29, "shravni");
        System.out.println(hm);
        System.out.println("Advanced for loop");
        for (Map.Entry<Integer, String> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}
