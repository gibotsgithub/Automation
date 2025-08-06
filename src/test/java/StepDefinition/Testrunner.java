package StepDefinition;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = {
        
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\aproductionSanityprojectmanagment.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\bproductionSanityhandbook.feature",
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\chandbookFaqflow.feature",
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\dhandbookUploadflow.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\ehelptour.feature",
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\fChatgenie.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\gChatgenieFile.feature",
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\hhandbookAccesscontrol.feature",
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\iexistUserbhashini.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\jschedularReport.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\kCopilot.feature",
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\lcontentGeneration.feature",
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\mcontentcreationVideo.feature",
       "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\ncampaignManagment.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\oidpprocess.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\psmartSaleskanban.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\qmanagmentReport.feature",
        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\rbulkupload.feature",
//        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\sleavemanagmentprod.feature",
//        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\tsmartrecruite.feature",
//        "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Features\\tvsgroundtruthTamil.feature",
    },
    glue = "StepDefinition",  // Package containing step definitions
    plugin = {
        "pretty",
        "html:target/cucumber-reports/Cucumber.html",
        "json:target/cucumber-reports/Cucumber.json",
        "junit:target/cucumber-reports/Cucumber.xml"
    },
//    		tags="@smartsalesbulkupload1234",	
    		
    monochrome = true
    // dryRun = true // Uncomment this to check for undefined steps without executing the tests
)

public class Testrunner {
}
