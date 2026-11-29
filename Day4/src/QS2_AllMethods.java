
public class QS2_AllMethods {

	public static void main(String[] args) {
		String str =  "Hello";
		
          System.out.println(str.length());
          System.out.println(str.charAt(0));
          System.out.println(str.substring(1,4));
          System.out.println(str.indexOf("e"));
          System.out.println(str.contains("la"));
          System.out.println(str.replace("Hello","harshada"));
          
          System.out.println(str.toUpperCase());
          System.out.println(str.toLowerCase());
          
          String s =  "java,python,c++,c##";
          String arr[]=s.split(",");
          for(String x : arr) {
        	  System.out.println(x);
          }
          
         
          String str1 =  "        Hell  o";
          System.out.println(str1.trim());
          
          
          System.out.println("=======================================================");
          
          StringBuilder sb = new StringBuilder("Hello ");
          System.out.println(sb.append(" world")) ; 
          System.out.println(sb.insert(5," java") ); 
          System.out.println( sb.delete(0,3) ); 
          System.out.println( sb.replace(0,2,"yeeee")) ; 
          System.out.println( sb.reverse());
          
          System.out.println("=======================================================");
          
          StringBuffer sbuff = new StringBuffer("Hello ");
          System.out.println(sbuff.append(" world")) ; 
          System.out.println(sbuff.insert(5," java") ); 
          System.out.println( sbuff.delete(0,3) ); 
          System.out.println( sbuff.replace(0,2,"yeeee")) ; 
          System.out.println( sbuff.reverse());
          
          
	}

}
