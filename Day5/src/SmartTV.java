
class SmartTV extends Device implements connectable, Upgradable {

	
	
	public SmartTV(int deviceID, String deviceName) {
		super(deviceID, deviceName);
	}

	void deviceType() {
        System.out.println("Type : Smart TV");
    }
	
	public void upgrade() {
		 System.out.println("Updating TV Firmware");

	}

	

	@Override
	public void connect() {
		System.out.println("Connected to Internet");

	}

}
