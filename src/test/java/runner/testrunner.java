package runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	features="src\\test\\resources\\features",
	glue="stepdefinitions",
	plugin= {"pretty","html:reports/Cucumber-html-report.html"}
	
	)
public class testrunner extends AbstractTestNGCucumberTests {

}
