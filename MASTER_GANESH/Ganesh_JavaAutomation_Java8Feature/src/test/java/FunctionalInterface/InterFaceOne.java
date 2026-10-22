package FunctionalInterface;

@FunctionalInterface
public interface InterFaceOne {
	
	String logic(String name);
	
	default void  defaultMethod() {
		System.out.println("Functional Interface default method");
		
	}
	
	static void staticMethod() {
		System.out.println("Functional Interface static method");
		
	}
	
	

}
