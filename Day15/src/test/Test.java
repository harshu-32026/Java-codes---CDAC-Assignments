package test;
//. Perform Database CRUD operations using JDBC Classes 
import java.util.List;

import Dao.CURDImp;
import Dao.CURDOperations;
import model.Student;

public class Test {

	public static void main(String[] args) {
		CURDOperations cur = new  CURDImp();
		
		
	
//		     List<Student> s1 = cur.InsertData();
//				s1.forEach(System.out::println);
				
//	       List<Student> s2 = cur.updateData();
//      s2.forEach(System.out::println);
	       
			       
			       
			       
			       List<Student> s3 = cur.DeleteData();
			       s3.forEach(System.out::println);
			       
			       List<Student> s = cur.getAll();
			       s.forEach(System.out::println);
			       
					

	}

}
