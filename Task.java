class Task {
    int taskId;
    String taskName, dueDate;
    int priority;
    Task next;

    Task(int taskId, String taskName, int priority, String dueDate) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.priority = priority;
        this.dueDate = dueDate;
        this.next = null;
    }
}

public class Main {
    static Task head = null;
    static Task current = null;

    // Add task at beginning
    static void insertBeginning(int id, String name, int priority, String date) {
        Task newNode = new Task(id, name, priority, date);

        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            Task temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }

            newNode.next = head;
            temp.next = newNode;
            head = newNode;
        }

        if (current == null) current = head;
    }

    // Add task at end
    static void insertEnd(int id, String name, int priority, String date) {
        Task newNode = new Task(id, name, priority, date);

        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            Task temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.next = head;
        }

        if (current == null) current = head;
    }

    // Add task at specific position (1-based)
    static void insertPosition(int pos, int id, String name,
                               int priority, String date) {
        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            insertBeginning(id, name, priority, date);
            return;
        }

        if (head == null) {
            System.out.println("Invalid position");
            return;
        }

        Task temp = head;

        for (int i = 1; i < pos - 1 && temp.next != head; i++) {
            temp = temp.next;
        }

        if (pos > 1 && temp.next == head && pos - 1 > 1) {
            System.out.println("Invalid position");
            return;
        }

        if (temp.next == head) {
            insertEnd(id, name, priority, date);
            return;
        }

        Task newNode = new Task(id, name, priority, date);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Remove task by Task ID
    static void delete(int id) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Task temp = head;
        Task prev = null;

        do {
            if (temp.taskId == id) {
                if (temp == head && temp.next == head) {
                    head = null;
                    current = null;
                } else {
                    if (temp == head) {
                        Task last = head;
                        while (last.next != head) {
                            last = last.next;
                        }
                        head = head.next;
                        last.next = head;
                    } else {
                        prev.next = temp.next;
                    }

                    if (current == temp) {
                        current = temp.next;
                    }
                }

                System.out.println("Task deleted");
                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);

        System.out.println("Task not found");
    }

    // View current task
    static void viewCurrentTask() {
        if (current == null) {
            System.out.println("No tasks available");
            return;
        }

        System.out.println("Current Task: " + current.taskName);
    }

    // Move to next task
    static void nextTask() {
        if (current == null) {
            System.out.println("No tasks available");
            return;
        }

        current = current.next;
        System.out.println("Next Task: " + current.taskName);
    }

    // Display all tasks
    static void display() {
        if (head == null) {
            System.out.println("No tasks available");
            return;
        }

        Task temp = head;

        System.out.println("All Tasks:");
        do {
            System.out.println("ID: " + temp.taskId
                    + ", Name: " + temp.taskName
                    + ", Priority: " + temp.priority
                    + ", Due Date: " + temp.dueDate);

            temp = temp.next;
        } while (temp != head);
    }

    // Search task by priority
    static void searchPriority(int priority) {
        if (head == null) {
            System.out.println("No tasks available");
            return;
        }

        Task temp = head;
        boolean found = false;

        do {
            if (temp.priority == priority) {
                System.out.println("Task Found: " + temp.taskName);
                found = true;
            }

            temp = temp.next;
        } while (temp != head);

        if (!found) {
            System.out.println("Task not found");
        }
    }

    public static void main(String[] args) {
        insertBeginning(1, "Study Java", 1, "05-12-2026");
        insertEnd(2, "Complete Assignment", 2, "06-12-2026");
        insertPosition(2, 3, "Practice DSA", 1, "07-12-2026");

        display();

        System.out.println();
        viewCurrentTask();

        nextTask();
        nextTask();

        System.out.println();
        searchPriority(1);

        System.out.println();
        delete(3);

        display();
    }
}
