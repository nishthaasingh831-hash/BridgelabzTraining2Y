public class Task3 {

    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public String toString() {
            return "[" + bookId + "] " + title;
        }
    }

    static class HistoryNode {
        Book data;
        HistoryNode prev;
        HistoryNode next;

        HistoryNode(Book data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    static class ReadingHistory {

        HistoryNode head;
        HistoryNode tail;

        // Add book at the end
        public void addHistory(Book book) {

            HistoryNode newNode = new HistoryNode(book);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Remove book by ID
        public boolean removeHistory(int bookId) {

            HistoryNode current = head;

            while (current != null) {

                if (current.data.bookId == bookId) {

                    if (current == head) {
                        head = current.next;
                    } else {
                        current.prev.next = current.next;
                    }

                    if (current == tail) {
                        tail = current.prev;
                    } else {
                        current.next.prev = current.prev;
                    }

                    return true;
                }

                current = current.next;
            }

            return false;
        }

        // Display forward
        public void displayForward() {

            HistoryNode current = head;

            System.out.print("History (Forward): ");

            while (current != null) {
                System.out.print(current.data);

                if (current.next != null) {
                    System.out.print(" <-> ");
                }

                current = current.next;
            }

            System.out.println();
        }

        // Display backward
        public void displayBackward() {

            HistoryNode current = tail;

            System.out.print("History (Backward): ");

            while (current != null) {
                System.out.print(current.data);

                if (current.prev != null) {
                    System.out.print(" <-> ");
                }

                current = current.prev;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(102, "Java Basics", "James", 300.0);
        Book b3 = new Book(104, "Database Systems", "Raghu", 500.0);

        ReadingHistory history = new ReadingHistory();

        // Add books
        history.addHistory(b1);
        history.addHistory(b2);
        history.addHistory(b3);

        // Remove book with ID 102
        history.removeHistory(102);

        // Display history
        history.displayForward();
        history.displayBackward();
    }
}