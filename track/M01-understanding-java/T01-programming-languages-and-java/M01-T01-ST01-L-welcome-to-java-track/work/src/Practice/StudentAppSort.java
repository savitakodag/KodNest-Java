
import java.util.ArrayList;
import java.util.Collections;

class StudentAppSort {

    public static void main(String[] args) {
        StudentSort s1 = new StudentSort(11, "Savita", 75.66);
        StudentSort s2 = new StudentSort(12, "Snehal", 96.66);
        StudentSort s3 = new StudentSort(13, "pooja", 88.88);

        ArrayList al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);
        System.out.println(al);
        Collections.sort(al);

        System.out.println(al);

    }
}
