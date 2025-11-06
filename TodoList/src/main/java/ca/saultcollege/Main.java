package ca.saultcollege;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ToDoList list = new ToDoList();

        System.out.println("Welcome to my Java ToDo List App");


        while (true) {
            System.out.println("\nYour tasks:");
            int i = 1;
            for (Task task : list.getTasks()) {
                System.out.println(i++ + ". " + task);
            }

            System.out.println("\nWhat would you like to do?");
            System.out.println("a - Add task");
            System.out.println("c - Complete task");
            System.out.println("r - Remove completed tasks");
            System.out.println("q - Quit");
            System.out.print("> ");
            String choice = scanner.nextLine().trim().toLowerCase();

            switch (choice) {
                case "a":
                    System.out.print("Enter task description > ");
                    String desc = scanner.nextLine().trim();
                    if (!desc.isEmpty()) {
                        list.addTask(desc);
                        System.out.println("Task added!");
                    } else {
                        System.out.println("\nDescription cannot be empty.");
                    }
                    break;
                case "c":
                    System.out.print("Enter task number to complete > ");
                    try {
                        int num = Integer.parseInt(scanner.nextLine());
                        list.completeTask(num - 1);
                        System.out.println("Task marked as complete!");
                    } catch (Exception e) {
                        System.out.println("Invalid number.");
                    }
                    break;
                case "r":
                    list.removeCompletedTasks();
                    System.out.println("Completed tasks removed!");
                    break;
                case "q":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}