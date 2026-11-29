package Generic;


import java.util.ArrayList;
import java.util.List;

public class Genclass<T> {

    private int studID;
    private String studName;
    private List<T> marks;

    public Genclass(int studID, String studName) {
        this.studID = studID;
        this.studName = studName;
        this.marks = new ArrayList<>();
    }

    public void addMarks(T mark) {
        marks.add(mark);
    }

    public List<T> getMarks() {
        return marks;
    }

    public void display() {
        System.out.println("Student ID: " + studID);
        System.out.println("Student Name: " + studName);
        System.out.println("Marks: " + marks);
    }
}


