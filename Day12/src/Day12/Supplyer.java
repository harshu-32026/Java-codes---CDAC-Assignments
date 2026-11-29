package Day12;

import java.util.function.Supplier;

public class Supplyer {

	public static void main(String[] args) {
		
		Supplier<String> supplier = ()->"shubham";
		System.out.println(supplier.get());
		
		
		Supplier<Integer> sup = ()-> 75;
		System.out.println(sup.get());

	}

}
