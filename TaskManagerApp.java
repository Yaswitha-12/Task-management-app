import java.lang;
import java.util.HashMap;
import java.util.Scanner;

// Abstract class
abstract class AbstractTaskList {
    abstract void addTask(String name, int priority);
    abstract void showTasks();
    abstract void showTasksBackward();
    abstract void deleteTask(String name);
}

// Node class
class TaskNode {
    String taskName;
    int priority;
    TaskNode next;
    TaskNode prev;

    TaskNode(String name, int priority) {
        this.taskName = name;
        this.priority = priority;
        this.next = null;
        this.prev = null;
    }
}

// Doubly Linked List Implementation
class DoublyTaskList extends AbstractTaskList {
    private TaskNode head;

    // Add Task
    void addTask(String name, int priority) {
        TaskNode newNode = new TaskNode(name, priority);
        if (head == null) {
            head = newNode;
        } else {
            TaskNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }
    }

    // Show tasks (forward)
    void showTasks() {
        if (head == null) {
            System.out.println("No tasks to display!");
            return;
        }
        TaskNode temp = head;
        while (temp != null) {
            System.out.print("[Task:\"" + temp.taskName + "\", Priority:" + temp.priority + "]");
            if (temp.next != null) System.out.print(" <-> ");
            temp = temp.next;
        }
        System.out.println(" -> null");
    }

    // Show tasks (backward)
    void showTasksBackward() {
        if (head == null) {
            System.out.println("No tasks to display!");
            return;
        }
        TaskNode temp = head;
        while (temp.next != null) { // move to last node
            temp = temp.next;
        }
        while (temp != null) {
            System.out.print("[Task:\"" + temp.taskName + "\", Priority:" + temp.priority + "]");
            if (temp.prev != null) System.out.print(" <-> ");
            temp = temp.prev;
        }
        System.out.println(" -> null");
    }

    // Delete task by name
    void deleteTask(String name) {
        if (head == null) {
            System.out.println("No tasks available!");
            return;
        }

        TaskNode temp = head;

        while (temp != null && !temp.taskName.equalsIgnoreCase(name)) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Task not found!");
            return;
        }

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        } else {
            head = temp.next; // deleting first node
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }

        System.out.println("Task \"" + name + "\" deleted successfully!");
    }
}

// Main Menu Driver
public class TaskManagerApp {

    private static HashMap<lang.Object, lang.Object> accounts;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AbstractTaskList taskList = new DoublyTaskList();
        int choice;

        do {
            System.out.println("\n=== TASK MANAGER MENU ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks (Forward)");
            System.out.println("3. View Tasks (Backward)");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Task Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Priority: ");
                    int priority = sc.nextInt();
                    taskList.addTask(name, priority);
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    System.out.println("\nTasks (Forward):");
                    taskList.showTasks();
                    break;

                case 3:
                    System.out.println("\nTasks (Backward):");
                    taskList.showTasksBackward();
                    break;

                case 4:
                    System.out.print("Enter Task Name to Delete: ");
                    String delName = sc.nextLine();
                    taskList.deleteTask(delName);
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
