package studentDao;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

import exception.ClassNotFounException;
import exception.InvalidInputException;
import model.Student;

public class StudentDaoImpl implements StudentDao  {
	static ArrayList<Student> std= new ArrayList<Student>();
	
	
//	StudentDaoImpl obj = new StudentDaoImpl();
	
//	 public Student(int id, String name, String degree, String email, double marks) 
	
	
	public StudentDaoImpl() {
		Student st = new Student("Harshada","BE IT","harshada@gmail.com",65);
		Student st1 = new Student("Harsha","BE IT","harsh@gmail.com",55);
		Student st2 = new Student("Ram","BE bio","ram@gmail.com",40);
		Student st3 = new Student("Radha","BE Mech","radha@gmail.com",40);
		Student st4 = new Student("Shashank","BE com","shashank@gmail.com",55);
		Student st5 = new Student("Rohit","BE Mech","rohit@gmail.com",55);
		
		std.add(st);
		std.add(st1);
		std.add(st2);
		std.add(st3);
		std.add(st4);
		std.add(st5);
		
		
	}

	@Override
	public ArrayList<Student> addStudent(Student student) throws InvalidInputException {
		
		
		Scanner sc = new Scanner(System.in);
	    System.out.println("Enter name = ");
	    String name = sc.nextLine();
	    
	    System.out.println("Enter degree = ");
	    String degree = sc.nextLine();
	    
	    System.out.println("Enter email = ");
	    String email = sc.nextLine();
	    
	    System.out.println("Enter marks = ");
	    int marks = sc.nextInt();
		
	    if (marks < 0 || marks > 100) {
            throw new InvalidInputException(
                    "Marks must be between 0 and 100.");
        }
	    
	    Student s = new  Student(name,degree,email,marks); 
		
	    std.add(s);
		 
		return std;
		
		
		
	}
	

	@Override
	public ArrayList<Student> displayAllStudent() {
		return std;
	}

	public Student searchStudentbyId(int id) throws ClassNotFounException {
		
        for(Student s : std) {
        	if(s.getId() == id ) {
        		return s;
        	}
        }
        
        throw new ClassNotFounException("Student Not Found!!!");
//        System.out.println();
//		return null;
		
	}

	
	public ArrayList<Student> searchStudentbyName(String name) {
		
		ArrayList<Student> result = new ArrayList<>();
		  for(Student s : std) {
			  if(s.getName().equalsIgnoreCase(name)) {
				  result.add(s);
			  }
		  }
		return result;
	}

	public ArrayList<Student> displayStudentByDegree(String degree) {
		ArrayList<Student> result = new ArrayList<>();
		
		  for(Student s : std) {
			  if(s.getDegree().equalsIgnoreCase(degree)) {
				  result.add(s);
			  }
		  }
		return result;
	}

	public void updateStudent(int id, String name, String degree,
            String email, double marks) {
		
		
		for(Student s : std) {
			if(s.getId() == id) {
				 s.setName(name);
				 s.setDegree(degree);
				 s.setEmail(email);
				 s.setMarks(marks);
				 return ;
			 }
		}
	
	}

	public void deleteStudent(int id) {
		
		 for(int i =0;i<std.size();i++) {
			 if(std.get(i).getId() == id) {
				 std.remove(i);
				 return ;
			 }
		 }
		
		
	}

	@Override
	public void savetoFile() {
		File  f = new File ("Sample.txt");
		
		try {
			FileOutputStream  fos = new FileOutputStream(f);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			 oos.writeObject(std);
			
			    oos.close();
		        fos.close();

		        System.out.println("Students saved successfully.");
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
	}

	@Override
	public void readFromFile() {
      File  f = new File ("Sample.txt");
		
		try {
			FileInputStream  fis = new FileInputStream(f);
			ObjectInputStream ois = new ObjectInputStream(fis);
			std =  (ArrayList<Student>) ois.readObject();
			
			    ois.close();
		        fis.close();

		        System.out.println("Students read successfully.");
		} catch (IOException | ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		
	}
	
	
	
}
