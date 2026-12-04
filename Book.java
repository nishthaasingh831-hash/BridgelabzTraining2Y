
class Book {
    String title, author, genre;
    int bookId;
    boolean available;
    Book next, prev;

    Book(String title, String author, String genre,
         int bookId, boolean available) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.bookId = bookId;
        this.available = available;
    }
}

public class Main {
    static Book head = null, tail = null;

    // Add book at beginning
    static void insertBeginning(String title, String author,
                                String genre, int id, boolean status) {
        Book newNode = new Book(title, author, genre, id, status);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // Add book at end
    static void insertEnd(String title, String author,
                          String genre, int id, boolean status) {
        Book newNode = new Book(title, author, genre, id, status);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Add book at specific position (1-based)
    static void insertPosition(int pos, String title, String author,
                               String genre, int id, boolean status) {
        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            insertBeginning(title, author, genre, id, status);
            return;
        }

        Book temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }

        if (temp == tail) {
            insertEnd(title, author, genre, id, status);
            return;
        }

        Book newNode = new Book(title, author, genre, id, status);

        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }

    // Remove book by ID
    static void delete(int id) {
        Book temp = head;

        while (temp != null && temp.bookId != id) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Book not found");
            return;
        }

        if (temp == head) head = temp.next;
        if (temp == tail) tail = temp.prev;

        if (temp.prev != null) temp.prev.next = temp.next;
        if (temp.next != null) temp.next.prev = temp.prev;

        System.out.println("Book deleted");
    }

    // Search by title
    static void searchTitle(String title) {
        Book temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                System.out.println("Book Found: " + temp.title
                        + " by " + temp.author);
                found = true;
            }
            temp = temp.next;
        }

        if (!found) System.out.println("Book not found");
    }

    // Search by author
    static void searchAuthor(String author) {
        Book temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.author.equalsIgnoreCase(author)) {
                System.out.println("Book Found: " + temp.title);
                found = true;
            }
            temp = temp.next;
        }

        if (!found) System.out.println("Book not found");
    }

    // Update availability status
    static void updateStatus(int id, boolean status) {
        Book temp = head;

        while (temp != null) {
            if (temp.bookId == id) {
                temp.available = status;
                System.out.println("Availability updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Book not found");
    }

    // Display books in forward order
    static void displayForward() {
        Book temp = head;

        System.out.println("Books in Forward Order:");

        while (temp != null) {
            System.out.println("ID: " + temp.bookId
                    + ", Title: " + temp.title
                    + ", Author: " + temp.author
                    + ", Genre: " + temp.genre
                    + ", Available: " + temp.available);

            temp = temp.next;
        }
    }

    // Display books in reverse order
    static void displayReverse() {
        Book temp = tail;

        System.out.println("Books in Reverse Order:");

        while (temp != null) {
            System.out.println("ID: " + temp.bookId
                    + ", Title: " + temp.title
                    + ", Author: " + temp.author
                    + ", Genre: " + temp.genre
                    + ", Available: " + temp.available);

            temp = temp.prev;
        }
    }

    // Count total books
    static void countBooks() {
        int count = 0;
        Book temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Total Books: " + count);
    }

    public static void main(String[] args) {
        insertBeginning("Java Programming", "James Gosling",
                "Programming", 101, true);

        insertEnd("Wings of Fire", "A.P.J. Abdul Kalam",
                "Autobiography", 102, true);

        insertPosition(2, "Clean Code", "Robert Martin",
                "Programming", 103, false);

        displayForward();

        System.out.println();
        searchTitle("Clean Code");
        searchAuthor("James Gosling");

        System.out.println();
        updateStatus(103, true);

        System.out.println();
        displayReverse();

        System.out.println();
        countBooks();

        System.out.println();
        delete(103);

        System.out.println();
        displayForward();
        countBooks();
    }
}
