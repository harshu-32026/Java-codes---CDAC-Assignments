//Write a program to calculate the total bill amount after applying a discount based 
//on the purchase amount. 

import java.util.Scanner;

public class QS1 {
   
	
	       public void  total_bill() {
	    	       Scanner sc = new Scanner(System.in);
	    	       System.out.println("Enter the purchase amount == ");
	    	       double  purchase_amount = sc.nextDouble();
	    	      
	    	       double total_bill = 0;
	    	       double discount = 0;
	    	       
//	    	       System.out.println("Enter the discount rate in % == ");
//	    	       float discount =sc.nextFloat();
	    	       
	    	        if (purchase_amount >= 50000) {
	    	            discount = purchase_amount * 0.20; // 20%
	    	        } 
	    	        else if (purchase_amount >= 20000) {
	    	            discount = purchase_amount * 0.10; // 10%
	    	        } 
	    	        else {
	    	            System.out.println("No discount applicable.");
	    	        }

	    	       
	    	     
//	    	       total_bill =  purchase_amount -(purchase_amount*(discount/100)) ;
	    	        total_bill = purchase_amount - discount;

	    	       System.out.println("Discount = " + discount);
	    	       System.out.println("The total bill amount after applying a discount == "+ total_bill);
	    	        
	    	       
	    	       
	    	        
	       }
	
	public static void main(String args[]) {
		QS1 obj = new QS1();
		obj.total_bill();
		
	}
}
