
class SmartPhone extends Device implements connectable, Rechargeable, Upgradable {

       public SmartPhone(int id, String name) {
    	   super(id,name);
       }
	
       
       void deviceType() {
    	   System.out.println("Type : Smart Phone");
       }
        
	public void upgrade() {
		  System.out.println("Upgrading Smartphone Software");
	}

	@Override
	public void recharge() {
		System.out.println("Charging Smartphone");
	}

	@Override
	public void connect() {
		System.out.println("Connected to WiFi");

	}

}
