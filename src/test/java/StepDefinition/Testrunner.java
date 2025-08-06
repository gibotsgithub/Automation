package StepDefinition;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = {
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\aproductionSanitycollabpro.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\bproductionSanityhandbook.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\chandbookFaqflow.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\dhandbookUploadflow.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\ehelptour.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\fproductionSanityprojectmanagment.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\gChatgenie.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\hChatgeniefile.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\ihandbookAccesscontrol.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\jbhashiniProduction.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\kschedulerReport.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\ldidpprocess.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\mcontentGeneration.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\nleadmanagmentprod.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\ocollabproreport.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\phandbookreport.feature",
		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\qsmartSalesreport.feature",
//        "C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\prasannatravel.feature",
//   		"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Features\\leavemanagmentprod.feature",
}, glue = "StepDefinition", // Package containing step definitions
		plugin = { "pretty", "html:target/cucumber-reports/Cucumber.html", "json:target/cucumber-reports/Cucumber.json",
				"junit:target/cucumber-reports/Cucumber.xml" },
//   		tags="@smartsalescheckupdatedcount",	

		monochrome = true
// dryRun = true // Uncomment this to check for undefined steps without
// executing the tests
)

public class Testrunner {
}
