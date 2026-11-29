	package test;

	import java.util.Scanner;

	import model.Student;
	import service.StudentService;
	import service.StudentServiceImpl;

	public class TestStudent {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        StudentService service =
	                new StudentServiceImpl();

	        int choice;

	        do {

	            System.out.println(
	                    "\n===== STUDENT MANAGEMENT SYSTEM =====");

	            System.out.println(
	                    "1. Add Student");
	            System.out.println(
	                    "2. Search Student");
	            System.out.println(
	                    "3. Update Student");
	            System.out.println(
	                    "4. Delete Student");
	            System.out.println(
	                    "5. Display All Students");
	            System.out.println(
	                    "6. Check Student Exists");
	            System.out.println(
	                    "7. Exit");

	            System.out.print(
	                    "Enter Choice : ");

	            choice = sc.nextInt();

	            switch (choice) {

	            case 1:

	                System.out.print(
	                        "Enter Id : ");
	                int id = sc.nextInt();

	                sc.nextLine();

	                System.out.print(
	                        "Enter Name : ");
	                String name =
	                        sc.nextLine();

	                System.out.print(
	                        "Enter Degree : ");
	                String degree =
	                        sc.nextLine();

	                service.addStudent(
	                        new Student(
	                                id,
	                                name,
	                                degree));

	                break;

	            case 2:

	                System.out.print(
	                        "Enter Id : ");

	                service.searchStudent(
	                        sc.nextInt());

	                break;

	            case 3:

	                System.out.print(
	                        "Enter Id : ");

	                id = sc.nextInt();

	                sc.nextLine();

	                System.out.print(
	                        "Enter New Name : ");

	                name =
	                        sc.nextLine();

	                System.out.print(
	                        "Enter New Degree : ");

	                degree =
	                        sc.nextLine();

	                service.updateStudent(
	                        id,
	                        name,
	                        degree);

	                break;

	            case 4:

	                System.out.print(
	                        "Enter Id : ");

	                service.deleteStudent(
	                        sc.nextInt());

	                break;

	            case 5:

	                service.displayAll();

	                break;

	            case 6:

	                System.out.print(
	                        "Enter Id : ");

	                service.existsStudent(
	                        sc.nextInt());

	                break;

	            case 7:

	                System.out.println(
	                        "Thank You");

	                break;

	            default:

	                System.out.println(
	                        "Invalid Choice");
	            }

	        } while (choice != 7);

	        sc.close();
	    }
	}