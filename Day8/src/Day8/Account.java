package Day8;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Account {
	
	int id;
	String name;
	float balance;
	
	Account()
	{	
		 id = 01;
		 name = "Harshada" ;
		 balance =  500000;
		
	}
	
	
	

	public Account(int id, String name, float balane) {
		super();
		this.id = id;
		this.name = name;
		this.balance = balance;
	}

	  public void Dislpay() {
		  System.out.println(toString());
	  }
	
	  public void withdraw() throws Exception {
		
			Scanner sc = new Scanner(System.in);
		  System.out.println("Enter the amount you wanted to withDraw ");
		  float  amt =0;
			
			try {
				amt = sc.nextFloat();
			} catch (InputMismatchException e) {
				
				System.out.println("Input Mismatch Error !!!"+e);
				
			}
		  
		    if(  balance - amt < 1000) {
		    	
		    	System.out.println("Minimum Balance!!!!");
		    	throw new InsufficientBalance("Insufficient Balance issue !!!!!!!!!!!");
		    }else {
		    	balance = balance - amt ;
		    	System.out.println("Balance withdrawal !!!!!");
		    	System.out.println(balance);
		    	
		    }
		  
	  }
	  
	  
	  
	  
       public void checkBalance() {
		  
		       
            	this.balance = balance ;
		    	System.out.println("Balance withdrawal !!!!! Current balance =  "+ balance);
  
	    }
	  
	  
	  
	  @Override
	public String toString() {
		return "Account [id = " + id + ", name = " + name + ", balance = " + balance + "]";
	}




	


	public class locker {
		
		int lockId;
	    float duration;
	    
	    locker(){
	    	lockId =01;
	    	duration = 2;
	    }
	    
	    
		    public locker(int lockId, float duration) {
			super();
			this.lockId = lockId;
			this.duration = duration;
		}
		    
		    
			
	}
}
