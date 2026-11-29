package dao;

import java.util.HashSet;
import model.Student;

public interface StudentDao {

    void addStudent(Student s);

    HashSet<Student> getAllStudents();
}