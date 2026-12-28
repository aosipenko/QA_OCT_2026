package org.prog.session14.cucumber;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "org.prog.session14.cucumber",
        plugin = {"pretty", "html:target/cucumber.html"},
        tags = "@group_2 and not @skip"
)
public class CucumberRunner extends AbstractTestNGCucumberTests {
}
