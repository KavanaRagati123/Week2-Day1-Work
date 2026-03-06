import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take number of elements
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;

        // Input elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];   // Add element to sum
        }

        // Print sum
        System.out.println("Sum of all elements = " + sum);

        sc.close();
    }
}