package Day2;
//4. Print Prime Numbers in a Range 
//Write a program to accept two numbers and print all prime numbers 
//between them.  

import java.util.*;

public class QS3 {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
//		  
//		int num = sc.nextInt();
		
		System.out.println("Enter the start number == ");
	
		int start =  sc.nextInt();
		System.out.println("Enter the end number ==");
	    int end = sc.nextInt();
		
		for(int num =start+1 ; num< end;num++) {
		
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
			System.out.println(num+ " ");
			
		}
		}
		
	
	}
			
		}
	





