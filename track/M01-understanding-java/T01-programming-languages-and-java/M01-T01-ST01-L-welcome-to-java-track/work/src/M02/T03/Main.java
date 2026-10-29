
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter your name:");
            String firstName = scanner.next();

            System.out.println("Enter problems solved:");
            int problemSolved = scanner.nextInt();

            System.out.println("Enter assessment percentage:");
            double assessmentPercentage = scanner.nextDouble();

            System.out.println("Learner: " + firstName);
            System.out.println("Problems solved: " + problemSolved);
            System.out.println("Assessment: " + assessmentPercentage);
        }
    }
}
