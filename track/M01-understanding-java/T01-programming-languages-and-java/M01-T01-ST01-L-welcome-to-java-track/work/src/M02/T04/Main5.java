
import java.util.Scanner;

public class Main5 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            // First student
            int id1 = sc.nextInt();
            String name1 = sc.next();
            int javaScore1 = sc.nextInt();

            // Second student
            int id2 = sc.nextInt();
            String name2 = sc.next();
            int javaScore2 = sc.nextInt();

            // Display first student
            System.out.println(id1 + " - " + name1 + " - " + javaScore1);

            // Display second student
            System.out.println(id2 + " - " + name2 + " - " + javaScore2);

            // Compare Java scores
            if (javaScore1 > javaScore2) {
                System.out.println(name1 + " has the higher Java score.");
            } else if (javaScore2 > javaScore1) {
                System.out.println(name2 + " has the higher Java score.");
            } else {
                System.out.println("Both students have the same Java score.");
            }
        }
    }
}
