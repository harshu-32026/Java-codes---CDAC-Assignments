package Day12;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors; 

public class QS9 {

	public static void main(String[] args) {
//		Develop a mini application to process employee/student records using Stream API.

		 List<Student> students = new ArrayList<>();
		 
		 
//		 nt id, String name, int m1, int m2, int m3, String deptName 
		 Student s = new Student(101,"harshada",60,40,50,"IT");
		 Student s1 = new Student(102,"Shashank",50,50,50,"CS");
		 Student s2 = new Student(103,"Riya",52,50,50,"IT");
		 Student s3 = new Student(104,"Teja",35,50,50,"CS");
		 Student s4 = new Student(105,"Rohit",55,50,50,"IT");
		 
		 students.add(s);
		 students.add(s1);
		 students.add(s2);
		 students.add(s3);
		 students.add(s4);
		 
//		 for(Student st : students) {
//			 System.out.println(st);
//		 }
		 
		 students.stream().filter(std -> std.m1 > 50).forEach(System.out::println);
		 
		 System.out.println("=================== ");
		 students.stream().map(std ->std.name.toUpperCase()).forEach(System.out::println);
		 
		 System.out.println("=================== ");
		 students.stream().filter(std -> std.m1 > 50).map(std ->std.name.toUpperCase()).forEach(System.out::println);
		 
		 System.out.println("=================== ");
		 long count =  students.stream().filter(std -> std.m1 > 40).count();
		 System.out.println("Passed Student = "+count);
		 
		 System.out.println("=================== ");
		 Student min =  students.stream().min((stt1,stt2) ->Integer.compare(stt1.m1,stt2.m1)).get();
		 
		 System.out.println("min Student = "+min);
		 
		 System.out.println("=================== ");
		 Student max =  students.stream().max((stt1,stt2) ->Integer.compare(stt1.m1,stt2.m1)).get();
		 
		 System.out.println("Max Student = "+max);
		 System.out.println("=================== ");
		 students.stream().filter(std -> std.m1 > 50).sorted((st1,st2)-> Double.compare(st1.m1 ,st2.m1)).forEach(System.out::println);
		
		 System.out.println("=================== groupingBy ");
		 Map<String ,List<Student> > studmap = students.stream().collect(Collectors.groupingBy(a->a.deptName));
		 System.out.println(studmap);
		 
		 System.out.println("=================== partitioningBy ");
		 Map<Boolean, List<Student>> stdmap = students.stream().collect(Collectors.partitioningBy(a->a.m1 >55 ));
		 
		 System.out.println(stdmap);
	}

}
