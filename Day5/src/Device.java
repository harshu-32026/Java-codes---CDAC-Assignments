
abstract class Device {
    
	 protected int deviceID;
	 protected String deviceName;
	 
	 
	 public Device(int deviceID, String deviceName) {
		
		this.deviceID = deviceID;
		this.deviceName = deviceName;
	 }
	 
	 
	 







	   public void displayDwtails() {
		   System.out.println("Device Id : "+deviceID);
		   System.out.println("Device Name : "+deviceName);
	   }
	
	   abstract void deviceType();
	   
}
