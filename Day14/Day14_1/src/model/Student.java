package model;

import java.util.Objects;

public class Student {

    private int id;
    private String name;
    private String degree;

    public Student(int id, String name, String degree) {
        this.id = id;
        this.name = name;
        this.degree = degree;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDegree() {
        return degree;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    @Override
    public String toString() {
        return "ID=" + id +
               ", Name=" + name +
               ", Degree=" + degree;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null ||
            getClass() != obj.getClass())
            return false;

        Student s = (Student) obj;

        return id == s.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}