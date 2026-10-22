package Revision2;

@FunctionalInterface
public interface Revision2Interface1 {
	
	
	
	String abstractMethod(String name,String name1);
	
	default void defaultMethod1() {
		System.out.println(" default void method1 ");
	}
	
	default String defaultStringMethod2() {
		String ans = "default String method2";
		System.out.println(" default String method2 ");
		return ans;
	}
	
	static void staticVoidmethod3() {
		System.out.println(" static Void method3 ");
		
	}
	static String staticStringMthod4() {
		String ans = "static String Mthod4";
		System.out.println(" static String Mthod4 ");
		return ans;
		
	}
	

}
