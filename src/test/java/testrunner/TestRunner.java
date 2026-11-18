package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/Features",
    glue = {"stepdef"},
    plugin = {"pretty"}
)
public class TestRunner extends AbstractTestNGCucumberTests {
}