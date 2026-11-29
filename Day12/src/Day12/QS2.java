package Day12;

import java.util.Scanner;
import java.util.function.Predicate;

public class QS2 {

	public static void main(String[] args) {
//		Use Predicate, Function, Consumer, and Supplier interfaces in different programs.
		
		System.out.println("Enter the number = ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		
		System.out.print(" the number even or not =  ");
	Predicate<Integer> s = (i) -> i%2 ==0 ;
		
	
	System.out.println(s.test(n));
	
	System.out.println("Enter the name = ");

     	String name = sc.next();
	
	
	System.out.print(" the name start with s =  ");
    Predicate<String> n1 = (i) -> i.startsWith("s") ;
	

        System.out.println(n1.test(name));

	

	}

}
