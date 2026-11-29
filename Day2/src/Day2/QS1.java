package Day2;


//Reverse a Number 
//Write a program to reverse the digits of a given number using a loop. 
//Example: 12345 → 54321  

public class QS1 {
	
	public static void main(String args[]) {
		
		int num = 151512155;
	
		 int reverse = 0;
		 
		while(num > 0) {
		      int lastdigit = num % 10;
		       reverse = reverse * 10 + lastdigit;
		      
		      num = num/10;
		}
		
		System.out.println(reverse);
		
	}

}
