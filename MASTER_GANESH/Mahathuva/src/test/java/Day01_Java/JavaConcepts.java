package Day01_Java;

public abstract class JavaConcepts {
	// Multiple access modifiers are not possible in class level
	// Multiple access specifiers are not possible in class level

//public abstract class inner_Class {
public final static void m1() {
    /*
     * abstract - final  - not possible
     * abstract - static - not possible
     * static   - final  - possible
     */
	
	/*Abstract:
	 * there is no logic for abstract, so there is no body in method & also no return
	 * if we declare a method as abstract, we should mention in the class level as well
	 */
	
	/* Final:
	 * if we declare a class as final, we cannot inherit that class
	 * if we declare a variable as final, we cannot modify in other class, but we can use
	 * if we declare a method as final, we cannot override
	 */
	
	/*Static:
	 * we cannot use static keyword in class level, can use only in method level
	 * for static, we dont need to create an object to call a method
	 * we cannot override static method
	 * 
	 */
	
	
	}
public abstract void m2();
}
