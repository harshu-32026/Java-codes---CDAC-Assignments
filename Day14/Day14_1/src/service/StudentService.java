package service;

import model.Student;

public interface StudentService {

	void addStudent(Student s);

    void searchStudent(int id);

    void updateStudent(int id,
                       String name,
                       String degree);

    void deleteStudent(int id);

    void displayAll();

    void existsStudent(int id);

	
}