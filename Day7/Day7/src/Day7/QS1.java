package Day7;




public class QS1 {
//	Advantage: No explicit type casting is required, code 
//	becomes shorter, safer, and more readable.
	 public static void processEmployee(Employee emp) {

	        if (emp instanceof Manager m) {
	            System.out.println("Manager Details:");
	            System.out.println("ID: " + m.id);
	            System.out.println("Name: " + m.name);
	            System.out.println("Bonus: " + m.bonus);
	        }

	        else if (emp instanceof Developer d) {
	            System.out.println("Developer Details:");
	            System.out.println("ID: " + d.id);
	            System.out.println("Name: " + d.name);
	            System.out.println("Language: " + d.programmingLanguage);
	        }

	        else if (emp instanceof Tester t) {
	            System.out.println("Tester Details:");
	            System.out.println("ID: " + t.id);
	            System.out.println("Name: " + t.name);
	            System.out.println("Tool: " + t.testingTool);
	        }
	    }
	
	public static void main(String[] args) {
		

		   

		        Employee e1 = new Manager(101, "Rahul", 25000);
		        Employee e2 = new Developer(102, "Priya", "Java");
		        Employee e3 = new Tester(103, "Amit", "Selenium");

		        processEmployee(e1);
		        System.out.println();

		        processEmployee(e2);
		        System.out.println();

		        processEmployee(e3);
		    }
	}


