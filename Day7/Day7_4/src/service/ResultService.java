package service;

import exception.InvalidMarksException;
import exception.InvalidStudentException;
import model.Student;

public interface ResultService {

    int calculateTotal(Student s)
            throws InvalidMarksException;

    double calculateAverage(Student s)
            throws InvalidMarksException;

    String calculateGrade(Student s)
            throws InvalidMarksException;

    void displayResult(Student s)
            throws InvalidMarksException,
                   InvalidStudentException;
}