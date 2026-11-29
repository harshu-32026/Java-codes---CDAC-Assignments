package Day2;

import java.util.Scanner;

public class QS9 {

	public static void main(String[] args) {
//		9. Find Sum of Each Row and Column in a Matrix 
//		Write a program to accept a matrix and calculate the sum of every 
//		individual row and every individual column.  
		
       int arr[][] = new int[3][3];
		
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the array === ");
		 for(int i=0; i< arr.length;i++) {
			 for(int j=0; j< arr.length;j++) {
			 arr[i][j]= sc.nextInt();
		     }
		  }
		 
		 
		  // row sum
		 int sum=0;
		 for(int i=0; i< arr.length;i++) {
			 for(int j=0; j< arr.length;j++) {
			     sum+= arr[i][j];
		     }
			 System.out.println("sum of row "+sum);
			 sum= 0;
		  }
		 
		// row sum
		 int sumcol=0;
		 for(int i=0; i< arr[0].length;i++) {
			 for(int j=0; j< arr.length;j++) {
				 sumcol+= arr[j][i];
		     }
			 System.out.println("sum of column "+sumcol);
			 sumcol= 0;
		  }
		 
		
		 

	}

}
