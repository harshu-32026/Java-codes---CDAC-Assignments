package Day12;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class QS3 {

	public static void main(String[] args) {
//		3. Implement sorting and searching using Lambda Expressions.
//		5. Create Streams from Collections and Arrays.  
		
		List<Integer> num = Arrays.asList(5,20,40,75,3,2,1);
		
		System.out.println(num);
		System.out.println("==============");
		num.stream().sorted().forEach(System.out::println);
		
		System.out.println("==============");
		num.stream().sorted().filter(n-> n >10).forEach(System.out::println);
		
		System.out.println("=============="); 
		
		
		 int min  = num.stream().min(Integer :: compare).get();
		 System.out.println(min);
		 
//		 What is Integer::compare?
//				 It is a method reference.
//				 It refers to:  	 Integer.compare(a, b)
//
//		 Compare the integers and find the smallest one.
//		 You could also write:
//		       .min((a, b) -> Integer.compare(a, b))
		 
		 int max  = num.stream().max(Integer :: compare).get();  ///    stream.max(comparator)      
		 System.out.println(max);
		 
		 long count  = num.stream().count();     //Why long?      Because count() returns a:          long
		 System.out.println(count);
		 
		int sum  = num.stream().reduce(0,(a,b)->a+b);         // stream.reduce(initialValue, operation)
		 System.out.println(sum);
		 
//		 Initial = 0
//
//				 0 + 10 = 10
//				 10 + 25 = 35
//				 35 + 5  = 40
//				 40 + 40 = 80
//				 80 + 15 = 95
		 
		 System.out.println("Create Streams from Collections and Arrays.");
		   List<String> names = Arrays.asList("Harshada", "Riya", "Teja");  //cection to stream

	        Stream<String> stream = names.stream();

	        stream.forEach(System.out::println);
	        
	        System.out.println("Create Streams from  Arrays. to stream ");
	        String[] names1 = {"Harshada", "Riya", "Teja"};

	        Stream<String> str = Arrays.stream(names1);

	        str.forEach(System.out::println);

		 
	}

}
