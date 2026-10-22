package hooks;

import java.time.Duration;

public class Hooks extends Base {
	
	@io.cucumber.java.Before
	public void Launch() {
		m1();
		local.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		local.get().get("https://www.facebook.com/");

	}

}
