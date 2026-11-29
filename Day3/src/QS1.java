
public class QS1 {
	public static void main(String[] args) {
	
		Deparment dep = new  Deparment(101,"computer");
        Student[] s = new Student[3];

        for (int i = 0; i < s.length; i++) {
            System.out.println("\nEnter Details of Student " + (i + 1));
            s[i] = new Student();
            s[i].acceptdata();
        }
		

		 System.out.println("\nStudent Details:");
	        for (Student st : s) {
	            System.out.println(st);
	        }
	}
}
