
import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            // Read the number of days
            int days = sc.nextInt();
            int total = 0;

            for (int i = 1; i <= days; i++) {
                total = total + sc.nextInt();
            }

            String status;

            if (total >= 20) {
                status = "Strong progress";
            } else if (total >= 10) {
                status = "Keep improving";
            } else {
                status = "Needs more practice";
            }

            // Calculate the total and display the progress status
            System.out.println("Total solved: " + total);
            System.out.println("Status: " + status);
        }
    }
}
