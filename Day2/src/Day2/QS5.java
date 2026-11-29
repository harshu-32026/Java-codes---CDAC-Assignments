package Day2;

import java.util.Scanner;

public class QS5 {

	public static void main(String[] args) {
//		 Find Largest and Smallest Element in an Array 
//		 Write a program to accept N integers into an array and find the largest 
//		 and smallest elements without using built-in sorting methods.  
		
		int arr[] = new int[5];
		
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the array === ");
		 for(int i=0; i< arr.length;i++) {
			 arr[i]= sc.nextInt();
			 
		 }

		 int min = arr[0];
		 int max = arr[0];
		for(int i=0; i< arr.length;i++) {
			
			if(min > arr[i]) {
				min = arr[i];
			}
			if(max < arr[i]) {
				max = arr[i];
			}	
			
		
		}
		
		System.out.println("This is Smallest number  "+min);
		System.out.println("This is largest number  "+max);
		
	}

}
