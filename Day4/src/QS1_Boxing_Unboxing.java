
public class QS1_Boxing_Unboxing{

	public static void main(String[] args) {
		int  num =50;
		
//		Integer obj= Integer.valueOf(num);
		
		Integer a= new Integer(num);
		System.out.println("value of integer with new = "+a); //50
		
		Integer a1=num;
		System.out.println("value of a1 = "+a1); // 50
		
	System.out.println("value of num = "+num);
//	System.out.println("value of object - " + obj);  //50
	
	
	String s1= "55";   // 55
	
//	String s1= "Hello"; /// errror
	int b = Integer.parseInt(s1);
	System.out.println(" STRING to INteger= "+ b);
//	parseInt() converts a String into a primitive int.
	
	
//	Integer.parseInt("100");   // String → int
//	Integer.valueOf("100");    // String → Integer
	
	  int d1 = 500;
	  Double d = new Double(d1);
	  System.out.println("  INteger  to Double= "+ d);
	  
	     
	  String str = "250.2208";
	  double sd = Double.parseDouble(str);
	  
	  System.out.println("  STRING  to Double= "+ (sd+5)); // 255.2208
	  
	  
	  Integer nt =  Integer.valueOf("1052");
	  System.out.println(nt);
	  
//	  ============================================
	  
	  Integer ab= 10;
	  Integer bc =110;
	  System.out.println(ab.compareTo(bc));
	  
	  String s2 = "Java";
	  String a3 = new String("Java");
	  
	  System.out.println(s2 == a3);
	  System.out.println(s2.equals(a3));
	  
//	  =======================================================
	  Object obj= d;
	  System.out.println("  Double to object using wrapper class= "+ obj);
	 
	
	  
	  System.out.println(" Automatic boxing and Automatic unboxing === ");
	  Integer n=100;
	  int j=n;
	  
	  System.out.println("  INteger  wrapper class to int = "+ j);
		 
	  
	
	
	}

}
