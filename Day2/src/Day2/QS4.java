package Day2;

import java.util.Scanner;

public class QS4 {
	
//	 Check Palindrome Number 
//	 Write a program to check whether a given number is a palindrome. 
//	 Example: 121 → Palindrome, 123 → Not Palindrome  
	
	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

		   int num = sc.nextInt();
		   int orignal= num;
		   
		   int reverse =0;
		    while(num>0) {
		    	  int lastdigit = num%10;
		    	  reverse = reverse*10+lastdigit;
		    	  
		    	  num= num/10;
		    	
		    }
		    
		    if(reverse==orignal) {
		    	
		    	System.out.println("the Number is a palindrome.!!!");		
		    	}else {
		    		System.out.println("the Number is not a palindrome.!!!");	
		    	}
		    
		   

	}

}
