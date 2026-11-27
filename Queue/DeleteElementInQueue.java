public class DeleteElementInQueue {
    public static void main(String[] args) {
        int[] queue = {15, 25, 35, 45, 55};

        if (queue.length == 0) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("Front Element: " + queue[0]);
    }
}