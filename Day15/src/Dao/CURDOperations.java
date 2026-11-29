package Dao;

import java.util.List;

import model.Student;

public interface CURDOperations {
         List<Student> getAll();
         List<Student> updateData();
         List<Student> DeleteData();
         List<Student> InsertData();
		
}
