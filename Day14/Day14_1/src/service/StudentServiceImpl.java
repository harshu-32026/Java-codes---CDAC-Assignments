package service;

import dao.StudentDao;
import dao.StudentDaoImpl;
import model.Student;

public class StudentServiceImpl
        implements StudentService {

    StudentDao dao;

    public StudentServiceImpl() {
        dao = new StudentDaoImpl();
    }

    @Override
    public void addStudent(Student s) {

        boolean added =
                dao.getAllStudents().add(s);

        if (added)
            System.out.println(
                    "Student Added");
        else
            System.out.println(
                    "Duplicate Student Not Allowed");
    }

    @Override
    public void searchStudent(int id) {

        for (Student s :
                dao.getAllStudents()) {

            if (s.getId() == id) {
                System.out.println(s);
                return;
            }
        }

        System.out.println(
                "Student Not Found");
    }

    @Override
    public void updateStudent(int id,
                              String name,
                              String degree) {

        for (Student s :
                dao.getAllStudents()) {

            if (s.getId() == id) {

                s.setName(name);
                s.setDegree(degree);

                System.out.println(
                        "Student Updated");

                return;
            }
        }

        System.out.println(
                "Student Not Found");
    }

    @Override
    public void deleteStudent(int id) {

        Student temp = null;

        for (Student s :
                dao.getAllStudents()) {

            if (s.getId() == id) {
                temp = s;
                break;
            }
        }

        if (temp != null) {

            dao.getAllStudents().remove(temp);

            System.out.println(
                    "Student Deleted");
        } else {

            System.out.println(
                    "Student Not Found");
        }
    }

    @Override
    public void displayAll() {

        for (Student s :
                dao.getAllStudents()) {

            System.out.println(s);
        }
    }

    @Override
    public void existsStudent(int id) {

        boolean found = false;

        for (Student s :
                dao.getAllStudents()) {

            if (s.getId() == id) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println(
                    "Student Exists");
        else
            System.out.println(
                    "Student Does Not Exist");
    }

	
}