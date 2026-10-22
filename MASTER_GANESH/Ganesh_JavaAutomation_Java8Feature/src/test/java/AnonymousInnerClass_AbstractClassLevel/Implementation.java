package AnonymousInnerClass_AbstractClassLevel;

import org.testng.annotations.Test;

public class Implementation {
	
	@Test
	private void implement() {
		
		ClassA_Abstract ca = new ClassA_Abstract() {

			@Override
			public void absLogic() {
			System.out.println("New Anonymous Inner class abslogic");
				
			}
			
		};
		
		ca.absLogic();

	}

}
