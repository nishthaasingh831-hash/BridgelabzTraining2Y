public class Task2 {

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

    public static int searchByTitleRecursive(BookNode head, String query) {

        if (head == null) {
            return 0;
        }

        int count = 0;

        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }

    public static void main(String[] args) {

        BookNode head = new BookNode(
                new Book(101, "Data Structures", "Mark", 400.0));

        head.next = new BookNode(
                new Book(102, "Java Basics", "James", 300.0));

        head.next.next = new BookNode(
                new Book(103, "Python Guide", "Guido", 600.0));

        head.next.next.next = new BookNode(
                new Book(104, "Database Systems", "Raghu", 500.0));

        head.next.next.next.next = new BookNode(
                new Book(105, "Computer Networks", "Andrew", 700.0));

        System.out.println("Recursive Search Results for 'data':");

        int total = searchByTitleRecursive(head, "data");

        System.out.println("Total Matches Found: " + total);
    }
}