
import java.util.*;

class Prgm4 {

    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(10);
        al.add(60);
        al.add(30);
        al.add(20);
        al.add(50);
        al.add(70);

        System.out.println("Before sorting:");
        System.out.println(al);

        Collections.sort(al);

        System.out.println("After sorting:");
        System.out.println(al);

        System.out.println("Maximum value:");
        System.out.println(Collections.max(al));

        System.out.println("Minimum value:");
        System.out.println(Collections.min(al));

        ArrayList<String> al2 = new ArrayList<>();

        al2.add("Rani");
        al2.add("vani");
        al2.add("sani");
        al2.add("tani");

        System.out.println("Before sorting:");
        System.out.println(al2);

        Collections.sort(al2);

        System.out.println("After sorting:");
        System.out.println(al2);
    }
}
