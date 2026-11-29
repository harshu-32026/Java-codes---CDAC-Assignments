//Write a program to count special character in a String. 
public class QS5 {

	public static void main(String[] args) {
		String str ="H!!el@#%lo@*";
        
//        char c[] = str.toCharArray() ;
        char sp[] = {'%','#','@','!','^','&','*'};
        int count =0;
        for(int i=0;i<str.length();i++) {
        	for(int j =0; j<sp.length;j++) {
        		if(str.charAt(i)==sp[j]) {
            		
            		System.out.print(str.charAt(i));
            		count++;
            	}
        	}
        	
       	 
        }
        System.out.println("\n"+count);

	}

}
