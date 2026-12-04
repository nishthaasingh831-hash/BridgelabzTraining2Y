
class Node {
    String text;
    Node prev, next;

    Node(String text) {
        this.text = text;
    }
}

public class Main {
    static Node head, tail, current;
    static int size = 0;
    static final int MAX_HISTORY = 10;

    // Add new text state
    static void addState(String text) {
        Node newNode = new Node(text);

        // Remove redo history
        if (current != null) {
            current.next = null;
            tail = current;
        }

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        current = newNode;
        size++;

        // Maintain maximum history size
        if (size > MAX_HISTORY) {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    // Undo operation
    static void undo() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Undo: " + current.text);
        } else {
            System.out.println("Nothing to undo!");
        }
    }

    // Redo operation
    static void redo() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Redo: " + current.text);
        } else {
            System.out.println("Nothing to redo!");
        }
    }

    // Display current text
    static void display() {
        if (current == null) {
            System.out.println("Text is empty!");
        } else {
            System.out.println("Current Text: " + current.text);
        }
    }

    public static void main(String[] args) {

        addState("Hello");
        addState("Hello World");
        addState("Hello World Java");
        addState("Hello World Java Programming");

        display();

        undo();
        undo();

        display();

        redo();

        display();

        // Adding new text removes redo history
        addState("Hello Java");

        display();

        redo();
    }
}
