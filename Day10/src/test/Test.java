package test;

import java.util.Scanner;

import model.Student;
import service.ServiceStudent;

public class Test {

	public static void main(String[] args) {
		ServiceStudent ss = new ServiceStudent();
		
		 Scanner sc = new Scanner (System.in);
		Student student = null;
		ss.addStud(student);


	
		System.out.println("All student detials");
         ss.displayAllStud();
         
         
         
        
 	    	System.out.println("Enter the Id for search = ");
 		     int id = sc.nextInt();
              ss.getStudentbyId(id);
              
              System.out.println("Enter the name for search = ");
  		      String name = sc.nextLine();
              ss.getStudentbyName(name);
              
              
              System.out.println("Enter the name for search = ");
  		      String degree = sc.nextLine();
              ss.displayStudByDeg(degree);
              
              System.out.println("Enter the id for Delete = ");
  		      int id2= sc.nextInt();
              ss.deleteStud(id2);
              ss.displayAllStud();
              
        
         System.out.println("Enter Id:");
         int id1 = sc.nextInt();
         sc.nextLine();

         System.out.println("Enter Name:");
         String name1 = sc.nextLine();

         System.out.println("Enter Degree:");
         String degree1 = sc.nextLine();

         System.out.println("Enter Email:");
         String email1 = sc.nextLine();

         System.out.println("Enter Marks:");
         double marks1 = sc.nextDouble();
       
  		      
              ss.updateStud(id1,name1,degree1,email1,marks1);
              
              ss.displayAllStud();
              
              ss.saveFile();
              
              ss.readFile();
              ss.displayAllStud();
              
         
	}

}
