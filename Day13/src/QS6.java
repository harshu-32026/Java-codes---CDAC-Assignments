package Day1;


import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import java.lang.reflect.Field;

public class QS6 {

	public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException {
//		. Invoke private methods of some other class using reflection
		 Test obj = new Test();
		 Class c = obj.getClass();

		 
		 Field f;
		try {
			f = Test.class.getDeclaredField("marks");
			f.setAccessible(true);

			System.out.println(f.get(obj));
			
		} catch (NoSuchFieldException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

				
		
		  Method m;
		try {
			m = c.getDeclaredMethod("display");
			
			
			  m.setAccessible(true);
			  

			  try {
				m.invoke(obj);
			} catch (IllegalAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			  
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
		

        Method m1;
		try {
			m1 = Test.class.getDeclaredMethod(
                "show",
                String.class
            );
			
			
			  m1.setAccessible(true);
			  
			  
			  try {
				m1.invoke(obj, "Harshada");
			} catch (IllegalAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			  
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

      

        
		 
		  
		  
		


	}

}
