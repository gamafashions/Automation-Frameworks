package Revision1;

import org.testng.annotations.Test;

public class Revision1Class1 implements Revision1Interface1 {

	@Test
	@Override
	public void abstractMethod() {
		System.out.println("abstractMethod");
	}

	Revision1Interface1 re = () -> {
		System.out.println("abstractMethod using lamda");
	};

	@Test
	private void method1() {

		re.abstractMethod();
	}

}
