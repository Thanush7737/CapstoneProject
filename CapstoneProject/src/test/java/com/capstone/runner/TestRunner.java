package com.capstone.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.capstone.stepdefinitions",
    plugin = {"pretty"}
)

public class TestRunner extends AbstractTestNGCucumberTests {
}