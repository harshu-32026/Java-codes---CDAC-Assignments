
interface Rechargeable {

	 
	      void recharge();
	      
	      default void batteryStatus() {
	    	  System.out.println("Battery is Charging!!");
	      }
}
