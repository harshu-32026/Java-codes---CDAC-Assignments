
public class BankAccount {

	private int accountNumber;
	 private String accountholdername; 
	 private double balance;
	
	 
	 public BankAccount() {}
	 
	 
	public BankAccount(int accountNumber, String accountholdername, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountholdername = accountholdername;
		this.balance = balance;
	}

	 public int getAccountNumber() {
	        return accountNumber;
	    }
  

	public class AccountDetails{
		  public void display() {
			  System.out.println("Account Number : "+accountNumber);
			  System.out.println("Account holder Name : "+accountholdername);
			  System.out.println("Balance : "+balance);
		  }
		
	}

	
	
	
}
