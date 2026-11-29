package dao;

import java.util.HashSet;

import model.Student;

public class StudentDaoImpl
        implements StudentDao {

    private HashSet<Student> students =
            new HashSet<>();

    public StudentDaoImpl() {

        students.add(
                new Student(1,
                        "Harshada",
                        "BE IT"));

        students.add(
                new Student(2,
                        "Ram",
                        "BE Mech"));

        students.add(
                new Student(3,
                        "Radha",
                        "BE Bio"));

        students.add(
                new Student(4,
                        "Rohit",
                        "BE Com"));
    }

    @Override
    public void addStudent(Student s) {
        students.add(s);
    }

    @Override
    public HashSet<Student> getAllStudents() {
        return students;
    }
}