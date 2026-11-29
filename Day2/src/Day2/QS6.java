package Day2;

import java.util.Scanner;

public class QS6 {
	
//	 Calculate Sum and Average of Array Elements 
//	 Write a program to accept N numbers into an array and calculate their 
//	 total sum and average.
	
	public static void main(String[] args) {
		
		int arr[] = new int[5];
		
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the array === ");
		 for(int i=0; i< arr.length;i++) {
			 arr[i]= sc.nextInt();
		 }
		 int sum=0;
		 
		 for(int i=0; i< arr.length;i++) {
			 sum += arr[i];
		 }
		 
		 System.out.println("Sum of number  "+sum);
		 
		float avg = sum/arr.length;
		
		System.out.println("Avarage of number  "+avg);
		
	}

}
