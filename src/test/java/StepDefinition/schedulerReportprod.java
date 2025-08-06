package StepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



import io.cucumber.java.en.And;

public class schedulerReportprod {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public schedulerReportprod() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login to schedule a report")
	public void login_to_schedule_a_report() throws InterruptedException {
		// ASSIGNEE_LOGIN

		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			// Example: WebElement element = driver.findElement(By.id("elementId"));
			// element.click();
			driver.manage().window().maximize();
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		} 
	}

	@When("click collabpro process to schedule its report")
	public void click_collabpro_process_to_schedule_its_report() throws InterruptedException {
		try {
		driver.findElement(By.id("CollabProi")).click();
		Thread.sleep(2000);
	     driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
	     Thread.sleep(2000);
	     driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
	     Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		} 
	}
	
	@And("click on schedular report")
	public void click_on_schedular_report() throws InterruptedException {
	
	 try {
		 driver.findElement(By.id("ref-rep")).click();
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		
		e.printStackTrace();
		throw e;
	}
	}

	@And("fill up the schedular form")
	public void fill_up_the_schedular_form() throws InterruptedException {
	 
		try {
			 //email username
			driver.findElement(By.id("controlinp-reportuser")).sendKeys("techsupport@aiqod.com");
			Thread.sleep(2000);
			
			//email password
			driver.findElement(By.id("reportpass")).sendKeys("AIQoD@2016");
			Thread.sleep(2000);
			
			//email from
			driver.findElement(By.id("controlinp-report-From")).sendKeys("abc@gmail.com");
			Thread.sleep(2000);
			
			//email to
			driver.findElement(By.id("controlinp-report-to")).sendKeys("Surbhi.r@aiqod.com");
			Thread.sleep(2000);
			
			//email cc
			driver.findElement(By.id("controlinp-report-cc")).sendKeys("gjgg@gmail.com");
			Thread.sleep(2000);
			
			//email bcc
			driver.findElement(By.id("controlinp-report-bcc")).sendKeys("jkjkjk@gmail.com");
			Thread.sleep(5000);
			
			scrollDown(5);
			
			
			// Initialize WebDriverWait with a timeout of 10 seconds
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			//email subject
			// Wait for the element to be visible and interactable
						WebElement emailsubjectField = wait.until(ExpectedConditions.elementToBeClickable(By.id(
								"controlinp-report-subject")));

						// Interact with the element
						emailsubjectField.sendKeys("Automation 8 AM scheduled report");
						Thread.sleep(2000);
			//email text 
			driver.findElement(By.id("controlinp-report-text")).sendKeys("email text");	
			Thread.sleep(2000);
			
			//email html
			driver.findElement(By.id("controlinp-report-html")).sendKeys("email html");
			Thread.sleep(2000);
			
			//select email service
			driver.findElement(By.xpath("//button[@title='Email service*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-0")).sendKeys("Gmail");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Gmail']")).click();
			Thread.sleep(2000);
			
			//select reject unautorise
			driver.findElement(By.xpath("//button[@title='Reject UnAuthorise*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-1")).sendKeys("True");
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-1")).sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			
			//select secure connection
			driver.findElement(By.xpath("//button[@title='Secure Connection*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-2")).sendKeys("True");
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-2")).sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			
			WebElement hoursInput = driver.findElement(By.xpath("//input[@placeholder='HH']"));
	        WebElement minutesInput = driver.findElement(By.xpath("//input[@placeholder='MM']"));
	       // WebElement periodSelect = driver.findElement(By.xpath("//button[normalize-space()='PM']").click());

	        hoursInput.clear();
	        hoursInput.sendKeys("05");

	        minutesInput.clear();
	        minutesInput.sendKeys("00");
			//start time
			//driver.findElement(By.xpath("//input[@placeholder='HH']")).sendKeys("07");
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//input[@placeholder='MM']")).sendKeys("01");
			Thread.sleep(2000);
		//	driver.findElement(By.xpath("//button[normalize-space()='PM']")).click();
			Thread.sleep(2000);
			
			//interval type
			//driver.findElement(By.xpath("//button[@title='Select Intervals']")).click();
			Thread.sleep(2000);
		//	driver.findElement(By.id("inputTag-3")).sendKeys("Weekly");
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//span[normalize-space()='Weekly']")).click();
			Thread.sleep(2000);	
			
		//	driver.findElement(By.xpath("//button[@title='Select Week Day']")).click();
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//div[@class='btn-group bootstrap-select show-tick custom-drop-down custom-picker custom-picker-SelectWeek0 -SelectWeek0 show-menu-arrow ng-untouched ng-pristine ng-valid open']//input[@aria-label='Search']")).sendKeys("Sunday");
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//span[normalize-space()='Sunday']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {
		
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on save to schedule a report")
	public void click_on_save_to_schedule_a_report() throws InterruptedException {
	    
		try {
			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
			throw e;
		}	
	}

	@Then("Report sceduled successfully")
	public void report_sceduled_successfully() {
	   
	}

     
	
	//scroll function
	private void scrollDown(int times) throws InterruptedException {
		try {
			Robot robot = new Robot();
			for (int i = 0; i < times; i++) {
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
				Thread.sleep(500); // Adjust the sleep duration as needed
			}
		} catch (AWTException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to scroll down using Robot", e);
		}
	}
	
	
	@Given("login to schedule a weekely report")
	public void login_to_schedule_a_weekely_report() throws InterruptedException {
		// ASSIGNEE_LOGIN

		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			// Example: WebElement element = driver.findElement(By.id("elementId"));
			// element.click();
			driver.manage().window().maximize();
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		} 
	}

	@When("click collabpro process to schedule its weekely report")
	public void click_collabpro_process_to_schedule_its_weekely_report() throws InterruptedException {
		try {
		driver.findElement(By.id("CollabProi")).click();
		Thread.sleep(2000);
	     driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
	     Thread.sleep(2000);
	     driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
	     Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		} 
	}
	
	@And("click on collabpro schedular report")
	public void click_on_collabpro_schedular_report() throws InterruptedException {
	
	 try {
		 driver.findElement(By.id("ref-rep")).click();
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		
		e.printStackTrace();
		throw e;
	}
	}

	@And("fill up the schedular report form")
	public void fill_up_the_schedular_report_form() throws InterruptedException {
	 
		try {
			 //email username
			driver.findElement(By.id("controlinp-reportuser")).sendKeys("techsupport@aiqod.com");
			Thread.sleep(2000);
			
			//email password
			driver.findElement(By.id("reportpass")).sendKeys("AIQoD@2016");
			Thread.sleep(2000);
			
			//email from
			driver.findElement(By.id("controlinp-report-From")).sendKeys("abc@gmail.com");
			Thread.sleep(2000);
			
			//email to
			driver.findElement(By.id("controlinp-report-to")).sendKeys("Surbhi.r@aiqod.com");
			Thread.sleep(2000);
			
			//email cc
			driver.findElement(By.id("controlinp-report-cc")).sendKeys("gjgg@gmail.com");
			Thread.sleep(2000);
			
			//email bcc
			driver.findElement(By.id("controlinp-report-bcc")).sendKeys("jkjkjk@gmail.com");
			Thread.sleep(5000);
			
			scrollDown(5);
			
			
			// Initialize WebDriverWait with a timeout of 10 seconds
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			//email subject
			// Wait for the element to be visible and interactable
						WebElement emailsubjectField = wait.until(ExpectedConditions.elementToBeClickable(By.id(
								"controlinp-report-subject")));

						// Interact with the element
						emailsubjectField.sendKeys("Automation weekely scheduled report");
						Thread.sleep(2000);
			//email text 
			driver.findElement(By.id("controlinp-report-text")).sendKeys("email text");	
			Thread.sleep(2000);
			
			//email html
			driver.findElement(By.id("controlinp-report-html")).sendKeys("email html");
			Thread.sleep(2000);
			
			//select email service
			driver.findElement(By.xpath("//button[@title='Email service*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-0")).sendKeys("Gmail");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Gmail']")).click();
			Thread.sleep(2000);
			
			//select reject unautorise
			driver.findElement(By.xpath("//button[@title='Reject UnAuthorise*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-1")).sendKeys("True");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//li[@id='listItem-8']//span[@class='text'][normalize-space()='True']")).click();
			Thread.sleep(2000);
			
			//select secure connection
			driver.findElement(By.xpath("//button[@title='Secure Connection*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-2")).sendKeys("True");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//li[@id='listItem-10']//span[@class='text'][normalize-space()='True']")).click();
			Thread.sleep(2000);
			
			WebElement hoursInput = driver.findElement(By.xpath("//input[@placeholder='HH']"));
	        WebElement minutesInput = driver.findElement(By.xpath("//input[@placeholder='MM']"));
	       // WebElement periodSelect = driver.findElement(By.xpath("//button[normalize-space()='PM']").click());

	        hoursInput.clear();
	        hoursInput.sendKeys("03");

	        minutesInput.clear();
	        minutesInput.sendKeys("00");
			//start time
			//driver.findElement(By.xpath("//input[@placeholder='HH']")).sendKeys("07");
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//input[@placeholder='MM']")).sendKeys("01");
			Thread.sleep(2000);
		//	driver.findElement(By.xpath("//button[normalize-space()='PM']")).click();
			Thread.sleep(2000);
			
			//interval type
			driver.findElement(By.xpath("//button[@title='Select Intervals']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-3")).sendKeys("Weekly");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[@class='text'][normalize-space()='Weekly']")).click();
			Thread.sleep(2000);	
			
		driver.findElement(By.id("multidrp-SelectWeek0")).click();
			Thread.sleep(2000);
			 // Locate the scrollable div
            WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='scrollable-content']"));

            // Scroll down by 500 pixels inside the div
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 500;", scrollableDiv);

            // Or scroll to the bottom of the div
            js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", scrollableDiv);

            // Wait to observe the result
            Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"multidrp-SelectWeek0\"]/div/div/div/input")).sendKeys("Sunday");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//span[@class='text'][normalize-space()='Sunday']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("(//div[@class='scrollable-content'])[1]")).click();
		} catch (InterruptedException e) {
		
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on save button to schedule a report")
	public void click_on_save_button_to_schedule_a_report() throws InterruptedException {
	    
		try {
			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
			throw e;
		}	
	}

	@Then("Report sceduled successfully message should display")
	public void report_sceduled_successfully_message_should_display() {
	   
	}
	
	
	
	
	
	
	
	
	
	

	
}

