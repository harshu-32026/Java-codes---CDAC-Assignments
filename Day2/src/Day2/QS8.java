package Day2;

import java.util.Scanner;

public class QS8 {

	public static void main(String[] args) {
		
//		 Transpose of a Matrix 
//		 Write a program to accept a matrix and print its transpose. 
//		 Example: Rows become columns and columns become rows.
		
//		n m use and take input form user
		  
		 int arr[][] = new int[3][3];
			
			Scanner sc = new Scanner(System.in);
			 System.out.println("Enter the array === ");
			 for(int i=0; i< arr.length;i++) {
				 for(int j=0; j< arr.length;j++) {
				 arr[i][j]= sc.nextInt();
			     }
			  }
			 
			 int transpose[][]= new int[3][3];
			 
			 for(int i=0; i< arr.length;i++) {
				 for(int j=0; j< arr.length;j++) {
					 transpose[i][j] = arr[j][i];
				
				 }
			}
			 
			 for(int i=0; i< arr.length;i++) {
				 for(int j=0; j< arr.length;j++) {
                 	 System.out.print(transpose[i][j] + " ");
					 //					 System.out.print(arr[j][i] + " ");

					 
			     }
				 System.out.println();
			  }
		   
		
	}

}
