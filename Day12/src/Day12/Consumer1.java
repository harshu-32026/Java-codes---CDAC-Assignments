package Day12;

import java.util.function.Consumer;

public class Consumer1 {

	public static void main(String[] args) {
	Consumer <Integer> ci = (i)-> System.out.print(i*15);
//	System.out.println(ci.accept(5));   // error
	ci.accept(5);
	System.out.println();
	Consumer<String> consume = (s)->System.out.println(s);
	consume.accept("Shubham"); 
	
	
	Consumer<String> printUpper = s -> System.out.println(s.toUpperCase());
	Consumer<String> printLower = s -> System.out.println(s.toLowerCase());

	Consumer<String> combinedConsumer = printUpper.andThen(printLower);

	combinedConsumer.accept("Shubham");
	
	

	
	}

}
