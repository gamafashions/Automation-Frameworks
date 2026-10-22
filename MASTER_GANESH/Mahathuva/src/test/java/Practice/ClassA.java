package Practice;

public class ClassA extends ClassB {
	public void m1() {
		System.out.println("This is Class A Property");
	}
	@Override
	public void m3() {
		super.m3();
	System.out.println("This is overriden method from Class B");	
	}
	
	public void mo1(String a, int b) {
		System.out.println("String with Int");
		
	}
	public void mo1(int b, String a) {
		System.out.println("Int with String");
	}
public void mo1(String a, String b) {
	System.out.println("String with String");
	}
public void mo1() {
	System.out.println("No Arguments");
}
	
	public static void main(String [] args) {
	ClassA a = new ClassA();
	a.m1();
	a.m2();
	a.m3();
	a.mo1();
	a.mo1(5, "Apple");
	a.mo1("Mango", 10);
	a.mo1("Apple", "Banana");
	
	
}
}
