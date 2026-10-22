package AnonymousInnerClass_ClassLevel;

import org.testng.annotations.Test;

public class Implementation {
	
	@Test
	  private void implement() {
		
		/**
		 * Not satisfying with ClassA logic1 method implementaion
		 * For new logic, No need to inherit with another class
		 * Using Anonymous inner class we can change implementation where its need
		 */
		
		  ClassA a = new ClassA() {
			  
			  @Override
			public void logic1() {
				System.out.println("Anonymous implementaion_ClassA_logic1");
			}
		  }; 
		  
		  a.logic1();
		  
		  ClassA b = new ClassA() {
			 
			 @Override
			public void logic1() {
				 int a =10;
				  int b=5;
				  int c = a+b;
				  System.out.println("ClassA_logic1  ->  "+c);
			}
		  };
		  
		  b.logic1();
		  
		  
		  ClassA a1 = new ClassA();
		  a1.logic1();
		  
	}
		

}
