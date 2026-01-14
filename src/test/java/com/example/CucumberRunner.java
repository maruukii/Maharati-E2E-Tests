package com.example;
import io.cucumber. junit.Cucumber; 
import io.cucumber.junit.CucumberOptions; 
import org.junit.runner.RunWith;
@RunWith(Cucumber.class) 
@CucumberOptions(
features="src/test/resources/features",
glue="com.example.StepDefinitions",
plugin = { "pretty", "html:target/cucumber-reports" }
// ,tags = "@LoginTests or @LogoutTests or @EventCreationTests or @ProfileEditTests"
)
public class CucumberRunner { }