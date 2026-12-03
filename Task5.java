public class Task5 {

    static class QueueNode {
        String studentName;
        QueueNode next;

        QueueNode(String studentName) {
            this.studentName = studentName;
            this.next = null;
        }
    }

    static class ReservationQueue {

        QueueNode front;
        QueueNode rear;

        // Enqueue
        public void joinWaitlist(String studentName) {

            QueueNode newNode = new QueueNode(studentName);

            if (rear == null) {
                front = newNode;
                rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        // Dequeue
        public String allocateBook() {

            if (front == null) {
                return null;
            }

            String student = front.studentName;

            front = front.next;

            if (front == null) {
                rear = null;
            }

            return student;
        }

        // Display Queue
        public void displayWaitlist() {

            QueueNode current = front;

            System.out.print("Current Waitlist: ");

            while (current != null) {

                System.out.print(current.studentName);

                if (current.next != null) {
                    System.out.print(" -> ");
                }

                current = current.next;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        ReservationQueue queue = new ReservationQueue();

        // Add students
        queue.joinWaitlist("Aarav");
        queue.joinWaitlist("Priya");
        queue.joinWaitlist("Rohan");

        // Allocate book
        System.out.println("Allocated book to: " + queue.allocateBook());

        // Display remaining students
        queue.displayWaitlist();
    }
}