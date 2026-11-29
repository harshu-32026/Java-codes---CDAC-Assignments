//Write a program to generate the Fibonacci series up to N terms. 
public class QS4 {

	public static void main(String[] args) {
		 
		
		int n = 10;
		
		int a=0;
		int b=1;
		int temp = 0 ;
		
		System.out.println("Fibonacci series"); 
		for(int i =0; i< n ; i++) {
			System.out.println(a); 
			temp = a+b;
			a = b;
			b = temp;
			
			          
		}
		
		
	}

}
