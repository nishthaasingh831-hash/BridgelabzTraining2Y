class Process {
    int pid, burstTime, remainingTime, priority;
    int waitingTime, turnAroundTime;
    Process next;

    Process(int pid, int burstTime, int priority) {
        this.pid = pid;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.priority = priority;
        this.next = null;
    }
}

public class Main {
    static Process head = null;
    static Process tail = null;

    // Add process at end
    static void addProcess(int pid, int burst, int priority) {
        Process newNode = new Process(pid, burst, priority);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    // Remove process by ID
    static void removeProcess(int pid) {
        if (head == null) return;

        Process temp = head;
        Process prev = tail;

        do {
            if (temp.pid == pid) {
                if (head == tail) {
                    head = tail = null;
                } else {
                    prev.next = temp.next;

                    if (temp == head) head = temp.next;
                    if (temp == tail) tail = prev;

                    tail.next = head;
                }
                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);
    }

    // Display remaining processes
    static void display() {
        if (head == null) {
            System.out.println("No processes remaining");
            return;
        }

        Process temp = head;

        do {
            System.out.println("P" + temp.pid +
                    " Remaining Time: " + temp.remainingTime);
            temp = temp.next;
        } while (temp != head);
    }

    // Round Robin Scheduling
    static void roundRobin(int quantum) {
        int currentTime = 0;
        int totalWaiting = 0;
        int totalTurnAround = 0;
        int count = 0;

        // Calculate total number of processes
        if (head == null) return;

        Process temp = head;
        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        System.out.println("Round Robin Scheduling:");

        while (head != null) {
            Process current = head;

            int executionTime = Math.min(quantum,
                                         current.remainingTime);

            current.remainingTime -= executionTime;
            currentTime += executionTime;

            System.out.println("Process P" + current.pid +
                    " executed for " + executionTime);

            if (current.remainingTime == 0) {
                current.turnAroundTime = currentTime;
                current.waitingTime =
                        current.turnAroundTime - current.burstTime;

                totalWaiting += current.waitingTime;
                totalTurnAround += current.turnAroundTime;

                int finishedId = current.pid;
                removeProcess(finishedId);

                System.out.println("Process P" + finishedId +
                        " completed");
            } else {
                // Move current process to the end
                if (current.next != current) {
                    head = current.next;
                    tail = current;
                }
            }

            System.out.println("Processes after round:");
            display();
            System.out.println("-------------------");
        }

        System.out.println("Average Waiting Time: " +
                (double) totalWaiting / count);

        System.out.println("Average Turnaround Time: " +
                (double) totalTurnAround / count);
    }

    public static void main(String[] args) {
        addProcess(1, 10, 1);
        addProcess(2, 5, 2);
        addProcess(3, 8, 1);

        int timeQuantum = 2;

        roundRobin(timeQuantum);
    }
}
