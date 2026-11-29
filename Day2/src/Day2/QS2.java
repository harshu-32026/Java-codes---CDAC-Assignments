package Day2;
//. Check Prime Number 
//Write a program to check whether a given number is prime or not. 

import java.util.*;

public class QS2 {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
		  
		int num = sc.nextInt();
	
		int count = 0;
		
//		for(int i = 1; i<=num;i++) {
//			if(num%i==0) {
//				count++;
//			}
//			
//		}
//		
//		
//		if(count ==2) {
//			System.out.println("This is Prime number!!");
//			
//		}else {
//			System.out.println("This is not Prime number!!");
//		}
		
		// method 2 =====
		
		boolean  isprime= true;
 		
		
		if(num<=1) {
			 isprime= false;
			 
		}
		else {
			for(int i =2 ;i<=num/2;i++) {
				
				if(num %i ==0) {
					isprime= false;
					break;
				}
			}
		}
		
		
		
		if( isprime) {
			System.out.println("This is Prime number!!");
			
		}else {
			System.out.println("This is not Prime number!!");
		}
	
	}
			
		}
	




