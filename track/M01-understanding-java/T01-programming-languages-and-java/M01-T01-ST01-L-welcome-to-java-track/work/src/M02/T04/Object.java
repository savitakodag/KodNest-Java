
import java.util.Scanner;

class Object {

    int id;
    String name;
    String course;
    double javaScore;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Object b1 = new Object();
            b1.id = sc.nextInt();
            b1.name = sc.next();
            b1.course = sc.next();
            b1.javaScore = sc.nextDouble();
            System.out.println(" Student ID: " + b1.id);
            System.out.println(" Student Name: " + b1.name);
            System.out.println(" Student Course: " + b1.course);

            System.out.println(" Student javaScore: " + b1.javaScore);
        }
    }
}
