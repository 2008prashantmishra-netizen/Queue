public class Main {
    public static void main(String[] args) {
        int[] queue = {5, 10, 15, 20, 25};

        if (queue.length == 0) {
            System.out.println("Queue is empty.");
            return;
        }

        int rearElement = queue[queue.length - 1];
        System.out.println("Rear Element: " + rearElement);
    }
}