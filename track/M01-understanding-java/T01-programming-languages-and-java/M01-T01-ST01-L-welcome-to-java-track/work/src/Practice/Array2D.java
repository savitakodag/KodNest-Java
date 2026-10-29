
import java.util.Scanner;

public class Array2D {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        int a[][] = new int[3][5];
        try (Scanner sc = new Scanner(System.in)) {
            //int a[][]=new int[3][5];
            for (int i = 0; i <= 2; i++) {
                for (int j = 0; j <= 4; j++) {
                    a[i][j] = sc.nextInt();
                }
            }
            System.out.println("Elents are");
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j <= 4; j++) {
                    System.out.print(a[i][j] + " ");
                }
                System.out.println();
            }
        }
    }

}
