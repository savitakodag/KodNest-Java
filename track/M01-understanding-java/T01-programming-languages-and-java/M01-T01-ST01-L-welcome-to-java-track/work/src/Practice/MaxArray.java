
import java.util.Scanner;

public class MaxArray {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        int a[] = new int[5];
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the elements :");
            for (int i = 0; i < a.length - 1; i++) {
                a[i] = sc.nextInt();
            }
        }
        System.out.println("Array Element are:");
        for (int i = 0; i < a.length - 1; i++) {
            System.out.println(a[i] + " ");
        }
        int max = a[0];
        for (int i = 0; i < a.length - 1; i++) {
            max = a[i];

        }
        System.out.println("Max elements are:" + max);
    }

}
