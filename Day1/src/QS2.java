//. Write a program to find the factorial of a number using a loop. 
public class QS2 {
	
	
	public long factorial(int  num) {
		 
		   long fact = 1;
				   
//				  while(num>1) {
//					   
//					     fact = fact*num;				  
//					     num--;
//				   }
		   
		    for (int i = 1; i<=num ; i++) {
		    	fact = fact*i;	
		    }
					    	 
		   return fact;
	}

	public static void main(String[] args) {
		  QS2 obj = new QS2();
	     
		  
               System.out.println("factorial = "+ obj.factorial(10));
	}

}
