
import java.util.Scanner;

class Swap {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int right = n - 1;
            int left = 0;
            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            for (int i = 0; i < n; i++) {
                System.out.println(arr[i] + " ");
            }
        }
    }

}
