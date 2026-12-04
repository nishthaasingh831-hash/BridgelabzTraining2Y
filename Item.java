class Item {
    String name;
    int id, quantity;
    double price;
    Item next;

    Item(String name, int id, int quantity, double price) {
        this.name = name;
        this.id = id;
        this.quantity = quantity;
        this.price = price;
        this.next = null;
    }
}

public class Main {
    static Item head = null;

    // Add item at beginning
    static void insertBeginning(String name, int id, int qty, double price) {
        Item newNode = new Item(name, id, qty, price);
        newNode.next = head;
        head = newNode;
    }

    // Add item at end
    static void insertEnd(String name, int id, int qty, double price) {
        Item newNode = new Item(name, id, qty, price);

        if (head == null) {
            head = newNode;
            return;
        }

        Item temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Add item at specific position (1-based)
    static void insertPosition(int pos, String name, int id,
                               int qty, double price) {
        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            insertBeginning(name, id, qty, price);
            return;
        }

        Item temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }

        Item newNode = new Item(name, id, qty, price);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Delete item by ID
    static void delete(int id) {
        if (head == null) return;

        if (head.id == id) {
            head = head.next;
            System.out.println("Item deleted");
            return;
        }

        Item temp = head;

        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Item not found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Item deleted");
        }
    }

    // Update quantity by ID
    static void updateQuantity(int id, int qty) {
        Item temp = head;

        while (temp != null) {
            if (temp.id == id) {
                temp.quantity = qty;
                System.out.println("Quantity updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found");
    }

    // Search by ID
    static void searchById(int id) {
        Item temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Found: " + temp.name);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found");
    }

    // Search by name
    static void searchByName(String name) {
        Item temp = head;

        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name)) {
                System.out.println("Found: ID " + temp.id
                        + ", Quantity " + temp.quantity
                        + ", Price " + temp.price);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found");
    }

    // Calculate total inventory value
    static void totalValue() {
        double total = 0;
        Item temp = head;

        while (temp != null) {
            total += temp.price * temp.quantity;
            temp = temp.next;
        }

        System.out.println("Total Inventory Value: " + total);
    }

    // Display inventory
    static void display() {
        Item temp = head;

        if (temp == null) {
            System.out.println("Inventory is empty");
            return;
        }

        while (temp != null) {
            System.out.println("ID: " + temp.id
                    + ", Name: " + temp.name
                    + ", Quantity: " + temp.quantity
                    + ", Price: " + temp.price);
            temp = temp.next;
        }
    }

    // Merge two sorted lists
    static Item merge(Item a, Item b, String type, boolean ascending) {
        if (a == null) return b;
        if (b == null) return a;

        boolean takeA;

        if (type.equalsIgnoreCase("name")) {
            int result = a.name.compareToIgnoreCase(b.name);
            takeA = ascending ? result <= 0 : result >= 0;
        } else {
            takeA = ascending
                    ? a.price <= b.price
                    : a.price >= b.price;
        }

        if (takeA) {
            a.next = merge(a.next, b, type, ascending);
            return a;
        } else {
            b.next = merge(a, b.next, type, ascending);
            return b;
        }
    }

    // Find middle node
    static Item getMiddle(Item start) {
        if (start == null) return start;

        Item slow = start;
        Item fast = start.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // Merge sort
    static Item mergeSort(Item start, String type, boolean ascending) {
        if (start == null || start.next == null) {
            return start;
        }

        Item middle = getMiddle(start);
        Item second = middle.next;
        middle.next = null;

        Item left = mergeSort(start, type, ascending);
        Item right = mergeSort(second, type, ascending);

        return merge(left, right, type, ascending);
    }

    // Sort by name or price
    static void sort(String type, boolean ascending) {
        head = mergeSort(head, type, ascending);
        System.out.println("Inventory sorted");
    }

    public static void main(String[] args) {
        insertBeginning("Laptop", 101, 5, 50000);
        insertEnd("Mouse", 102, 10, 500);
        insertPosition(2, "Keyboard", 103, 8, 1000);

        System.out.println("Inventory Records:");
        display();

        System.out.println();
        searchById(102);
        searchByName("Laptop");

        updateQuantity(102, 15);

        System.out.println();
        totalValue();

        System.out.println();
        sort("name", true);
        display();

        System.out.println();
        sort("price", false);
        display();

        System.out.println();
        delete(103);
        display();

        System.out.println();
        totalValue();
    }
}
