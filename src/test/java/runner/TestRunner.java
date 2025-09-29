package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        //features = "src/test/Features",
//        features = "src/test/Features/Tagging.feature",
        features = "src/test/Features/Hooks.feature",
        glue = "stepDefinitions",
        plugin = {
                "pretty",
                "html:target/html_output/cucumber.html",
                "json:target/json_output/cucumber.json",
                "junit:target/junit_output/cucumber.xml"
        },
        dryRun = false,
        monochrome = true
        //tags = "@SanityTest
        //tags = "@SanityTest or @RegressionTest
        //tags = "~@End2End"   //~ sign ignore the scenario
        //tags = "@SanityTest or @End2End"

)
public class TestRunner {

}
