//. Write a program to check whether a number is an Armstrong number. 

public class QS3 {
	
	public  boolean Armstrong(int num){
		  int lastdigit = 0;
		  int count =0;
		  int temp= num;
		  int sum =0;
		  int originalnum = num;
		  
		  while(temp>0) {	 
				 count++;
				 temp=temp/10;
			  }
		  
		  temp= num;
		  while(temp>0) {
			 lastdigit =temp%10;
			sum += Math.pow(lastdigit, count);
			  temp=temp/10;
		  }
		  
		  
//		  while (temp > 0) {
//	            int digit = temp % 10;
//	            sum = sum + (digit * digit * digit);
//	            temp = temp / 10;
//	        }
//		  
		  
//		  System.out.println(sum);
		  
		  
		  return sum == originalnum;
	}

	public static void main(String[] args) {
		QS3 obj = new QS3();
		int n =1634;
             if( obj.Armstrong(n)) {
           	  System.out.println(" right");
             }else {
            	 System.out.println(" wrong");
             }
             }
              
	}


