package Day8;
import java.util.*;
public class QS1 {

//	1. Develop a simple banking application that:  
//	
//		Validates account operations  	
//		Uses custom checked exceptions for insufficient balance  
//		Uses custom unchecked exceptions for invalid input  
//		Demonstrates exception propagation  
//		Uses throw, throws, try-catch-finally, and multi-catch blocks
	
	public static void main(String[] args) {
		
		
		Account ac = new Account();
		
		ac.Dislpay();
		
		
		
		try {
			try {
				ac.withdraw();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (ArithmeticException e) {
			
			e.printStackTrace();
		}catch(NumberFormatException e) {
			System.out.println(e);
		}finally{
			System.out.println("This is finally of try catch");
		}
		
		ac.checkBalance();
		
	}

}
