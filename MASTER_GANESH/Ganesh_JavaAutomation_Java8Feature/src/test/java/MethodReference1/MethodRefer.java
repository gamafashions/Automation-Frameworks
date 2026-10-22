package MethodReference1;

import org.testng.annotations.Test;

public class MethodRefer {

	@Test
	private void type1() {

		InterFaceMethod one = (value) -> value.toUpperCase();

		String result = one.logic("ganesh");
		System.out.println("type1 answer " + result);

	}

	@Test
	private void type2UsingMethodReference() {
		
		InterFaceMethod two = String::toUpperCase;
		String result =two.logic("ganesh");
		System.out.println("type2UsingMethodReference answer "+result);

	}

}
