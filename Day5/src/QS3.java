
public class QS3 {
//	Write a program to reverse given String.
	
	public static void main(String[] args) {
		
             String str ="Hello";
             
             char c[] = str.toCharArray() ;
             
             for(int i=0;i<c.length;i++) {
            	 System.out.println(c[i]);
             }
             
             System.out.println("==============================");
             
             for(int i=c.length-1;i>=0;i--) {
            	 System.out.print(c[i]+"");
             }
	}

}
