package AnonymousInnerClass_InterfaceLevel;

import org.testng.annotations.Test;

public class Implementaion {
	
	@Test
	private void implement() {
		InterfaceA ia = new InterfaceA() {
			
			@Override
			public void logic_Interface() {
			System.out.println("Anonymous InnerClass Interface A method");
				
			}
		};
		
		ia.logic_Interface();

	}

}
