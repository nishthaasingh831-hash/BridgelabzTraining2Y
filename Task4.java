public class Task4 {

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

    static class ReturnStack {

        BookNode top;

        // Push: Add book to top
        public void returnBook(Book book) {

            BookNode newNode = new BookNode(book);

            newNode.next = top;
            top = newNode;
        }

        // Pop: Remove and return top book
        public Book processReturn() {

            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }

            Book book = top.data;
            top = top.next;

            return book;
        }

        // Peek: View top book
        public Book peekTopReturn() {

            if (top == null) {
                return null;
            }

            return top.data;
        }
    }

    public static void main(String[] args) {

        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b3 = new Book(105, "Computer Networks", "Andrew", 700.0);

        ReturnStack stack = new ReturnStack();

        // Push books
        stack.returnBook(b1);
        stack.returnBook(b2);
        stack.returnBook(b3);

        // Peek
        System.out.println("Top of Drop-Box: " + stack.peekTopReturn());

        // Pop
        System.out.println("Processed Return: " + stack.processReturn());

        // Peek again
        System.out.println("Next Top of Drop-Box: " + stack.peekTopReturn());
    }
}