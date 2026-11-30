
import java.util.*;

class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(100);
        al.add(10);
        al.add(200);
        al.add(400);
        al.add(50);
        al.add(60);
        al.add(70);

        System.out.println(al);

        System.out.println("Enhanced for loop");
        for (int i = 0; i < al.size(); i++) {
            System.out.println(al.get(i));
        }

        System.out.println("Advanced for loop");
        for (Object x : al) {
            System.out.println(x);
        }

        System.out.println("Using Iterator");

        Iterator<Integer> itr = al.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
