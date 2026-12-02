
import java.util.*;

class StudentAppHashMap {

    public static void main(String[] args) {

        StudentHashMap s1 = new StudentHashMap(101, "Rani", 77.77);
        StudentHashMap s2 = new StudentHashMap(102, "Vani", 88.77);
        StudentHashMap s3 = new StudentHashMap(103, "Sani", 99.09);

        HashMap<Integer, StudentHashMap> hm = new HashMap<>();

        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);

        System.out.println(hm);

        System.out.println("Keys........");

        Set<Integer> res1 = hm.keySet();
        Iterator<Integer> itr = res1.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        System.out.println("Values..........");

        Collection<StudentHashMap> res2 = hm.values();
        Iterator<StudentHashMap> itr1 = res2.iterator();

        while (itr1.hasNext()) {
            System.out.println(itr1.next());
        }

        System.out.println("Keys and Values......");

        Set<Map.Entry<Integer, StudentHashMap>> res3 = hm.entrySet();
        Iterator<Map.Entry<Integer, StudentHashMap>> itr2
                = res3.iterator();

        while (itr2.hasNext()) {
            System.out.println(itr2.next());
        }

        System.out.println("Get value:");
        System.out.println(hm.get(1));

        System.out.println("Contains key 2:");
        System.out.println(hm.containsKey(2));

        System.out.println("Contains key 10:");
        System.out.println(hm.containsKey(10));

        System.out.println("Get key 10:");
        System.out.println(hm.get(10));
    }
}
