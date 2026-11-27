import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] queue = new int[n];

        for (int i = 0; i < n; i++) {
            queue[i] = input.nextInt(); // Enqueue
        }

        System.out.print("Queue:");
        for (int value : queue) {
            System.out.print(" " + value);
        }
        System.out.println();

        input.close();
    }
}