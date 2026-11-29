//6. Write a program to find principal diagonal sum of a matrix 
import java.util.*;

public class QS6 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n= sc.nextInt();
		
		int[][] arr = new int[n][n];
		
		
       for(int i=0; i< arr.length;i++) {
    	
    	   for(int j=0; j< arr.length;j++) {
        	
        	   arr[i][j] = sc.nextInt();
            }
        }
       
       
       int sum =0;
       for(int i=0; i< n;i++) {
       	 sum = sum+ arr[i][i];
       }
       
       System.out.println(" sum == "+ sum); 
       
	}

}
