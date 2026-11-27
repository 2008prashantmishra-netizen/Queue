public class Main {
    public static void main(String[] args) {
        int[] queue = {10, 20, 30, 40, 50};

        if (queue.length == 0) {
            System.out.println("Queue is empty.");
            return;
        }

        int deletedElement = queue[0];

        System.out.println("Deleted Element: " + deletedElement);
        System.out.print("Queue:");

        for (int i = 1; i < queue.length; i++) {
            System.out.print(" " + queue[i]);
        }
        System.out.println();
    }
}