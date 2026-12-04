class Movie {
    String title, director;
    int year;
    double rating;
    Movie next, prev;

    Movie(String title, String director, int year, double rating) {
        this.title = title;
        this.director = director;
        this.year = year;
        this.rating = rating;
    }
}

public class Main {
    static Movie head = null, tail = null;

    // Add movie at beginning
    static void insertBeginning(String title, String director,
                                int year, double rating) {
        Movie newNode = new Movie(title, director, year, rating);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // Add movie at end
    static void insertEnd(String title, String director,
                          int year, double rating) {
        Movie newNode = new Movie(title, director, year, rating);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Add movie at specific position (1-based)
    static void insertPosition(int pos, String title, String director,
                               int year, double rating) {
        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            insertBeginning(title, director, year, rating);
            return;
        }

        Movie temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }

        if (temp == tail) {
            insertEnd(title, director, year, rating);
            return;
        }

        Movie newNode = new Movie(title, director, year, rating);
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }

    // Remove movie by title
    static void delete(String title) {
        Movie temp = head;

        while (temp != null && !temp.title.equalsIgnoreCase(title)) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Movie not found");
            return;
        }

        if (temp == head) head = temp.next;
        if (temp == tail) tail = temp.prev;

        if (temp.prev != null) temp.prev.next = temp.next;
        if (temp.next != null) temp.next.prev = temp.prev;

        System.out.println("Movie deleted");
    }

    // Search by director
    static void searchDirector(String director) {
        Movie temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.director.equalsIgnoreCase(director)) {
                System.out.println(temp.title + " - " + temp.director);
                found = true;
            }
            temp = temp.next;
        }

        if (!found) System.out.println("Movie not found");
    }

    // Search by rating
    static void searchRating(double rating) {
        Movie temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.rating == rating) {
                System.out.println(temp.title + " - " + temp.rating);
                found = true;
            }
            temp = temp.next;
        }

        if (!found) System.out.println("Movie not found");
    }

    // Display forward
    static void displayForward() {
        Movie temp = head;

        System.out.println("Movies in Forward Order:");
        while (temp != null) {
            System.out.println(temp.title + " | " + temp.director
                    + " | " + temp.year + " | " + temp.rating);
            temp = temp.next;
        }
    }

    // Display reverse
    static void displayReverse() {
        Movie temp = tail;

        System.out.println("Movies in Reverse Order:");
        while (temp != null) {
            System.out.println(temp.title + " | " + temp.director
                    + " | " + temp.year + " | " + temp.rating);
            temp = temp.prev;
        }
    }

    // Update rating by movie title
    static void updateRating(String title, double newRating) {
        Movie temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                temp.rating = newRating;
                System.out.println("Rating updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Movie not found");
    }

    public static void main(String[] args) {
        insertBeginning("Inception", "Christopher Nolan", 2010, 8.8);
        insertEnd("Titanic", "James Cameron", 1997, 7.9);
        insertPosition(2, "Interstellar", "Christopher Nolan", 2014, 8.6);

        displayForward();
        System.out.println();

        displayReverse();
        System.out.println();

        searchDirector("Christopher Nolan");
        searchRating(7.9);

        updateRating("Titanic", 8.0);

        delete("Interstellar");

        System.out.println();
        displayForward();
    }
}
