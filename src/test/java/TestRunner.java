import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"D:\\Soundar\\JAVA\\MobileAutomation\\src\\test\\java\\Features\\booking.feature"},
    glue = {"stepDefinition"},
    dryRun = false,
    plugin = {
        "pretty",
        "html:target/cucumber-reports/report.html",
        "json:target/cucumber-reports/json-report.json"
    },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // No additional code required — TestNG will handle execution
}