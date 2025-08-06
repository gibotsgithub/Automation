package StepDefinition;

import static org.junit.Assert.fail;
import org.junit.Assert;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class leadmanagmentprod {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public leadmanagmentprod() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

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

	@Given("Subscriber login for lead managment")
	public void subscriber_login_for_lead_managment() throws InterruptedException {
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);

			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on smart sales")
	public void click_on_smart_sales() throws InterruptedException {
		try {
			Thread.sleep(2000); // fav-process-Smart Sales
			driver.findElement(By.id("SmartSales")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("fill the form for lead managment")
	public void fill_the_form_for_lead_managment() throws InterruptedException {
		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Open the dropdown for Company Name
			wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]"))).click();

			// Input "HDFC" into the dropdown search
			WebElement inputBox = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			inputBox.sendKeys("HDFC");

			// Try to locate the existing option
			List<WebElement> options = driver.findElements(By.xpath("//span[normalize-space()='HDFC']"));

			if (!options.isEmpty()) {
				// If "HDFC" is found, click on it
				options.get(0).click();
			} else {
				// If "HDFC" is not found, click the "Add" button and fill details
				WebElement addButton = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addButton.click();
				Thread.sleep(2000);

				// Industry value
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(5000);
				WebElement inputBox1 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox1.sendKeys("Industry2");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox1.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// no of employess
				driver.findElement(By.id("No of Employees2")).sendKeys("10");
				Thread.sleep(2000);

				// revenue
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(2000);
				WebElement inputBox2 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox2.sendKeys("100");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox2.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// company website
				driver.findElement(By.id("Company Website4")).sendKeys("abc.com");
				Thread.sleep(2000);

				// company info
				driver.findElement(By.id("Company Information5")).sendKeys("Company Information5");
				Thread.sleep(2000);

				// cat
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(2000);
				WebElement inputBox3 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox3.sendKeys("cat1");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox3.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// subCat
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[8]")).click();
				Thread.sleep(2000);
				WebElement inputBox4 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox4.sendKeys("subCat");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox4.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
				Thread.sleep(2000);

			}

			// Lead source
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")).click();
			Thread.sleep(2000);
			WebElement inputBoxleadsource = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			inputBoxleadsource.sendKeys("fb");
			Thread.sleep(2000);
			try {
				// Try to find and click the existing option
				inputBoxleadsource.sendKeys(Keys.ENTER);
			} catch (NoSuchElementException e) {
				// If not found, click the 'Add' option
				WebElement addOption = driver
						.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
				addOption.click();
			}

			// Date captured
			driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='1']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// Pain points
			driver.findElement(By.id("Pain Points3")).sendKeys("2");
			Thread.sleep(2000);

			// Product interest
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input"))
					.sendKeys("Product1");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Product1']")).click();

			// Business development representative
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input"))
					.sendKeys("Surbhi");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Surbhi Raghuwanshi']")).click();
			Thread.sleep(2000);

			// deal size
			driver.findElement(By.id("Deal Size7")).sendKeys("10");
			Thread.sleep(2000);

//			// Budget
//			driver.findElement(By.id("Budget6")).sendKeys("6");
//			Thread.sleep(2000);

			// Timeline
			driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// Decision Makers
			driver.findElement(By.id("Decision Makers9")).sendKeys("xyz");
			Thread.sleep(2000);

			// Interest Level
//			driver.findElement(By.id("drpVal-Interest_Level")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Interest_Level")).sendKeys("High");
//			Thread.sleep(2000);
//			// Simulate pressing the Enter key independently using Actions class
//			Actions actions = new Actions(driver);
//			actions.sendKeys(Keys.ENTER).perform(); // Press Enter globally

			// Lead Score
//			driver.findElement(By.id("drpVal-Lead_Score")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Lead_Score")).sendKeys("10");
//			Thread.sleep(2000);
//			// Simulate pressing the Enter key independently using Actions class
//			Actions actions1 = new Actions(driver);
//			actions1.sendKeys(Keys.ENTER).perform(); // Press Enter globally

			// reffered by
//			driver.findElement(By.id("drpVal-Referred_By")).click();
//			Thread.sleep(2000);

			// bid id
//			driver.findElement(By.id("Bid ID13")).sendKeys("1");
//			Thread.sleep(2000);

			// Win checkbox
//			driver.findElement(By.id("Win")).click();
//			Thread.sleep(3000);

			// Scroll down using the down arrow key
			scrollDown(5);

			// contact name
			try {
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Re-locate fresh element just before interaction
				WebElement contactNameField = wait1
						.until(ExpectedConditions.elementToBeClickable(By.id("ContactName")));

				contactNameField.clear();
				contactNameField.sendKeys("xyz");

				// Small wait to let frontend scripts catch up
				Thread.sleep(500);

				// Send TAB to trigger blur/save
				contactNameField.sendKeys(Keys.TAB);

			} catch (StaleElementReferenceException e) {
				// Retry once if stale
				WebElement contactNameField = driver.findElement(By.id("ContactName"));
				contactNameField.clear();
				contactNameField.sendKeys("xyz");
				Thread.sleep(500);
				contactNameField.sendKeys(Keys.TAB);
			}

			// Job title
			driver.findElement(By.id("JobTitle")).sendKeys("Tester");
			Thread.sleep(2000);

			// Email Address
			driver.findElement(By.id("EmailAddress")).sendKeys("Tester@gmail.com");
			Thread.sleep(2000);

			// Phone Number
			driver.findElement(By.id("PhoneNumber")).sendKeys("1234567890");
			Thread.sleep(2000);

			// mailing address
			driver.findElement(By.id("MailingAddress")).sendKeys("Gmail");
			Thread.sleep(2000);

			// dept Name
			driver.findElement(By.id("DepartmentName")).sendKeys("IT");
			Thread.sleep(2000);

			// Use JavaScript to scroll horizontally to the right within the container
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement scrollContainer = driver.findElement(By.xpath("//div[@class='form-table']"));
			js.executeScript("arguments[0].scrollLeft += 500;", scrollContainer);

			Thread.sleep(2000);

			// Social Media Link
			driver.findElement(By.id("SocialMediaLink")).sendKeys("linkdin");
			Thread.sleep(2000);

			// add button
//			driver.findElement(By.id("addNewRow")).click();
//			Thread.sleep(2000);

			// Scroll down using the down arrow key
			scrollDown(9);

			// method of last contact
			Thread.sleep(5000);
			driver.findElement(By.id("Methodoflastcontact")).sendKeys("mobile");
			Thread.sleep(2000);

			// notes of last contact
			driver.findElement(By.id("Notesonlastcontact")).sendKeys("hghg");
			Thread.sleep(2000);

			// add
//			driver.findElement(By.id("addNewRow")).click();
//			Thread.sleep(2000);

			// Win loss
			WebElement winDropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")));
			winDropdown.click();

			// Step 2: Type "new" and press ENTER
			WebElement wininputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input")));
			wininputBox.sendKeys("New");
			wininputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// generate mail
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[10]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[10]//input"))
					.sendKeys("Generate");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[normalize-space()='Generate']")).click();
			Thread.sleep(10000);

		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on proceed buttor for lead managment")
	public void click_on_proceed_button_for_lead_managment() {

		try {
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("successfully created lead managment task")
	public void successfully_created_lead_managment_task() {
		System.out.println("Successfully created lead management task");
	}

	@Given("approver login for lead managment to check task")
	public void approver_login_for_lead_managment_to_check_task() throws InterruptedException {
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(1000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on my task for lead managment")
	public void click_on_my_task_for_lead_managment() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("check for lead mangment task")
	public void check_for_lead_mangment_task() throws Exception {
		try {

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,100)");
			Thread.sleep(3000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'lead Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Smart Sales')]"));

			// Navigate to the sibling div with the class 'tableScrollOnly'
			WebElement tableScrollOnlyDiv = projectManagementDiv
					.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));

			// Locate the table within this div
			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));

			// Locate the tbody, tr, td, div, and then the label
			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));

			// Click the label
			label.click();
			Thread.sleep(15000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on complete button for lead managment")
	public void click_on_complete_button_for_lead_managment() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(3000);
		// Win loss
		WebElement winDropdown11 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")));
		winDropdown11.click();

		// Step 2: Type "new" and press ENTER
		WebElement wininputBox11 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input")));
		wininputBox11.sendKeys("Win");
		wininputBox11.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		driver.findElement(By.id("completep_id")).click();
		Thread.sleep(8000);

//		// repeat for mql sql
//		for (int i = 0; i < 4; i++) {
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(1000);
//			driver.findElement(By.id("MyTasks_id")).click();
//			Thread.sleep(10000);
//			// Locate the div with the class 'queuetop'
//			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));
//
//			// From this div, locate the div containing the text 'Smart Sales'
//			WebElement projectManagementDiv = queueTopDiv
//					.findElement(By.xpath("//div[contains(text(), 'Smart Sales')]"));
//
//			// Navigate to the sibling div with the class 'tableScrollOnly'
//			WebElement tableScrollOnlyDiv = projectManagementDiv
//					.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));
//
//			// Locate the table within this div
//			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));
//
//			// Locate the tbody, tr, td, div, and then the label
//			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));
//
//			// Click the label
//			label.click();
//			Thread.sleep(8000);
//
//			JavascriptExecutor jse11 = (JavascriptExecutor) driver;
//			jse11.executeScript("window.scrollBy(0,680)");
//			Thread.sleep(3000);
//			// If it's the last iteration, handle the checkbox and select "win"
//			if (i == 3) {
//				// Locate the checkbox container
//				driver.findElement(By.id("drpVal-Win-Loss")).click();
//				Thread.sleep(2000);
//				driver.findElement(By.id("drpinp-Win-Loss")).sendKeys("win");
//				Thread.sleep(2000);
//				Actions actions = new Actions(driver);
//
//				// Simulate pressing the Enter key
//				actions.sendKeys(Keys.ENTER).perform();
//				Thread.sleep(2000);
//			}
//
//			driver.findElement(By.id("completep_id")).click();
//			Thread.sleep(8000);
//		}

	}

	@Then("successfully completed lead managment task")
	public void successfully_completed_lead_managment_task() {
		System.out.println("successfully completed lead managment task");
	}

	// close the task
	@Given("login for lead managment to close the task")
	public void login_for_lead_managment_to_close_the_task() throws Exception {
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);

			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on my task for lead managment to close task")
	public void click_on_my_task_for_lead_managment_to_close_task() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(8000);
//			driver.findElement(By.xpath(
//					"//span[contains(@class, 'dDrp')]//span[contains(@class, 'lastChild') and text()='My task']"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath(
//					"//div[contains(@class, 'taskHover')]//div[contains(@class, 'taskRow')]//span[@id='in_id' and text()='Task created by me']"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("FetchTask_id")).click();
//			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on complete button for lead managment to close task")
	public void click_on_complete_button_for_lead_managment_to_close_task() throws Exception {
		try {

//			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,500)");
			Thread.sleep(3000);

			// Locate the element and click on it
//			WebElement elementToClick = driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-process-container/ui-view/app-new-task-list/div[2]/div[2]/tabset/div/tab[2]/div[2]/div/div[2]/div/div[1]/div/div[2]/table/tbody/tr[1]/td[1]/div/label/div/span"));
//			elementToClick.click();

			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'lead Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Smart Sales')]"));

			// Navigate to the sibling div with the class 'tableScrollOnly'
			WebElement tableScrollOnlyDiv = projectManagementDiv
					.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));

			// Locate the table within this div
			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));

			// Locate the tbody, tr, td, div, and then the label
			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));

			// Click the label
			label.click();
			Thread.sleep(15000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully closed lead managment task")
	public void successfully_closed_lead_managment_task() throws InterruptedException {
		jse.executeScript("window.scrollBy(0,430)");
		Thread.sleep(3000);
		// Win loss
		WebElement winDropdown11 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")));
		winDropdown11.click();

		// Step 2: Type "new" and press ENTER
		WebElement wininputBox11 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input")));
		wininputBox11.sendKeys("Win");
		wininputBox11.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		driver.findElement(By.id("completep_id")).click();
		Thread.sleep(8000);
	}

	@Given("login for smart sales gmail body")
	public void login_for_smart_sales_gmail_body() throws Exception {
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);

			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on smart sales for gmail body")
	public void click_on_smart_sales_for_gmail_body() throws InterruptedException {
		try {
			Thread.sleep(2000); // fav-process-Smart Sales
			driver.findElement(By.id("SmartSales")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("fill the form for gmail body verify")
	public void fill_the_form_for_gmail_body_verify() throws InterruptedException {
		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Open the dropdown for Company Name
			wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]"))).click();

			// Input "HDFC" into the dropdown search
			WebElement inputBox = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			inputBox.sendKeys("HDFC");

			// Try to locate the existing option
			List<WebElement> options = driver.findElements(By.xpath("//span[normalize-space()='HDFC']"));

			if (!options.isEmpty()) {
				// If "HDFC" is found, click on it
				options.get(0).click();
			} else {
				// If "HDFC" is not found, click the "Add" button and fill details
				WebElement addButton = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addButton.click();
				Thread.sleep(2000);

				// Industry value
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(5000);
				WebElement inputBox1 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox1.sendKeys("Industry2");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox1.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// no of employess
				driver.findElement(By.id("No of Employees2")).sendKeys("10");
				Thread.sleep(2000);

				// revenue
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(2000);
				WebElement inputBox2 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox2.sendKeys("100");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox2.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// company website
				driver.findElement(By.id("Company Website4")).sendKeys("abc.com");
				Thread.sleep(2000);

				// company info
				driver.findElement(By.id("Company Information5")).sendKeys("Company Information5");
				Thread.sleep(2000);

				// cat
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(2000);
				WebElement inputBox3 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox3.sendKeys("cat1");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox3.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// subCat
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[8]")).click();
				Thread.sleep(2000);
				WebElement inputBox4 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox4.sendKeys("subCat");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox4.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
				Thread.sleep(2000);

			}

			// Lead source
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")).click();
			Thread.sleep(2000);
			WebElement inputBoxleadsource = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			inputBoxleadsource.sendKeys("fb");
			Thread.sleep(2000);
			try {
				// Try to find and click the existing option
				inputBoxleadsource.sendKeys(Keys.ENTER);
			} catch (NoSuchElementException e) {
				// If not found, click the 'Add' option
				WebElement addOption = driver
						.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
				addOption.click();
			}

			// Date captured
			driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='1']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// Pain points
			driver.findElement(By.id("Pain Points3")).sendKeys("2");
			Thread.sleep(2000);

			// Product interest
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input"))
					.sendKeys("Product1");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Product1']")).click();

			// Business development representative
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input"))
					.sendKeys("Surbhi");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Surbhi Raghuwanshi']")).click();
			Thread.sleep(2000);

			// deal size
			driver.findElement(By.id("Deal Size7")).sendKeys("10");
			Thread.sleep(2000);

//			// Budget
//			driver.findElement(By.id("Budget6")).sendKeys("6");
//			Thread.sleep(2000);

			// Timeline
			driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// Decision Makers
			driver.findElement(By.id("Decision Makers9")).sendKeys("xyz");
			Thread.sleep(2000);

			// Interest Level
//			driver.findElement(By.id("drpVal-Interest_Level")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Interest_Level")).sendKeys("High");
//			Thread.sleep(2000);
//			// Simulate pressing the Enter key independently using Actions class
//			Actions actions = new Actions(driver);
//			actions.sendKeys(Keys.ENTER).perform(); // Press Enter globally

			// Lead Score
//			driver.findElement(By.id("drpVal-Lead_Score")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Lead_Score")).sendKeys("10");
//			Thread.sleep(2000);
//			// Simulate pressing the Enter key independently using Actions class
//			Actions actions1 = new Actions(driver);
//			actions1.sendKeys(Keys.ENTER).perform(); // Press Enter globally

			// reffered by
//			driver.findElement(By.id("drpVal-Referred_By")).click();
//			Thread.sleep(2000);

			// bid id
			driver.findElement(By.id("Bid ID13")).sendKeys("1");
			Thread.sleep(2000);

			// Win checkbox
//			driver.findElement(By.id("Win")).click();
//			Thread.sleep(3000);

			// Scroll down using the down arrow key
			scrollDown(5);

			// contact name
			try {
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Re-locate fresh element just before interaction
				WebElement contactNameField = wait1
						.until(ExpectedConditions.elementToBeClickable(By.id("ContactName")));

				contactNameField.clear();
				contactNameField.sendKeys("xyz");

				// Small wait to let frontend scripts catch up
				Thread.sleep(500);

				// Send TAB to trigger blur/save
				contactNameField.sendKeys(Keys.TAB);

			} catch (StaleElementReferenceException e) {
				// Retry once if stale
				WebElement contactNameField = driver.findElement(By.id("ContactName"));
				contactNameField.clear();
				contactNameField.sendKeys("xyz");
				Thread.sleep(500);
				contactNameField.sendKeys(Keys.TAB);
			}

			// Job title
			driver.findElement(By.id("JobTitle")).sendKeys("Tester");
			Thread.sleep(2000);

			// Email Address
			driver.findElement(By.id("EmailAddress")).sendKeys("Tester@gmail.com");
			Thread.sleep(2000);

			// Phone Number
			driver.findElement(By.id("PhoneNumber")).sendKeys("1234567890");
			Thread.sleep(2000);

			// mailing address
			driver.findElement(By.id("MailingAddress")).sendKeys("Gmail");
			Thread.sleep(2000);

			// dept Name
			driver.findElement(By.id("DepartmentName")).sendKeys("IT");
			Thread.sleep(2000);

			// Use JavaScript to scroll horizontally to the right within the container
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement scrollContainer = driver.findElement(By.xpath("//div[@class='form-table']"));
			js.executeScript("arguments[0].scrollLeft += 500;", scrollContainer);

			Thread.sleep(2000);

			// Social Media Link
			driver.findElement(By.id("SocialMediaLink")).sendKeys("linkdin");
			Thread.sleep(2000);

			// add button
//			driver.findElement(By.id("addNewRow")).click();
//			Thread.sleep(2000);

			// Scroll down using the down arrow key
			scrollDown(9);

			// method of last contact
			Thread.sleep(5000);
			driver.findElement(By.id("Methodoflastcontact")).sendKeys("mobile");
			Thread.sleep(2000);

			// notes of last contact
			driver.findElement(By.id("Notesonlastcontact")).sendKeys("hghg");
			Thread.sleep(2000);

			// add
//			driver.findElement(By.id("addNewRow")).click();
//			Thread.sleep(2000);

			// Win loss
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input")).sendKeys("Win");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[normalize-space()='Win']")).click();
			Thread.sleep(1000);

			// generate mail
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[10]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[10]//input"))
					.sendKeys("Generate");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[normalize-space()='Generate']")).click();
			Thread.sleep(10000);

		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("check the email body")
	public void check_the_email_body() {

		// Fetch the email body text area
		WebElement emailBody = driver.findElement(By.xpath("//div[@class='angular-editor-textarea']"));

		// Get the text inside it
		String emailText = emailBody.getText();
		System.out.print(emailText);

		// Values to validate
		String[] expectedValues = { "Surbhi Raghuwanshi", "Product1" };

		// Check for each value
		for (String value : expectedValues) {
//            if (emailText.contains(value)) {
//                System.out.println(value + " is present in the email body ✅");
//            } else {
//                System.out.println(value + " is NOT present in the email body ❌");
//            }
//        	if (emailText.toLowerCase().contains(value.toLowerCase())) {
//        	    System.out.println(value + " is present in the email body ✅");
//        	} else {
//        	    System.out.println(value + " is NOT present in the email body ❌");
//        	}
			if (emailText.toLowerCase().contains(value.toLowerCase())) {
				System.out.println(value + " is present in the email body ✅");
			} else {
				fail(value + " is NOT present in the email body ❌");
			}

		}

	}

	@Given("login to check toster message without filling smart sales form")
	public void login_filling_smart_sales_form() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			Thread.sleep(1000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on smart sales for checking toster message")
	public void click_on_smart_sales_for_checking_toster_message() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("SmartSales")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click proceed without feeling form")
	public void click_proceed_without_feeling_form() {
		try {
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("verify toster message is displayd")
	public void verify_toster_message_is_displayd() {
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

	@Given("login and trigger the process and change values")
	public void login_and_trigger_the_process_and_change_values() throws Exception {
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);

			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			Thread.sleep(2000);
			driver.findElement(By.id("SmartSales")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("fill the smart sales form and proceed to check value change")
	public void fill_the_smart_sales_form_and_proceed_to_check_value_change() throws InterruptedException {
		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Open the dropdown for Company Name
			wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]"))).click();

			// Input "HDFC" into the dropdown search
			WebElement inputBox = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			inputBox.sendKeys("HDFC");

			// Try to locate the existing option
			List<WebElement> options = driver.findElements(By.xpath("//span[normalize-space()='HDFC']"));

			if (!options.isEmpty()) {
				// If "HDFC" is found, click on it
				options.get(0).click();
			} else {
				// If "HDFC" is not found, click the "Add" button and fill details
				WebElement addButton = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addButton.click();
				Thread.sleep(2000);

				// Industry value
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(5000);
				WebElement inputBox1 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox1.sendKeys("Industry2");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox1.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// no of employess
				driver.findElement(By.id("No of Employees2")).sendKeys("10");
				Thread.sleep(2000);

				// revenue
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(2000);
				WebElement inputBox2 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox2.sendKeys("100");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox2.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// company website
				driver.findElement(By.id("Company Website4")).sendKeys("abc.com");
				Thread.sleep(2000);

				// company info
				driver.findElement(By.id("Company Information5")).sendKeys("Company Information5");
				Thread.sleep(2000);

				// cat
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[7]")).click();
				Thread.sleep(2000);
				WebElement inputBox3 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox3.sendKeys("cat1");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox3.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}

				// subCat
				driver.findElement(By.xpath("(//div[@class='ng-select-container'])[8]")).click();
				Thread.sleep(2000);
				WebElement inputBox4 = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
				inputBox4.sendKeys("subCat");
				Thread.sleep(2000);
				try {
					// Try to find and click the existing option
					inputBox4.sendKeys(Keys.ENTER);
				} catch (NoSuchElementException e) {
					// If not found, click the 'Add' option
					WebElement addOption = driver
							.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
					addOption.click();
				}
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
				Thread.sleep(2000);

			}

			// Lead source
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")).click();
			Thread.sleep(2000);
			WebElement inputBoxleadsource = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			inputBoxleadsource.sendKeys("fb");
			Thread.sleep(2000);
			try {
				// Try to find and click the existing option
				inputBoxleadsource.sendKeys(Keys.ENTER);
			} catch (NoSuchElementException e) {
				// If not found, click the 'Add' option
				WebElement addOption = driver
						.findElement(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]"));
				addOption.click();
			}

			// Date captured
			driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='1']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// Pain points
			driver.findElement(By.id("Pain Points3")).sendKeys("2");
			Thread.sleep(2000);

			// Product interest
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input"))
					.sendKeys("Product1");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Product1']")).click();

			// Business development representative
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input"))
					.sendKeys("Surbhi");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Surbhi Raghuwanshi']")).click();
			Thread.sleep(2000);

			// deal size
			driver.findElement(By.id("Deal Size7")).sendKeys("10");
			Thread.sleep(2000);

//			// Budget
//			driver.findElement(By.id("Budget6")).sendKeys("6");
//			Thread.sleep(2000);

			// Timeline
			driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// Decision Makers
			driver.findElement(By.id("Decision Makers9")).sendKeys("xyz");
			Thread.sleep(2000);

			// Interest Level
//			driver.findElement(By.id("drpVal-Interest_Level")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Interest_Level")).sendKeys("High");
//			Thread.sleep(2000);
//			// Simulate pressing the Enter key independently using Actions class
//			Actions actions = new Actions(driver);
//			actions.sendKeys(Keys.ENTER).perform(); // Press Enter globally

			// Lead Score
//			driver.findElement(By.id("drpVal-Lead_Score")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Lead_Score")).sendKeys("10");
//			Thread.sleep(2000);
//			// Simulate pressing the Enter key independently using Actions class
//			Actions actions1 = new Actions(driver);
//			actions1.sendKeys(Keys.ENTER).perform(); // Press Enter globally

			// reffered by
//			driver.findElement(By.id("drpVal-Referred_By")).click();
//			Thread.sleep(2000);

			// bid id
			driver.findElement(By.id("Bid ID13")).sendKeys("1");
			Thread.sleep(2000);

			// Win checkbox
//			driver.findElement(By.id("Win")).click();
//			Thread.sleep(3000);

			// Scroll down using the down arrow key
			scrollDown(5);

			// contact name
			try {
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Re-locate fresh element just before interaction
				WebElement contactNameField = wait1
						.until(ExpectedConditions.elementToBeClickable(By.id("ContactName")));

				contactNameField.clear();
				contactNameField.sendKeys("xyz2");

				// Small wait to let frontend scripts catch up
				Thread.sleep(500);

				// Send TAB to trigger blur/save
				contactNameField.sendKeys(Keys.TAB);

			} catch (StaleElementReferenceException e) {
				// Retry once if stale
				WebElement contactNameField = driver.findElement(By.id("ContactName"));
				contactNameField.clear();
				contactNameField.sendKeys("xyz2");
				Thread.sleep(500);
				contactNameField.sendKeys(Keys.TAB);
			}

			// Job title
			driver.findElement(By.id("JobTitle")).sendKeys("Tester2");
			Thread.sleep(2000);

			// Email Address
			driver.findElement(By.id("EmailAddress")).sendKeys("Tester2@gmail.com");
			Thread.sleep(2000);

			// Phone Number
			driver.findElement(By.id("PhoneNumber")).sendKeys("1234987890");
			Thread.sleep(2000);

			// mailing address
			driver.findElement(By.id("MailingAddress")).sendKeys("Gmail2");
			Thread.sleep(2000);

			// dept Name
			driver.findElement(By.id("DepartmentName")).sendKeys("IT");
			Thread.sleep(2000);

			// Use JavaScript to scroll horizontally to the right within the container
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement scrollContainer = driver.findElement(By.xpath("//div[@class='form-table']"));
			js.executeScript("arguments[0].scrollLeft += 500;", scrollContainer);

			Thread.sleep(2000);

			// Social Media Link
			driver.findElement(By.id("SocialMediaLink")).sendKeys("linkdin");
			Thread.sleep(2000);

			// add button
//			driver.findElement(By.id("addNewRow")).click();
//			Thread.sleep(2000);

			// Scroll down using the down arrow key
			scrollDown(9);

			// method of last contact
			Thread.sleep(5000);
			driver.findElement(By.id("Methodoflastcontact")).sendKeys("mobile");
			Thread.sleep(2000);

			// notes of last contact
			driver.findElement(By.id("Notesonlastcontact")).sendKeys("hghg");
			Thread.sleep(2000);

			// add
//			driver.findElement(By.id("addNewRow")).click();
//			Thread.sleep(2000);

			// Win loss
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input")).sendKeys("Win");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[normalize-space()='Win']")).click();
			Thread.sleep(1000);

			// generate mail
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[10]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[10]//input"))
					.sendKeys("Generate");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[normalize-space()='Generate']")).click();
			Thread.sleep(10000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);

		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click complete by changing the values")
	public void click_proceed_by_changing_the_values() throws InterruptedException {
		WebElement dropdown = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")));
		dropdown.click();
		WebElement inputBox = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
		inputBox.sendKeys("leadSource");
		inputBox.sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		// Date captured
		driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
		Thread.sleep(2000);
		driver.findElement(
				By.xpath("//div[normalize-space()='2']"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
		Thread.sleep(2000);

		// pain points
		WebElement painPointsInput = driver.findElement(By.id("Pain Points3"));
		painPointsInput.clear();
		painPointsInput.sendKeys("3");
		Thread.sleep(2000);

		// change bdr
		WebElement dropdown1 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")));
		dropdown1.click();

		// Step 2: Type "Product1" and press ENTER
		WebElement inputBox1 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
		inputBox1.sendKeys("Atul");
		inputBox1.sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		// change deal size value
		WebElement budgetInput = driver.findElement(By.id("Deal Size7"));
		budgetInput.clear();
		budgetInput.sendKeys("5");
		Thread.sleep(2000);

		// change timeline
		driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[normalize-space()='17']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
		Thread.sleep(2000);
		jse.executeScript("window.scrollBy(0,300)");
		Thread.sleep(2000);

		// change bid Bid ID13
		WebElement bidid = driver.findElement(By.id("Bid ID13"));
		bidid.clear();
		bidid.sendKeys("5");
		Thread.sleep(2000);
		jse.executeScript("window.scrollBy(0,800)");
		Thread.sleep(2000);
		driver.findElement(By.id("completep_id")).click();
		Thread.sleep(2000);

	}

	@Then("successfully checked the process")
	public void successfully_checked_the_process() {
	}

}
