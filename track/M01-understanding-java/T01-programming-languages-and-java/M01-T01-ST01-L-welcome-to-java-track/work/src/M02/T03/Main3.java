
import java.util.Scanner;

public class Main3 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            // Read income and expenses
            double monthlyIncome = sc.nextDouble();
            double rentExpense = sc.nextDouble();
            double foodExpense = sc.nextDouble();
            double travelExpense = sc.nextDouble();

            // Calculate and display the budget details
            double totalExpenses = rentExpense + foodExpense + travelExpense;
            double remainingAmount = monthlyIncome - totalExpenses;

            String status;

            if (remainingAmount >= 0) {
                status = "Within budget";
            } else {
                status = "Over budget";
            }

            System.out.println("Total expense: " + totalExpenses);
            System.out.println("Remaining: " + remainingAmount);
            System.out.println("Status: " + status);
        }
    }
}
