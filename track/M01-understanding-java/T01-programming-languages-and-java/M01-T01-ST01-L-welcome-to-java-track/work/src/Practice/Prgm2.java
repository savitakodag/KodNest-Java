
import java.util.*;

class Prgm2 {

    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(19);
        al.add(19);
        al.add(9);
        al.add(1);
        al.add(13);
        al.add(49);

        System.out.println("ArrayList Elements:");
        System.out.println(al);

        // Creating ListIterator
        ListIterator<Integer> lit = al.listIterator();

        // Forward Direction
        System.out.println("Forward Direction:");

        while (lit.hasNext()) {
            System.out.println(lit.next());
        }

        // Backward Direction
        System.out.println("Backward Direction:");

        while (lit.hasPrevious()) {
            System.out.println(lit.previous());
        }
    }
}
