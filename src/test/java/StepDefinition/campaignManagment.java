package StepDefinition;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//import dev.failsafe.internal.util.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.Assert;

public class campaignManagment {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public campaignManagment() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login for campaign managment")
	public void login_for_content_creation_video() throws InterruptedException {
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("Click on campaign managment")
	public void click_on_smart_sales() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("CampaignManagement")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("fill the form for campaign managment")
	public void fill_the_form_for_lead_managment() throws InterruptedException {
		try {
			// campaign name
			driver.findElement(By.id("Campaign Name0")).sendKeys("Webinar");
			Thread.sleep(2000);

			// campaign start date
			driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// channels
			WebElement channeldropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
			channeldropdown.click();
			Thread.sleep(1000);

			// Select "WhatsApp"
			WebElement whatsappOption = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='WhatsApp']")));
			whatsappOption.click();
			Thread.sleep(1000);

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(10000);

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			// from
			// Step 1: Click the dropdown to activate the input field
			WebElement senderdropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")));
			senderdropdown.click();
			// Step 2: Type "atul" and press ENTER
			WebElement inputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			inputBox.sendKeys("atul");
			inputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// append email checkbox
			WebElement element = driver.findElement(By.id("Append old emails at the bottom of follow-ups"));
			Actions actions = new Actions(driver);
			actions.doubleClick(element).perform();
			Thread.sleep(2000);

			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(20000);
			// Locate the <select> element by its ID
			WebElement dropdown = driver.findElement(By.id("autoSizingSelect"));
			// Create a Select object
			Select select = new Select(dropdown);
			// Select the option with value "Priority"
			select.selectByValue("Industry");
			Thread.sleep(20000);
			driver.findElement(By.id("allselectCheckBoxAutomobile")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("allselectCheckBoxAUtomobile")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Proceed']")).click();
			Thread.sleep(10000);
			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);

			// post topic
			WebElement posttopicDropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")));
			posttopicDropdown.click();

			// Step 2: Type "wishing you a very HAPPY BIRTHDAY!!!!!!" and press ENTER
			WebElement posttopicinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			posttopicinputBox.sendKeys("wishing you a very HAPPY BIRTHDAY!!!!!!");
			posttopicinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// add options
			// Locate the element (e.g., a div with contenteditable or a textarea)
			WebElement element1 = driver.findElement(By.xpath("//div[@class='angular-editor-textarea']"));
			// Move the cursor to the start (first line) using JavaScript
			JavascriptExecutor js1 = (JavascriptExecutor) driver;
			js1.executeScript("var range = document.createRange();" + "var selection = window.getSelection();"
					+ "range.selectNodeContents(arguments[0]);" + "range.collapse(true);" + // Collapse the range to the
																							// start (true means to the
																							// start)
					"selection.removeAllRanges();" + "selection.addRange(range);", element1);

			// Locate the select element by its ID
			WebElement selectElement = driver.findElement(By.id("arraySelect"));

			// Create a Select object for interacting with the dropdown
			Select select1 = new Select(selectElement);

			// Select the option with value="contact name"
			select1.selectByValue("contactName");

			// Move the cursor to the end using JavaScript
//	        JavascriptExecutor js1 = (JavascriptExecutor) driver;
//	        js1.executeScript("arguments[0].setSelectionRange(arguments[0].value.length, arguments[0].value.length);", element1);

			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("successfully completed campaign managment")
	public void successfully_created_lead_managment_task() throws InterruptedException {
		System.out.println("successfully completed step");
		Thread.sleep(10000);
	}

	@Given("login for campaign managment whatsup")
	public void login_for_campaign_managment_whatsup() throws Exception {
		try {
			// Thread.sleep(60000);
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,900)");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Click on my task whatsup")
	public void Click_on_my_task_whatsup() throws InterruptedException {

		try {
			driver.findElement(By.id("MyTasks_id")).click();
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[14]/div[1]/div[2]/p[1]/span"))
//					.click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("click on complete whatsup")
	public void click_on_complete_whatsup() throws InterruptedException {
		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'camp Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Campaign Management')]"));

			// Navigate to the sibling div with the class 'tableScrollOnly'
			WebElement tableScrollOnlyDiv = projectManagementDiv
					.findElement(By.xpath("//div[@id='Campaign Management']//div[@class='tableScrollOnly']"));

			// Locate the table within this div
			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));

			// Locate the tbody, tr, td, div, and then the label
			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));

			// Click the label
			label.click();
			Thread.sleep(20000);

			WebElement dropdown = driver.findElement(By.id("autoSizingSelect"));

			// Create a Select object
			Select select = new Select(dropdown);

			// Select the option with value "Priority"
			select.selectByValue("Industry");
			Thread.sleep(20000);
			driver.findElement(By.id("allselectCheckBoxAutomobile")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("allselectCheckBoxAUtomobile")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Proceed']")).click();
			Thread.sleep(15000);
			
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(20000);
			// Locate the scrollable element
//            WebElement scrollableElement1 = driver.findElement(By.xpath("//div[@class='main-con']"));
//
//            // Scroll the element horizontally to the right using JavaScript
//            JavascriptExecutor js1 = (JavascriptExecutor) driver;
//            js1.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth", scrollableElement1);
//            Thread.sleep(2000);
//            driver.findElement(By.id("allselectCheckBoxAUtomobile")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[normalize-space()='Proceed']")).click();
//			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully completed campaign managment whatup")
	public void successfully_completed_campaign_managment_whatup() {
		System.out.println("successfully completed campaign managment whatup");
	}

	// nagative scenarios
	@Given("login and submit cmp form without adding any content")
	public void login_and_submit_cmp_form_without_adding_any_content() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			WebElement editor = driver.findElement(By.id("C_M_P"));
			editor.click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click proceed button")
	public void click_proceed_button() throws InterruptedException {

		try {
			WebElement submitButton = driver.findElement(By.id("proceedcp_id"));
			submitButton.click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("check err msg")
	public void check_err_msg1() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		try {
			WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@id='toast-container']//div[contains(@class, 'toast-message')]")));
			String errorText = errorMessage.getText();
			System.out.println("Error Message: " + errorText);

			if (errorText.equals("Please fill all mandatory fields, in Correct format")) {
				System.out.println("Test passed: Correct error message displayed.");
			} else {
				System.out.println("Test failed: Incorrect error message.");
				Assert.fail("Incorrect error message displayed: " + errorText);
			}
		} catch (Exception e) {
			System.out.println("No error message appeared or it disappeared before we could find it.");
			Assert.fail("Error message was expected but not found!");
		}
	}

	@Given("login and submit cmp form without adding any content in camp email screen")
	public void login_and_submit_cmp_form_without_adding_any_content_in_camp_email_screen() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			WebElement editor = driver.findElement(By.id("C_M_P"));
			editor.click();
			Thread.sleep(2000);
			// campaign name
			driver.findElement(By.id("Campaign Name0")).sendKeys("Webinar");
			Thread.sleep(2000);

			// campaign start date
			driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// channels
			// Locate the Channels dropdown
			WebElement channelsDropdown = driver.findElement(By.xpath("//button[@title='Email']"));
			channelsDropdown.click(); // Open the dropdown

			// Select "WhatsApp" option
			WebElement whatsappOption = driver.findElement(By.xpath("//span[normalize-space()='WhatsApp']"));
			whatsappOption.click();

			// Click outside to confirm selection (this could be any visible element outside
			// the dropdown)
			WebElement outsideElement = driver.findElement(By.xpath("//button[@title='Email, WhatsApp']"));
			outsideElement.click();

//						driver.findElement(By.id("Selectmultidrp-Channels")).click();
//						Thread.sleep(2000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click complete button in email screen")
	public void click_complete_button_in_email_screen() throws InterruptedException {

		try {
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("check err msg in camp email screen")
	public void check_err_msg_in_camp_email_screen() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		try {
			WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@id='toast-container']//div[contains(@class, 'toast-message')]")));
			String errorText = errorMessage.getText();
			System.out.println("Error Message: " + errorText);

			if (errorText.equals("Please fill all mandatory fields, in Correct format")) {
				System.out.println("Test passed: Correct error message displayed.");
			} else {
				System.out.println("Test failed: Incorrect error message.");
				Assert.fail("Incorrect error message displayed: " + errorText);
			}
		} catch (Exception e) {
			System.out.println("No error message appeared or it disappeared before we could find it.");
			Assert.fail("Error message was expected but not found!");
		}

	}

	@Given("login and submit cmp form without adding any lead in lead screen")
	public void login_and_submit_cmp_form_without_adding_any_lead_in_lead_screen() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			WebElement editor = driver.findElement(By.id("C_M_P"));
			editor.click();
			Thread.sleep(2000);
			// campaign name
			driver.findElement(By.id("Campaign Name0")).sendKeys("Webinar");
			Thread.sleep(2000);

			// campaign start date
			driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// channels
			// Locate the Channels dropdown
			WebElement channelsDropdown = driver.findElement(By.xpath("//button[@title='Email']"));
			channelsDropdown.click(); // Open the dropdown

			// Select "WhatsApp" option
			WebElement whatsappOption = driver.findElement(By.xpath("//span[normalize-space()='WhatsApp']"));
			whatsappOption.click();

			// Click outside to confirm selection (this could be any visible element outside
			// the dropdown)
			WebElement outsideElement = driver.findElement(By.xpath("//button[@title='Email, WhatsApp']"));
			outsideElement.click();

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);
			// dropdown.click();
			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,400)");
			Thread.sleep(5000);
			driver.findElement(By.xpath("//button[@title='Select data']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamic-load-header/div/ui-view/app-timeline-view/div[2]/div/div[1]/manual-bot/div/div/div/div/div/div/div/tabset/div/tab[1]/div[2]/div[2]/app-additional-info/div/form/div[1]/div[1]/div/app-multidropdown-select/div/div/div/div/input"))
					.sendKeys("mangesh");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='mangesh.k@aiqod.com']")).click();
			Thread.sleep(2000);
			// email upend
			// Locate the element using XPath
			WebElement element = driver
					.findElement(By.xpath("//input[@id='Append old emails at the bottom of follow-ups']"));

			// Create an instance of the Actions class
			Actions actions = new Actions(driver);

			// Perform a double-click action on the element
			actions.doubleClick(element).perform();
//			            driver.findElement(By.id("Append old emails at the bottom of follow-ups")).click();
//			            Thread.sleep(2000);
			// email tracking
			// driver.findElement(By.id("Email Tracking")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(20000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click proceed button in lead screen")
	public void click_proceed_button_in_lead_screen() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//button[normalize-space()='Proceed']")).click();
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("check err msg in camp lead screen")
	public void check_err_msg_in_camp_lead_screen() throws TimeoutException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			// Wait for toast container to appear (ensures it was shown)
			WebElement toastContainer = wait
					.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='toast-container']")));

			// Wait for the actual message to be visible
			WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@id='toast-container']//div[contains(@class, 'toast-message')]")));

			// Capture the error message text
			String errorText = errorMessage.getText();
			System.out.println("Captured Error Message: " + errorText);

			// Validate error message contains key words
			if (errorText.contains("No lead has been selected") && errorText.contains("select at least one lead")) {
				System.out.println("Test Passed: Correct error message displayed.");
			} else {
				System.out.println("Test Failed: Incorrect error message.");
				Assert.fail("Unexpected error message: " + errorText);
			}

		} catch (Exception e) {
			System.out.println("Unexpected error: " + e.getMessage());
			// takeScreenshot("unexpected_error.png");
			Assert.fail("Unexpected error occurred.");
		}
	}

	// Screenshot Helper Method
//	public void takeScreenshot(String fileName) {
//	    try {
//	        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//	        FileUtils.copyFile(srcFile, new File(fileName));
//	        System.out.println("Screenshot saved: " + fileName);
//	    } catch (IOException e) {
//	        System.out.println("Failed to take screenshot: " + e.getMessage());
//	    }}

	@Given("login and submit cmp main screen without feeling mandatory fields")
	public void login_and_submit_cmp_main_screen_without_feeling_mandatory_fields() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			WebElement editor = driver.findElement(By.id("C_M_P"));
			editor.click();
			Thread.sleep(2000);
			// campaign name
			driver.findElement(By.id("Campaign Name0")).sendKeys("Webinar");
			Thread.sleep(2000);

			// campaign start date
			driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// channels
			// Locate the Channels dropdown
			WebElement channelsDropdown = driver.findElement(By.xpath("//button[@title='Email']"));
			channelsDropdown.click(); // Open the dropdown

			// Select "WhatsApp" option
			WebElement whatsappOption = driver.findElement(By.xpath("//span[normalize-space()='WhatsApp']"));
			whatsappOption.click();

			// Click outside to confirm selection (this could be any visible element outside
			// the dropdown)
			WebElement outsideElement = driver.findElement(By.xpath("//button[@title='Email, WhatsApp']"));
			outsideElement.click();

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);
			// dropdown.click();
			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,400)");
			Thread.sleep(5000);
			driver.findElement(By.xpath("//button[@title='Select data']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamic-load-header/div/ui-view/app-timeline-view/div[2]/div/div[1]/manual-bot/div/div/div/div/div/div/div/tabset/div/tab[1]/div[2]/div[2]/app-additional-info/div/form/div[1]/div[1]/div/app-multidropdown-select/div/div/div/div/input"))
					.sendKeys("mangesh");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='mangesh.k@aiqod.com']")).click();
			Thread.sleep(2000);
			// email upend
			// Locate the element using XPath
			WebElement element = driver
					.findElement(By.xpath("//input[@id='Append old emails at the bottom of follow-ups']"));

			// Create an instance of the Actions class
			Actions actions = new Actions(driver);

			// Perform a double-click action on the element
			actions.doubleClick(element).perform();

			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(20000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click complete button in cam main screen")
	public void click_complete_button_in_cam_main_screen() throws Exception {
		try {
			// Locate the scrollable element
			WebElement scrollableElement = driver.findElement(By.xpath("//div[@class='main-con']"));

			// Scroll the element horizontally to the right using JavaScript
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth", scrollableElement);
			Thread.sleep(2000);
			// Locate the <select> element by its ID
			WebElement dropdown = driver.findElement(By.id("autoSizingSelect"));

			// Create a Select object
			Select select = new Select(dropdown);

			// Select the option with value "Priority"
			select.selectByValue("Industry");
			Thread.sleep(10000);
			driver.findElement(By.id("allselectCheckBoxAUtomobile")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Proceed']")).click();
			Thread.sleep(10000);
			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("check err msg in camp main screen")
	public void check_err_msg_in_camp_main_screen() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		try {
			WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@id='toast-container']//div[contains(@class, 'toast-message')]")));
			String errorText = errorMessage.getText();
			System.out.println("Error Message: " + errorText);

			if (errorText.equals("Please fill all mandatory fields, in Correct format")) {
				System.out.println("Test passed: Correct error message displayed.");
			} else {
				System.out.println("Test failed: Incorrect error message.");
				Assert.fail("Incorrect error message displayed: " + errorText);
			}
		} catch (Exception e) {
			System.out.println("No error message appeared or it disappeared before we could find it.");
			Assert.fail("Error message was expected but not found!");
		}
	}

}

// @Given("login for manage campaign managment")
//	public void login_for_manage_campaign_managment() throws Exception {
//		try {
//			// Open the URL
//			driver.get("https://product.aiqod.com/");
//
//			// Add an explicit wait for the page to load
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//			// Continue with further steps, e.g., interacting with elements on the page
//			driver.manage().window().maximize();
//
//			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("7760953326");
//
//			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(3000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(2000);
//
//			Thread.sleep(2000);
//			driver.findElement(By.id("CampaignManagement")).click();
//			Thread.sleep(2000);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@When("trigger campaign managment process")
//	public void trigger_campaign_managment_process() throws Exception {
//		try {
//		// campaign name
//		driver.findElement(By.id("Campaign Name0")).sendKeys("Webinar");
//		Thread.sleep(2000);
//
//		// campaign start date
//		driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
//		Thread.sleep(2000);
//
//		// channels
//		// Locate the Channels dropdown
//		WebElement channelsDropdown = driver.findElement(By.xpath("//button[@title='Email']"));
//		channelsDropdown.click(); // Open the dropdown
//
//		// Select "WhatsApp" option
//		WebElement whatsappOption = driver.findElement(By.xpath("//span[normalize-space()='WhatsApp']"));
//		whatsappOption.click();
//
//		// Click outside to confirm selection (this could be any visible element outside
//		// the dropdown)
//		WebElement outsideElement = driver.findElement(By.xpath("//button[@title='Email, WhatsApp']")); 
//		outsideElement.click();
//
//
//		driver.findElement(By.id("proceedcp_id")).click();
//		Thread.sleep(5000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//
//	}
//
//	@And("click on manage campaign")
//	public void click_on_manage_campaign() {
//     driver.findElement(By.xpath("//button[@class='btn back-btn']")).click();
//     driver.findElement(By.id("Home_id")).click();
//     driver.findElement(By.xpath("//span[@title='Manage Campaign']")).click();
//
//	}
//
//	@And("continew campaign process")
//	public void continew_campaign_process() {
//	}
//
