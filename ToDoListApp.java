import java.util.ArrayList;
import java.util.Scanner;

class Task {
    String description;
    boolean isCompleted;

    // Constructor
    public Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }

    // Display format
    @Override
    public String toString() {
        return (isCompleted ? "[✔] " : "[ ] ") + description;
    }
}

public class ToDoListApp {
    static ArrayList<Task> taskList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addTask();
                case 2 -> deleteTask();
                case 3 -> displayTasks();
                case 4 -> markTaskComplete();
                case 5 -> System.out.println("Exiting application. Goodbye!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);
    }

    // Show menu options
    public static void showMenu() {
        System.out.println("\n--- To-Do List Menu ---");
        System.out.println("1. Add a task");
        System.out.println("2. Delete a task");
        System.out.println("3. Display all tasks");
        System.out.println("4. Mark a task as complete");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    // Add a task
    public static void addTask() {
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();
        taskList.add(new Task(description));
        System.out.println("Task added successfully!");
    }

    // Delete a task
    public static void deleteTask() {
        displayTasks();
        System.out.print("Enter the task number to delete: ");
        int index = scanner.nextInt();
        if (index >= 1 && index <= taskList.size()) {
            taskList.remove(index - 1);
            System.out.println("Task deleted.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Display all tasks
    public static void displayTasks() {
        System.out.println("\n--- Your Tasks ---");
        if (taskList.isEmpty()) {
            System.out.println("No tasks in your list.");
        } else {
            for (int i = 0; i < taskList.size(); i++) {
                System.out.println((i + 1) + ". " + taskList.get(i));
            }
        }
    }

    // Mark task as complete
    public static void markTaskComplete() {
        displayTasks();
        System.out.print("Enter the task number to mark as complete: ");
        int index = scanner.nextInt();
        if (index >= 1 && index <= taskList.size()) {
            taskList.get(index - 1).isCompleted = true;
            System.out.println("Task marked as complete!");
        } else {
            System.out.println("Invalid task number.");
        }
    }
}
