
package com.run;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src\\test\\resources\\login.feature", // Correct path to the feature file
    glue = "com.BDD", // Path to step definitions
    plugin = {"pretty", "html:target/cucumber-reports"} // Generate HTML report
)
public class testrunner extends AbstractTestNGCucumberTests {
}

/* package com.run;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/login.feature",
    glue = "com.BDD",
    plugin = {"pretty", "html:target/cucumber-reports"}
)
public class testrunner extends AbstractTestNGCucumberTests {
} */