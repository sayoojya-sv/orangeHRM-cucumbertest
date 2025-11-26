package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
                       
@CucumberOptions(
		
	    features = "src/test/resources/Feature",
	    glue = "stepdefinitions",
	    plugin = {"pretty", "html:target/OrangeHRM.html"},
	    monochrome = true,
	    tags = "@Smoke"
)

public class TestRunner extends AbstractTestNGCucumberTests {

	
}


