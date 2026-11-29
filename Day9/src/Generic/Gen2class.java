package Generic;

import java.util.List;

public class Gen2class {

    
    public static <T> void displayMarks(List<T> marks) {

        for (T mark : marks) {
            System.out.print(mark + " ");
        }

        System.out.println();
    }

  
    public static <T extends Comparable<T>> T findmaxMarks(List<T> marks) {

        T max = marks.get(0);

        for (T mark : marks) {

            if (mark.compareTo(max) > 0) {
                max = mark;
            }
        }

        return max;
    }


    public static double calculateTotal(List<? extends Number> marks) {

        double total = 0;

        for (Number mark : marks) {
            total = total + mark.doubleValue();
        }

        return total;
    }

    // Add default Integer marks
    public static void addDefault(List<? super Integer> marks) {

        marks.add(70);
        marks.add(60);
        marks.add(50);

        System.out.println("Default marks added Successfully");
    }
}