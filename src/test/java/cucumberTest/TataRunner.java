package cucumberTest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/cucumberTest",
        glue = "stepdefinition",
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber.html"
        }
)

public class TataRunner extends AbstractTestNGCucumberTests {

}
