package LambdaExpression;

import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Predicate;

import org.testng.annotations.Test;

public class Practice1 {

	@Test
	private void squarFunction() {

		Function<Integer, Integer> function = v -> v * v;
		System.out.println(function.apply(2));

	}

	@Test
	private void splitFunction() {
		Function<String, String[]> function = v -> v.split(" ");
		String[] apply = function.apply("ga ne sh");
		for (String single : apply) {
			System.out.println("single " + single);
		}
	}
	
	@Test
	private void predicateFunction() {
		Predicate<Integer>p =v->v%2==0;
	System.out.println(	p.test(25));

	}
	
	/**
	 * private void m1() {
		System.out.println("m1");
	}
	if no augument parathisis is mandatory
	
	()->System.out.println("m1");
	
	 */
	
	
	/**
	 * private void m1(int a, int b) {
		
	}
	if 2 augument parathisis is mandatory
	
	 * (a,b)->System.out.println("sum of "+a+b);
	 */
	
	
	/**
	 * private void m1(int a) {
		
		System.out.println(a*a);

	}
	 * 
	 * a->a*a;
	 * 
	 */
	
	
	/**
	 * private void m1(int a) {

	}
       if only one argument parathesis is not mandatory
       
	 * a->a*a;

	 */
	
	/**
	 * private int m1(int a, int b) {	
		
		return a+b;

	}

	 * (a,b)->{return a+b};
	 * 
	 * (a,b)->a+b;
	 * 
	 */
	
	
	
}


