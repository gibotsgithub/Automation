package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import dev.failsafe.internal.util.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class prasannatravel {
  WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public prasannatravel() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login to prasanna travel")
	public void login_to_prasanna_travel() throws Exception {
//	    WebDriver driver = ScreenshotHook.getDriver();  // fetch from existing hook
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    try {
	    	driver.get("https://www.redbus.pro/");
	    	driver.manage().window().maximize();

	    	WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	    	WebElement userId = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
	    	userId.sendKeys("9748");

	    	driver.findElement(By.id("password")).sendKeys("prasannapurple");
	    	Thread.sleep(2000);
	    	driver.findElement(By.id("loginSubmit")).click();
	    	Thread.sleep(5000); // allow login to complete

	    } catch (Exception e) {
	        e.printStackTrace();
	        throw e;
	    }
	}


	@When("click rnr")
	public void click_rnr() throws InterruptedException {

		try {
			driver.findElement(By.cssSelector(".Header---ham_menu---gOm2d")).click();
			Thread.sleep(2000);
			// Locate the div element you want to scroll
			WebElement scrollableDiv = driver.findElement(By.xpath("//body/div[@id='root']/div/div/div/div[3]"));

			// Scroll the div down using JavaScript
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", scrollableDiv);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='R & R']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@placeholder='Source']")).sendKeys("Pune");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[contains(text(),'Pune')]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@placeholder='Destination']")).sendKeys("Nagpur");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[contains(text(),'Nagpur')]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Filter']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("filter data")
	public void filter_data() throws InterruptedException {
		driver.findElement(By.xpath("//input[@placeholder='Source']")).sendKeys("Pune");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(text(),'Pune')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Destination']")).sendKeys("Nagpur");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(text(),'Nagpur')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='Filter']")).click();
		Thread.sleep(2000);
	}
	


     @And("extract rows")
     public void extract_rows() throws InterruptedException {
    	// Fetch all 'View trend' buttons
    	 List<WebElement> viewTrendButtons = driver.findElements(By.xpath("//span[contains(text(),'View trend')]"));

    	 JavascriptExecutor js = (JavascriptExecutor) driver;

    	 // Loop through each 'View trend' button
    	 for (WebElement button : viewTrendButtons) {
    	     // Scroll into view and click
    	     js.executeScript("arguments[0].scrollIntoView(true);", button);
    	     button.click();

    	     // Wait for the popup to appear
    	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	     WebElement rankingBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'srp-ranking')]")));

    	     // Fetch ranking data inside the popup
    	     List<WebElement> ranks = rankingBox.findElements(By.xpath(".//div[contains(@class,'your-ranking-card')]"));

    	     System.out.println("Ranking Data:");
    	     for (WebElement rank : ranks) {
    	         System.out.println(rank.getText());
    	     }

    	     // Close the popup (clicking 'X' button)
    	     WebElement closeButton = driver.findElement(By.xpath("//div[contains(@class,'srp-ranking')]//button[contains(@class,'close-btn')]"));
    	     closeButton.click();

    	     // Optional: wait briefly before next iteration
    	     Thread.sleep(1000);
    	 }

     }
   




}
