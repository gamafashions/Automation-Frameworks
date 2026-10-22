package AnonymousInnerClass_MethodLevel;

import org.testng.annotations.Test;

public class Implementation {

	@Test
	private void implement() {
		
		ClassInter ci = new ClassInter();
		ci.interClassLogic(new InterfaceM() {
			public void interLogic() {
				System.out.println(" Anonymous method Inner class implementation");
				
			};
		}
		
				);
	}
}
