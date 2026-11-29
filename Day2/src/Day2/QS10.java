package Day2;

import java.util.Scanner;

public class QS10 {
	
//	Count Frequency of Each Element in an Array 
//	Write a program to accept N integers into an array and find how many 
//	times each element occurs. 
//	Example: 2 3 2 5 3 2 → 2: 3 times, 3: 2 times, 5: 1 time 

	public static void main(String[] args) {
		int arr[]= new int[6];
		
//		Scanner sc = new Scanner(System.in);
//		 System.out.println("Enter the array === ");
//		 for(int i=0; i< arr.length;i++) {
//			 
//			 arr[i]= sc.nextInt();
//		     }
//		 
		
		 // single element count this
//		 int key;
//		 System.out.println("Enter the key == ");
//	      key= sc.nextInt();
//	     
//			 int count =0;
//				
//			 for(int i=0; i< arr.length;i++) {
//				 if(arr[i]==key) {
//					 count++;
//				 }
//				 
//			 }
//			 System.out.println(count);
		 
		 
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the array === ");
		 for(int i=0; i< arr.length;i++) {
			 
			 arr[i]= sc.nextInt();
		     }
		 
		 int n= arr.length;
		 boolean[] visited = new boolean[n];
		 
		 
		 
		 for(int i=0; i<n;i++) {
			 // this is help to remove the duplication
			 if(visited[i]) {
				 continue;
			 }
			 
			 int count=1;
			 
			 for(int j=i+1;j<n;j++) {
				 
				 if(arr[i]==arr[j]) {
					 visited[j]= true;
				     count++;
				 }
				 
			 }
			 
			 System.out.println("Element "+ arr[i]+" occurse "+ count+" times");
		 }
		
	}

}
