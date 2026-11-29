
//1. Design a Smart Device Management System where:  
//i. Device is an abstract class  
//ii. Interfaces such as Connectable, Rechargeable, and Upgradeable 
//define device capabilities  
//iii. Different devices implement one or more interfaces  
//iv. Use default methods for common functionality  
//v. Study when to prefer an abstract class over an interface

public class QS1 {
     public static void main(String [] arr) {
    	   SmartPhone ph = new  SmartPhone(101, "Samsung Galaxy");
    	   
    	   ph.displayDwtails();
    	   ph.deviceType();
    	   
    	   ph.connect();
           ph.connectionStatus();
           ph.recharge();
           ph.batteryStatus();
           ph.upgrade();
           ph.updateStatus();
           
           
           System.out.println("======================================");
           SmartTV  st = new SmartTV(102 ,"Sony Bravia");
          
           st.displayDwtails();
    	   st.deviceType();
    	   
    	   st.connect();
           st.connectionStatus();
         
           st.upgrade();
           st.updateStatus();
           
    	   
     }
}
