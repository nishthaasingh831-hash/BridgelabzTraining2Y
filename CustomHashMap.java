class CustomHashMap {

    static class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    Node[] table;
    int size = 10;

    CustomHashMap() {
        table = new Node[size];
    }

    // Insert or update
    void put(int key, int value) {

        int index = key % size;

        Node current = table[index];

        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        Node newNode = new Node(key, value);
        newNode.next = table[index];
        table[index] = newNode;
    }

    // Retrieve value
    int get(int key) {

        int index = key % size;

        Node current = table[index];

        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }

        return -1;
    }

    // Delete key
    void remove(int key) {

        int index = key % size;

        Node current = table[index];
        Node previous = null;

        while (current != null) {

            if (current.key == key) {

                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                return;
            }

            previous = current;
            current = current.next;
        }
    }

    public static void main(String[] args) {

        CustomHashMap map = new CustomHashMap();

        map.put(1, 100);
        map.put(2, 200);
        map.put(11, 300);

        System.out.println("Value of key 1: " + map.get(1));
        System.out.println("Value of key 2: " + map.get(2));
        System.out.println("Value of key 11: " + map.get(11));

        map.remove(2);

        System.out.println("After deletion: " + map.get(2));
    }
}
