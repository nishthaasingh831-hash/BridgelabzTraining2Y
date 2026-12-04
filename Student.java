class Student {
    int rollNo;
    String name;
    int age;
    char grade;
    Student next;

    Student(int rollNo, String name, int age, char grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.next = null;
    }
}

public class Main {
    static Student head = null;

    // Add student at beginning
    static void insertBeginning(int roll, String name, int age, char grade) {
        Student newNode = new Student(roll, name, age, grade);
        newNode.next = head;
        head = newNode;
    }

    // Add student at end
    static void insertEnd(int roll, String name, int age, char grade) {
        Student newNode = new Student(roll, name, age, grade);

        if (head == null) {
            head = newNode;
            return;
        }

        Student temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Add student at specific position (1-based)
    static void insertPosition(int pos, int roll, String name,
                               int age, char grade) {
        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            insertBeginning(roll, name, age, grade);
            return;
        }

        Student temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }

        Student newNode = new Student(roll, name, age, grade);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Delete student by roll number
    static void delete(int roll) {
        if (head == null) return;

        if (head.rollNo == roll) {
            head = head.next;
            return;
        }

        Student temp = head;
        while (temp.next != null && temp.next.rollNo != roll) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Student not found");
        } else {
            temp.next = temp.next.next;
        }
    }

    // Search student by roll number
    static void search(int roll) {
        Student temp = head;

        while (temp != null) {
            if (temp.rollNo == roll) {
                System.out.println("Student Found: " + temp.name);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found");
    }

    // Display all students
    static void display() {
        Student temp = head;

        if (temp == null) {
            System.out.println("No student records");
            return;
        }

        while (temp != null) {
            System.out.println("Roll No: " + temp.rollNo);
            System.out.println("Name: " + temp.name);
            System.out.println("Age: " + temp.age);
            System.out.println("Grade: " + temp.grade);
            System.out.println("----------------");
            temp = temp.next;
        }
    }

    // Update student grade
    static void updateGrade(int roll, char newGrade) {
        Student temp = head;

        while (temp != null) {
            if (temp.rollNo == roll) {
                temp.grade = newGrade;
                System.out.println("Grade updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found");
    }

    public static void main(String[] args) {
        insertBeginning(101, "Aman", 20, 'A');
        insertEnd(102, "Riya", 19, 'B');
        insertPosition(2, 103, "Rahul", 21, 'A');

        System.out.println("Student Records:");
        display();

        search(102);

        updateGrade(102, 'A');

        System.out.println("\nAfter updating grade:");
        display();

        delete(103);

        System.out.println("\nAfter deleting student:");
        display();
    }
}
