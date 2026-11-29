
//4.  Anonymous Inner Class – Shape 
//Create an interface Shape containing a method calculateArea(). 
//Write a Java program using an anonymous inner class to implement 
//the Shape interface for calculating the area of a rectangle. 
//Accept the length and breadth from the user and display the calculated area. 

import java.util.Scanner;

public class QS4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
                System.out.println("Enter the length = ");
                int l= sc.nextInt();    
               
                System.out.println("Enter the breadth = ");
                int b= sc.nextInt();     
		
//                anonymous inner class
                
                Shape s = new Shape() {
                	public void calculateArea() {
                    	int rec= l*b;
                    	System.out.println("AREA Of Rectranglar= "+rec);

                    }
                };
                
             
                 s.calculateArea();
	}

}
