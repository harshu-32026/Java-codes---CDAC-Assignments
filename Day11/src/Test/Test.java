package Test;

import service.StudentService;
import service.StudentServiceImpl;

import java.util.Scanner;

import Dao.StudentDao;
import Dao.StudentDaoImpl;
import model.Student;


	public class Test {
	
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			StudentService service = new StudentServiceImpl();
			int choice = 0;
			do {
				System.out.println("1.Sort by Roll Number ");
				System.out.println("2.  Sort by Name");
				System.out.println("3.  Generate a Merit List by Marks");
				System.out.println("4. Sort by Department (Ascending) and then Name");
				System.out.println(" 5  Sort by Department and then Marks ");
				System.out.println("6 Sort by Marks and then Roll Number");
				System.out.println("7 Sort by Department, Marks, and then Name");
				System.out.println("8. Exit");
				choice = sc.nextInt();
				
				switch(choice) {
				case 1 :
					service.sortByRollNo().forEach(System.out::println);
					break;
					
				case 2 :
					service.sortByName().forEach(System.out::println);
					break;
					
				case 3 :
					service.meritListByMarks().forEach(System.out::println);
					break;
					
				case 4 :
					service.sortByDepartmentThenName().forEach(System.out::println);;
					break;
					
				case 5 :
					service.sortByDepartmentThenMarks().forEach(System.out::println);;
					break;
					
				case 6 :
					service.sortByDepartmentThenMarksThenName().forEach(System.out::println);;
					break;
					
				case 7 :
					service.displayAllStudent().forEach(System.out::println);;
					break;	
					
				case 8 :
					sc.close();
					System.out.println("Thank you for visiting");
					break;
				}
			}while(choice!=8);
			     
			   

		}
//			System.out.println("sort by RollNo");
//			for(Student stu: service.sortByRollNo()) {
//				System.out.println(stu);;
//			}
//			
//			System.out.println("Sort by Name");
//			for(Student stu : service.sortByName()) {
//				System.out.println(stu);
//			}
//			
//			System.out.println("Generate a Merit List by Marks (Descending)");
//			for(Student stu : service.meritListByMarks()) {
//				System.out.println(stu);
//			}
			
//			System.out.println("Sort by Department (Ascending) and then Name (Ascending)");
//			for(Student stud : service.sortByDepartmentThenName()) {
//				System.out.println(stud);
//			}
			
//			System.out.println(" Sort by Department (Ascending) and then Marks (Descending) ");
//			for(Student stud : service.sortByDepartmentThenMarks()) {
//				System.out.println(stud);
//			}
//			
//			System.out.println("Sort by Marks (Descending) and then Roll Number (Ascending)");
//			for(Student stu: service.sortByMarksThenRollNo()) {
//				System.out.println(stu);
//			}
//			
//			System.out.println("Sort by Department (Ascending), Marks (Descending), and then Name ");
//			for (Student stu : service.sortByDepartmentThenMarksThenName())
//				System.out.println(stu);
//			}
}