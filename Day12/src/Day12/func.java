package Day12;

import java.util.function.Function;

public class func {

	public static void main(String[] args) {
		Function<Integer ,Float> f = (num) -> num * 0.7f;
		
		Function<Float ,Float> f1 = (num) -> num * 15.7f;
		
		System.out.println(f.apply(5));
		
		System.out.println(f1.apply( 5f));
		
		System.out.println(f.andThen(f1).apply(20));
		
		
		
		Function<String, Integer> f2 = (s)->s.length(); 
		System.out.println(f2.apply("Harshada"));
		
		Function<String, String> toUpper = s -> s.toUpperCase();
		Function<String, String> addExclamation = s -> s + "!";

		System.out.println(toUpper.andThen(addExclamation).apply("Harshada"));
		
		
		Function<String, String> removeSpaces = s -> s.replaceAll(" ", "");
		Function<String, String> toLower = s -> s.toLowerCase();

		Function<String, String> result = toLower.compose(removeSpaces);

		System.out.println(result.apply(" Hello Java progra      mming ")); 
		
		
	}

}
