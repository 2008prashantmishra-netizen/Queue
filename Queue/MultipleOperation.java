public class Main {
    public static void main(String[] args) {
        int[] queue = new int[5];
        int front = 0;
        int rear = -1;

        // Enqueue 10, 20, 30
        queue[++rear] = 10;
        queue[++rear] = 20;
        queue[++rear] = 30;

        // Dequeue
        int deletedElement = queue[front++];

        // Enqueue 40, 50
        queue[++rear] = 40;
        queue[++rear] = 50;

        System.out.println("Deleted Element: " + deletedElement);

        System.out.print("Queue:");
        for (int i = front; i <= rear; i++) {
            System.out.print(" " + queue[i]);
        }
        System.out.println();

        System.out.println("Front: " + queue[front]);
        System.out.println("Rear: " + queue[rear]);
    }
}