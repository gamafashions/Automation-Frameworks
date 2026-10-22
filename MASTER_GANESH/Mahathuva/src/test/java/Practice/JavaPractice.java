package Practice;

public abstract class JavaPractice {
	int i;
	final int a=10;
	static int c;
	
	public void m1() {
		m2();
	int num=2;	
	String s =Integer.toString(num);
	System.out.println("Int to String : "+s);
	
	String name="100";
	Float f=Float.parseFloat(name);
	System.out.println("String to Float : "+f);
	}
	public static void m2() {
		int a=2;
		int b=a+3;
		System.out.println("This is Method 2 :"+b);
	}
	
	public static final void m3() {
		m2();
		System.out.println("This is Method 3 :");
	}
	
	public abstract void m4();
	
	
	public static void main (String [] args) {
//		JavaPractice j = new JavaPractice();
//		j.m1();
//		j.m2();
//		j.m3();
		
	}
	

}
