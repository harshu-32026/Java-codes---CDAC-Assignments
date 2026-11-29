package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Student;

public class CURDImp implements CURDOperations  {

	public CURDImp(){}
	Connection con ;
	
	
	public Connection getCon() {
		Connection temp = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://192.168.10.144:3306/dac28";
			temp = DriverManager.getConnection(url,"dac28","welcome");
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
		
		return temp;

	}
	 
	@Override
	public List<Student> InsertData() {
		
		List<Student> lstud = new ArrayList<>(); 
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter ID = ");
		
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("enter name = ");
		String name = sc.nextLine();
		System.out.println("enter marks = ");
		float marks =sc.nextFloat();
		
		String query = "INSERT INTO Student VALUES(" +id+", '" +name+"'," +marks+");";
		con = getCon();
		try {
			
			Statement st = con.createStatement();
			st.executeUpdate(query); 
			  System.out.println("Student inserted successfully");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return lstud;
	}

	@Override
	public List<Student> getAll() {
		List<Student> lstud = new ArrayList<Student>(); 
		String query = "Select * from Student";
		
		con = getCon();
		
		
		try {
			Statement st =con.createStatement();
			boolean ans = st.execute(query);
			if(ans) {
				ResultSet rs= st.getResultSet();
				while(rs.next()) {
					Student s = new Student(rs.getInt("id"),rs.getString("name"),rs.getFloat(3));
					lstud.add(s);
				}
			}else {
				int count = st.getUpdateCount();
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		return lstud;
	}

	@Override
	public List<Student> updateData() {
		List<Student> lstud = new ArrayList<Student>();
		
//		String query = "UPDATE Student SET name = 'Rahul', marks = 60.00 WHERE id = 1";
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter ID for update name an marks = ");
		
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("enter updated name = ");
		String name = sc.nextLine();
		System.out.println("enter updated marks = ");
		float marks =sc.nextFloat();

		
		String query = "UPDATE Student SET name = '" + name
	             + "', marks = " + marks
	             + " WHERE id = " + id;

		 con = getCon();
		 
		 try {
			Statement st =con.createStatement();
			st.executeUpdate(query); 
			  System.out.println("Student updated successfully");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		
		
		return lstud;
	}

	@Override
	public List<Student> DeleteData() {
		List<Student> lstud = new ArrayList<Student>();
		Scanner sc= new Scanner(System.in);
        System.out.println("enter ID for update name an marks = ");
		
		int id=sc.nextInt();
		sc.nextLine();
		String query = "DELETE FROM Student WHERE id = "+id;
		
	
		con= getCon();
	
		try {
			Statement s= con.createStatement() ;
			s.executeUpdate(query);
			 System.out.println("Student Deleted successfully");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return lstud;
	}


	

	
	
	
	
	
}

	

