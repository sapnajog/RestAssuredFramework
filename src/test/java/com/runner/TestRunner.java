package com.runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


/*@CucumberOptions(
		features = "src/test/resources/cucumberwithRestAssured",
		glue = {"StepDefinitions"},
		plugin = {"pretty", "html:target/cucumber-reports.html"},
		tags = "@smoke"
		)*/
@CucumberOptions(
	    features = "src/test/resources/cucumberwithRestAssured",
	    glue = "StepDefinitions",
	    monochrome = true,
	    plugin = {
	        "pretty",
	        "html:target/cucumber-reports/cucumber.html",
	        "json:target/cucumber-reports/cucumber.json"
	    },
	    tags = "@smoke"
	)
public class TestRunner extends AbstractTestNGCucumberTests {

}
