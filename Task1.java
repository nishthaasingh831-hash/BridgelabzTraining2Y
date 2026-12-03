public class Task1 {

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
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }

    static class BookNode {
        Book data;
        BookNode next;

        BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    public static BookNode removeDuplicates(BookNode head) {

        BookNode current = head;

        while (current != null && current.next != null) {

            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }

    public static void main(String[] args) {

        BookNode head = new BookNode(
                new Book(101, "Data Structures", "Mark", 400.0));

        head.next = new BookNode(
                new Book(101, "Data Structures", "Mark", 400.0));

        head.next.next = new BookNode(
                new Book(102, "Java Basics", "James", 300.0));

        head.next.next.next = new BookNode(
                new Book(103, "Python Guide", "Guido", 600.0));

        head.next.next.next.next = new BookNode(
                new Book(104, "Database Systems", "Raghu", 500.0));

        head.next.next.next.next.next = new BookNode(
                new Book(105, "Computer Networks", "Andrew", 700.0));

        head = removeDuplicates(head);

        System.out.println("Unique Catalog:");

        BookNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}