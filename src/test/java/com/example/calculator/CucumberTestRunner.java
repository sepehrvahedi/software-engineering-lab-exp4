package com.example.calculator;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Cucumber Test Runner
 * Configures and runs BDD tests
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.example.calculator",
        plugin = {
                "pretty",
        },
        monochrome = true
)
public class CucumberTestRunner {
}
