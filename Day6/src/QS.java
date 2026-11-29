

public class QS {

//	2.  Regular Inner Class – Bank Account 
//	Create a class BankAccount containing account number, account holder name, 
//	and balance. 
//	Create a regular inner class named AccountDetails that displays the account 
//	information by accessing the private members of BankAccount. 
//	Write a program to demonstrate: 
	
//	 Creation of the outer class object. 
//	 Creation of the inner class object. 
//	 Accessing outer-class private data through the inner class.
	
	public static void main(String[] args) {
		BankAccount ac = new BankAccount();

		BankAccount a = new BankAccount(101,"harshada",5226.2);
		BankAccount.AccountDetails ad = a.new AccountDetails();
		
		BankAccount a1 = new BankAccount(102,"Rohit",5226.2);
		BankAccount.AccountDetails ad1 = a1.new AccountDetails();
		

		ad.display();
		ad1.display(); 
		
		System.out.println(a1.getAccountNumber());

	}
}
