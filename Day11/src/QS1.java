//
//1. In Student Merit List System, Generate the following reports: 
//i. Sort by Roll Number (Ascending)  
//ii. Sort by Name (Ascending)  
//iii. Generate a Merit List by Marks (Descending).  
//iv. Sort by Department (Ascending) and then Name (Ascending)  
//v. Sort by Department (Ascending) and then Marks (Descending)  
//vi. Sort by Marks (Descending) and then Roll Number (Ascending)  
//vii. Sort by Department (Ascending), Marks (Descending), and then Name 
// (Ascending)

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class QS1 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
//        (int id, String name, int m1, int m2, int m3, String deptName
        List<Student> students = new ArrayList<>();
  
        int n = 3;
        for (int i = 0; i < n ; i++) {
            System.out.println("\nEnter Details of Student " + (i + 1)); 
            Student s = new Student();
            s.acceptdata();   
            students.add(s);
            
            
        }
		

		 System.out.println("\nStudent Details:");
	
	        for (Student st : students) {
	            System.out.println(st);
	        }
	        
	        
//	        Operations op = new Operations();
	        
	        System.out.println("Enter the choice ==   "
	        		+ "\n 1 Sort by Roll Number (Ascending) \n "
	        		+ "\n 2 Sort by Name (Ascending) "
	        		+ "\n 3 Generate a Merit List by Marks (Descending)."
	        		+ "\n 4 Sort by Department (Ascending) and then Name (Ascending) "
	        		+ "\n 5 Sort by Department (Ascending) and then Marks (Descending) "
	        		+ "\n 6 Sort by Marks (Descending) and then Roll Number (Ascending) "
	        		+ "\n 7 Sort by Department (Ascending), Marks (Descending), and then Name (Ascending)   \n 8 exit ");
	        
	        int choice ;
	        
	          do { 
	        	  System.out.println("Enter the choice = ");
	        	  choice = sc.nextInt();
	        	  
	        	  switch(choice) {
	        	  case 1 : 
	        		  System.out.println("Sort by Roll Number == ");
	        		  Collections.sort(students); 
	        		  for (Student st : students) {
	      	            System.out.println(st);
	      	        }
	        		  break;
	        		  
	        	  case 2 : 
	        		  Collections.sort(students, new Comparator<Student>() {

	        		        @Override
	        		        public int compare(Student s1, Student s2) {
	        		            return s1.compareTo(s2);
	        		        }
	        		    });

	        		    for (Student st : students) {
	        		        System.out.println(st);
	        		    }
	        		  break;
	        		  
	        		  
	        	  case 3 :
	        		  Collections.sort(students, new Comparator<Student>() {

	        			    @Override
	        			    public int compare(Student s1, Student s2) {
	        			        return Double.compare(s2.avg(), s1.avg());
	        			    }
	        			});
	        		  
	        		  for (Student st : students) {
	        		        System.out.println(st);
	        		    }
	        		  
	        		  break;
	        		  
	        		  
	        	  case 4 :
	        		  Collections.sort(students, new Comparator<Student>() {

	        			    @Override
	        			    public int compare(Student s1, Student s2) {
	        			        int result = s1.deptName.compareTo(s2.deptName);	
	        			        
	        			        if(result == 0) {
	        			        	result = s1.name.compareTo(s2.name);
	        			        }
	        			        
	        			       return result;
	        			        
	        			    }
	        			});
	        		  
	        		  for (Student st : students) {
	        		        System.out.println(st);
	        		    }
	        		  
	        		  break;
	        		  
	        	  case 5 :
	        		  Collections.sort(students, new Comparator<Student>() {

	        			    @Override
	        			    public int compare(Student s1, Student s2) {

	        			        int result = s1.deptName.compareTo(s2.deptName);

	        			        if (result == 0) {
	        			            result = Double.compare(s2.avg(), s1.avg());
	        			        }

	        			        return result;
	        			    }
	        			});
	        		  
	        		  for (Student st : students) {
	        		        System.out.println(st);
	        		    }
	        		  
	        		  break ;
	        		  
	        	  case 6 :
	        		  Collections.sort(students, new Comparator<Student>() {

	        			    @Override
	        			    public int compare(Student s1, Student s2) {

	        			        int result = Double.compare(s2.avg(), s1.avg());

	        			        if (result == 0) {
	        			            result = s1.id - s2.id;
	        			        }

	        			        return result;
	        			    }
	        			});
	        		  
	        		  for (Student st : students) {
	        		        System.out.println(st);
	        		    }
	        		  break ;
	        	  
	        	  case 7 :
	        		  Collections.sort(students, new Comparator<Student>() {

	        			    @Override
	        			    public int compare(Student s1, Student s2) {

	        			        int result = s1.deptName.compareTo(s2.deptName);

	        			        if (result == 0) {

	        			            result = Double.compare(s2.avg(), s1.avg());

	        			            if (result == 0) {
	        			                result = s1.name.compareTo(s2.name);
	        			            }
	        			        }

	        			        return result;
	        			    }
	        			});
	        		  
	        		  for (Student st : students) {
	        		        System.out.println(st);
	        		    }
	        		  
	        		  break;
	        		  
	        	  case 8:
	        		    System.out.println("Exit");
	        		    break;
	        		  
	        		  default :
	        			  System.out.println("Invalid choice !!!");
	        	  }
	        	  
	          }while(choice !=8);
	           
	        
	        
	}
	

}
