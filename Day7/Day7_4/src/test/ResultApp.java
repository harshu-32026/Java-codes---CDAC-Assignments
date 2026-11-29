package test;

import java.util.Scanner;

import exception.InvalidMarksException;
import exception.InvalidStudentException;
import model.Student;
import service.ResultService;
import service.ResultServiceImpl;

public class ResultApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ResultService service =
                new ResultServiceImpl();

        // Default Student Data
        Student s1 = new Student(
                101,
                "Harshada",
                new int[]{85, 78, 92, 88, 80}
        );

        Student s2 = new Student(
                102,
                "Rahul",
                new int[]{70, 75, 68, 72, 80}
        );

        Student s3 = new Student(
                103,
                "Priya",
                new int[]{95, 91, 89, 94, 90}
        );

        int choice = 0;

        do {

            System.out.println("\n===== STUDENT EXAMINATION SYSTEM =====");

            System.out.println("1. Display Default Student Results");
            System.out.println("2. Enter New Student Result");
            System.out.println("3. Exit");

            System.out.print("Enter Choice : ");

            try {

                choice = sc.nextInt();

                switch (choice) {

                case 1:

                    System.out.println("\n--- Student 1 ---");
                    service.displayResult(s1);

                    System.out.println("\n--- Student 2 ---");
                    service.displayResult(s2);

                    System.out.println("\n--- Student 3 ---");
                    service.displayResult(s3);

                    break;

                case 2:

                    System.out.print("Enter Roll No : ");
                    int rollNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Number of Subjects : ");
                    int n = sc.nextInt();

                    if (n <= 0) {
                        throw new ArithmeticException(
                                "Number of subjects must be greater than 0");
                    }

                    int[] marks = new int[n];

                    for (int i = 0; i < n; i++) {

                        System.out.print(
                                "Enter Marks for Subject "
                                + (i + 1) + " : ");

                        marks[i] = sc.nextInt();
                    }

                    Student student =
                            new Student(
                                    rollNo,
                                    name,
                                    marks);

                    service.displayResult(student);

                    break;

                case 3:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice");
                }

            }
            catch (InvalidMarksException e) {

                System.out.println(
                        "Invalid Marks : "
                        + e.getMessage());
            }
            catch (InvalidStudentException e) {

                System.out.println(
                        "Invalid Student : "
                        + e.getMessage());
            }
            catch (ArithmeticException e) {

                System.out.println(
                        "Arithmetic Error : "
                        + e.getMessage());
            }
            catch (java.util.InputMismatchException e) {

                System.out.println(
                        "Invalid Input! Please enter numbers only.");

                sc.nextLine();

                choice = 0;
            }

        } while (choice != 3);

        
    }
}