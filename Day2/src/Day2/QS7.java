package Day2;

import java.util.Scanner;

public class QS7 {

//	7. Count Even and Odd Numbers in an Array 
//	Write a program to accept an array of integers and count how many 
//	elements are even and how many are odd.  
	
	public static void main(String[] args) {
		int arr[] = new int[5];
		
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the 5 array element === ");
		 for(int i=0; i< arr.length;i++) {
			 arr[i]= sc.nextInt();
		 }
		 
		int countEven= 0;
		 for(int i=0; i< arr.length;i++) {
			 if(arr[i]%2 ==0) {
				 countEven++;
			 }
		 }
		 
		 
		 int countOdd= 0;
		 for(int i=0; i< arr.length;i++) {
			 if(arr[i]%2 !=0) {
				 countOdd++;
			 }
		 }
		 
		 
		 System.out.println("Odd number === "+ countOdd);
		 System.out.println("Even number === "+countEven);
		 
		 
	}

}
