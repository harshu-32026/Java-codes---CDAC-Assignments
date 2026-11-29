package test;

import java.util.Scanner;

import model.Task;
import service.TaskService;
import service.TaskServiceImpl;

public class TaskManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskService service =
                new TaskServiceImpl();

        int choice;

        do {

            System.out.println("\n===== TASK MANAGEMENT =====");

            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. Display Pending Tasks");
            System.out.println("5. Display All Tasks");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Task Id : ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Task Name : ");
                String name = sc.nextLine();

                service.addTask(
                        new Task(id, name));

                System.out.println(
                        "Task Added Successfully");
                break;

            case 2:

                System.out.print("Enter Task Id : ");
                id = sc.nextInt();

                service.removeTask(id);

                System.out.println(
                        "Task Removed Successfully");
                break;

            case 3:

                System.out.print("Enter Task Id : ");
                id = sc.nextInt();

                service.markCompleted(id);

                System.out.println(
                        "Task Marked Completed");
                break;

            case 4:

                System.out.println(
                        "\nPending Tasks");

                for (Task t :
                        service.displayPendingTasks()) {

                    System.out.println(t);
                }
                break;

            case 5:

                System.out.println(
                        "\nAll Tasks");

                for (Task t :
                        service.getAllTasks()) {

                    System.out.println(t);
                }
                break;

            case 6:

                System.out.println(
                        "Thank You");
                break;

            default:

                System.out.println(
                        "Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}