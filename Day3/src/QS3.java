
public class QS3 {

	public static void main(String[] args) {
		int arr[][]= new int[5][5];


//		. Print butterfly pattern. 
		
		for(int i=0;i<arr.length;i++) {
			
			   // left stars
			   for(int j = 1; j <= i; j++)
			        System.out.print("*");
			
			   
			   // spaces
			    for(int j = 1; j <= 2*(5-i); j++)
			        System.out.print(" ");
			
		
			    // right stars
			    for(int j = 1; j <= i; j++)
			        System.out.print("*");
		
		
			    System.out.println();
		}
		
		for(int i=arr.length;i>0;i--) {
			
			   // left stars
			   for(int j = 1; j <= i; j++)
			        System.out.print("*");
			
			   
			   // spaces
			    for(int j = 1; j <= 2*(5-i); j++)
			        System.out.print(" ");
			
		
			    // right stars
			    for(int j = 1; j <= i; j++)
			        System.out.print("*");
		
		
			    System.out.println();
		}
		
	
	
	
	

	}

}
