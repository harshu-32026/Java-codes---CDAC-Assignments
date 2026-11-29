interface connectable {
      void connect();
      
      default void connectionStatus() {
    	  System.out.println("Device Conneceted Successfully!!");
      }
}
