package service;

import exception.InvalidMarksException;
import exception.InvalidStudentException;
import model.Student;

public class ResultServiceImpl
        implements ResultService {

    @Override
    public int calculateTotal(Student s)
            throws InvalidMarksException {

        int total = 0;

        for (int mark : s.getMarks()) {

            if (mark < 0 || mark > 100) {
                throw new InvalidMarksException(
                        "Marks must be between 0 and 100");
            }

            total = total + mark;
        }

        return total;
    }

    @Override
    public double calculateAverage(Student s)
            throws InvalidMarksException {

        int total = calculateTotal(s);

        if (s.getMarks().length == 0) {
            throw new ArithmeticException(
                    "Cannot calculate average. No subjects found.");
        }

        return (double) total /
                s.getMarks().length;
    }

    @Override
    public String calculateGrade(Student s)
            throws InvalidMarksException {

        double average = calculateAverage(s);

        if (average >= 90)
            return "A+";

        else if (average >= 80)
            return "A";

        else if (average >= 70)
            return "B";

        else if (average >= 60)
            return "C";

        else if (average >= 50)
            return "D";

        else
            return "F";
    }

    @Override
    public void displayResult(Student s)
            throws InvalidMarksException,
                   InvalidStudentException {

        if (s == null) {
            throw new InvalidStudentException(
                    "Student information is missing");
        }

        if (s.getName() == null ||
            s.getName().trim().isEmpty()) {

            throw new InvalidStudentException(
                    "Student name cannot be empty");
        }

        if (s.getMarks() == null) {
            throw new InvalidStudentException(
                    "Marks information is missing");
        }

        int total = calculateTotal(s);

        double average = calculateAverage(s);

        String grade = calculateGrade(s);

        System.out.println("\n===== RESULT =====");

        System.out.println(
                "Roll No : " + s.getRollNo());

        System.out.println(
                "Name    : " + s.getName());

        System.out.println(
                "Total   : " + total);

        System.out.println(
                "Average : " + average);

        System.out.println(
                "Grade   : " + grade);
    }
}