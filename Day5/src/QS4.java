
public class QS4 {
//	Write a program to find out duplicate character. 
	
	public static void main(String[] args) {
		 String str ="Heeelloooo";
         
         char c[] = str.toCharArray() ;
        
         for(int i=0;i<c.length;i++) {
        	 int count = 0;
        	boolean isdublicate = false;
        	 for(int j= 0;j< i;j++) {
        		 
        		 if(c[i]==c[j]) {
        			 isdublicate = true;
        			 break;
        		 }
        	 }
        	 
        	   if(isdublicate) {
        		   continue;
        	   }
        	   
        	   for(int a= 0;a< c.length ;a++) {
        		   if(c[i]==c[a]) {
        			   count++;
        		   }
        	   }
        	   
        	 
        	   for(int k=i+1 ;k<c.length;k++) {
          		 
          		 if(c[i]==c[k]) {
          			System.out.println(c[i] + " : "+count);
          			 break;
          		 }
          	 }
        	   
        
        	 
        	 
        	 
        	 
         

	}

	}
}