
interface Upgradable {

		 
	      void upgrade();
	      
	      default void updateStatus() {
	    	  System.out.println("Software Updated Successfully !!");
	      }
}
