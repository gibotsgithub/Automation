package StepDefinition;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
//import io.cucumber.messages.types.Duration;
import java.time.Duration;
public class Googletest {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public Googletest() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}
	//WebDriver driver = new ChromeDriver();

	//JavascriptExecutor jse = (JavascriptExecutor) driver;

	//WebDriver driver;

	//JavascriptExecutor jse;
//
//	public Googletest() {
//		// Set up ChromeOptions for headless browsing
//		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--headless"); // Run in headless mode
//
//		driver = new ChromeDriver(options);
//		jse = (JavascriptExecutor) driver;
//	}

	@Given("fire google page")
	public void fire_google_page() {
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
	}

	@Then("successfully opened google page")
	public void successfully_opened_google_page() {
		System.out.println("successfully opened google page");
		
	}

}

