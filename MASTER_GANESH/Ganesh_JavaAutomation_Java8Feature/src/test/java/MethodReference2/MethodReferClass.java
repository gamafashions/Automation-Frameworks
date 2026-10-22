package MethodReference2;

public class MethodReferClass {

	private String name;
	private int age;
	private String location;

	public static boolean staticMethod(MethodReferClass refer) {
		if (refer.getName().equalsIgnoreCase("Ganesh") && refer.getLocation().equalsIgnoreCase("chennai"))

			/*
			 * { return true; }
			 * 
			 * else { return false; }
			 */

			/*
			 * we can write above statement as below also
			 * 
			 */
			return true;
		return false;
		
	
	}
	
	public  boolean nonStaticMethod(MethodReferClass refer) {
		if (refer.getName().equalsIgnoreCase("Ganesh") && refer.getLocation().equalsIgnoreCase("chennai"))

			/*
			 * { return true; }
			 * 
			 * else { return false; }
			 */

			/*
			 * we can write above statement as below also
			 * 
			 */
			return true;
		return false;
		
	
	}
	/*
	 * we can use class name to call this non static method in method reference but folloe below rules
	 * return type should be match with functional interface abstract method 
	 * but should not be having arguments as fuctional interface abstract method
	 * 
	 */
	public  boolean nonStaticMethodUsingClassname() {
		
		return this.getName().equalsIgnoreCase("ganesh")?true:false;
		
	}

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	
}
