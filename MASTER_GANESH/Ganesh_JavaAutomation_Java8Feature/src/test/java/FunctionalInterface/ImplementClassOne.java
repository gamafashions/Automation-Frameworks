package FunctionalInterface;

import org.testng.annotations.Test;

import com.fasterxml.jackson.annotation.JacksonInject.Value;

public class ImplementClassOne {

	@Test
	private void type1() {

		InterFaceOne one = (String value) -> {
			System.out.println("given value " + value);
			return value.toUpperCase();
		};
		String ans = one.logic("ganesh");
		System.out.println("type1 answer " + ans);

	}

	@Test
	private void type2() {
		InterFaceOne two = (value) -> {
			System.out.println("given value " + value);
			return value.toLowerCase();
		};
		String logic = two.logic("KUMAR");
		System.out.println("type2 answer " + logic);

	}

	
	// calling functional interface default method and static methods using lamda expression
	@Test
	private void type3() {
		InterFaceOne three = (value) -> value.toUpperCase();
		String logic = three.logic("ganesh");
		System.out.println("type3 answer " + logic);
		
		/*
		 * calling default methods and static methods using Functional Interface Lamda expression
		 */
		three.defaultMethod();
		InterFaceOne.staticMethod();
	}	
	
	
	
	

}
