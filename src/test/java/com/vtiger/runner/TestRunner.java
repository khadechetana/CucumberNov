package com.vtiger.runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(


        features="src/test/resources/Features/"
        ,glue="com.vtiger.stepsdefinitions"
        ,dryRun = false
        ,plugin = {"pretty","html:target/cucumber-reports.html"}
        ,tags = "@xyz"
        ,monochrome = false







)
public class TestRunner extends AbstractTestNGCucumberTests {
}


//package com.vtiger.runner;
//
//
//import io.cucumber.testng.AbstractTestNGCucumberTests;
//import io.cucumber.testng.CucumberOptions;
//
//import javax.imageio.plugins.tiff.TIFFTagSet;
//
//@CucumberOptions(
//        features = "src/test/resources/Features"
//        ,glue = "com.vtiger.stepdefinations"
//        ,dryRun = false
//       // ,tags = "@DF and @smoke not @regression"
//        ,plugin = {"pretty","html:target/cucumber-reports.html"}
//        ,tags = "@swati"
//        ,monochrome = false
//
//        )
//
//public class TestRunner extends AbstractTestNGCucumberTests {
//
//    //execute multiple classes
//    //aanotation need to define above class
//}
