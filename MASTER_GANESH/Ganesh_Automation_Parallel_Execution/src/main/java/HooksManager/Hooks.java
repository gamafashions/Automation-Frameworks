package HooksManager;


import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import Utilities.DriverManager;
import Utilities.TestUtilities;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends TestUtilities{

	@Before
    public void setUp(Scenario scenario) {
        System.setProperty("browser", "chrome"); // Set default browser
        DriverManager.initDriver(System.getProperty("browser"));
        System.out.println("Starting test: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) throws InterruptedException {
        if (scenario.isFailed()) {
            System.out.println("Test failed: " + scenario.getName());
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
            File screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(screenshot, new File("screenshots/" + scenarioName + ".png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        DriverManager.quitDriver(); 
        System.out.println("Test finished: " + scenario.getName());
    }

}
