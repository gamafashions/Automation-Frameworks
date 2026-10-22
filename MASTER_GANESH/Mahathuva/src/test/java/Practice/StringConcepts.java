package Practice;

public class StringConcepts {
	
public void method1() {
String name = "java";
name = "selenium";
System.out.println("Normal replace : "+name);
}

public void method2() {
String name="java";
name = name.replace("java","selenium");
System.out.println("Replace : "+name);
}

public void method3() {
String name = "java";
name = name.concat("selenium");
System.out.println("Concat : "+name);
}

public static void main (String [] args) {
	StringConcepts sc = new StringConcepts();
	sc.method1();
	sc.method2();
	sc.method3();
}

}
