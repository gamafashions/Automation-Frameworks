package MethodReference2;

import java.util.Arrays;

import org.testng.annotations.Test;

public class AllImplementingClass {

	@Test
	private void callingStaticMethodUsingClassName() {

		/*
		 * method signature other than method name in static method and functional
		 * inetrface abstract method should be same
		 */

		FunctionalInterFaceReference refer = MethodReferClass::staticMethod;

		MethodReferClass refClass = new MethodReferClass();

//		System.out.println("logicFunction answer "+refer.logicFunction(refClass));

		MethodReferClass refClass1 = new MethodReferClass();

		refClass1.setName("ganesh");
		refClass1.setLocation("chennai");

		System.out.println("logicFunction answer " + refer.logicFunction(refClass1));

	}

	@Test
	private void callingNonStaticMethodUsingObjectReference() {
		/*
		 * we can access nonstatic methods using method reference by creating object
		 * reference instead of using class name we can access
		 */
		MethodReferClass ref = new MethodReferClass();

		FunctionalInterFaceReference refer2 = ref::nonStaticMethod;

		ref.setName("ganesh");
		ref.setLocation("chennai");

		boolean logicFunction = refer2.logicFunction(ref);
		System.out.println("Execution2 answer " + logicFunction);

	}

	@Test
	private void callingNonStaticMethodUsingClassname() {
		
		/*
		 * No Arguments and should have same return type as Functional Interface Abstract Method
		 * return type should be same as Functional Interface abstract method 
		 * but shouldn't pass arguments as functional interface abstract method
		 * 
		 */
		
		FunctionalInterFaceReference refer3 = MethodReferClass::nonStaticMethodUsingClassname;
		MethodReferClass ref = new MethodReferClass();
		ref.setName("ganesh");

		boolean logicFunction = refer3.logicFunction(ref);
		System.out.println("logicFunction answer " + logicFunction);

	}
	
//	@Test
//	private void referenceToInstanceMethodsOfArbitaryObjectOfGivenType() {
//		
//		String [] names = {"ganesh","dhinesh","ramesh","suresh"};
//		
////		Arrays.sort(names, (o1,o2)->o1.compareToIgnoreCase(o2));
//		
//		/*
//		 * instead of using comparator we can use Arbitary Object reference
//		 */
//		Arrays.sort(names, String::compareToIgnoreCase);
//		
//		for (String single : names) {
//			System.out.println(single);
//		}
//
//	}
//	
	

}
