package Revision2;

import org.testng.annotations.Test;

import Revision1.Revision1Interface1;

public class Revision2Class1 {
	
	/*
	 * Type 1
	 */
	Revision2Interface1 rev2= (String val1,String val2)->{
		
		String ans =val1+val2;
		return ans;
		
	};
	
	/*
	 * Type 2
	 */
	
	Revision2Interface1 rev3 = (val1,val2)->{
		String ans =val1+val2;
		
		return ans;
	};
	
	/*
	 * Type3
	 * No need to provide {}  and return statement , by default it will assume the functionality
	 * 
	 */
	
	
	@Test
	private void method3() {
		
		Revision2Interface1 rev4 = (val1,val2)->val1.toUpperCase();
		
		String abstractMethod = rev4.abstractMethod("ganesh", "kumar");
		
		System.out.println(abstractMethod);

	}

	@Test
	private void method4() {
		
		String abstractMethod = rev2.abstractMethod("ganesh", "kumar");
		
		System.out.println(abstractMethod);
		
		String abstractMethod2 = rev3.abstractMethod("kumar", "ganesh");
		
		System.out.println(abstractMethod2);

	}
	
	
	
	@Test
	private void Revision2Class1Method1() {
		
		System.out.println("Revision2 Class1 Method1");
		
		Revision1Interface1 rev1 = ()-> {
			
			System.out.println("First usage void abstractMethod");
			
		};
		
		rev1.abstractMethod();
		
		
		Revision1Interface1 rev2 = ()->{
			 
			System.out.println("Second Usage void abstractMethod");
		};
		rev2.abstractMethod();
		
	}
	
	
	
	

}
