package Generic;

import java.util.ArrayList;
import java.util.List;

public class TestGeneric {

    public static void main(String[] args) {

        Genclass<Integer> s1 = new Genclass<>(101, "Rahul");

        s1.addMarks(78);
        s1.addMarks(85);
        s1.addMarks(91);

        Genclass<Double> s2 = new Genclass<>(102, "Priya");

        s2.addMarks(82.5);
        s2.addMarks(88.0);
        s2.addMarks(91.5);

        s1.display();
        s2.display();

        System.out.println("\n--- Display Marks ---");

        Gen2class.displayMarks(s1.getMarks());
        Gen2class.displayMarks(s2.getMarks());

        System.out.println("\n--- Maximum Marks ---");

        System.out.println("Maximum Integer Mark = "
                + Gen2class.findmaxMarks(s1.getMarks()));

        System.out.println("Maximum Double Mark = "
                + Gen2class.findmaxMarks(s2.getMarks()));

        System.out.println("\n--- Total Marks ---");

        System.out.println("Integer Total = "
                + Gen2class.calculateTotal(s1.getMarks()));

        System.out.println("Double Total = "
                + Gen2class.calculateTotal(s2.getMarks()));

        System.out.println("\n--- Add Default Marks ---");

        List<Integer> marks = new ArrayList<>();

        Gen2class.addDefault(marks);

        System.out.println("Marks = " + marks);
    }
}