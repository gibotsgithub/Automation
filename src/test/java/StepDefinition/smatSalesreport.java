package StepDefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.junit.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class smatSalesreport {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public smatSalesreport() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login subscribers account and check report count for smart sales")
	public void login_subscribers_account_and_check_report_count_for_smart_sales() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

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
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click smart sales report")
	public void click_smart_sales_report() {
		try {
			driver.findElement(By.id("Smart Salesi")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();

			Thread.sleep(30000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("check count smart sales")
	public void check_count_smart_sales() {
		List<WebElement> h1Elements = driver.findElements(By.xpath("(//h1)[3]"));

		boolean isCountGreaterThanOne = false;
		int index = 1;

		for (WebElement h1 : h1Elements) {
			String countText = h1.getText().trim();

			try {
				int count = Integer.parseInt(countText);
				System.out.println("Count " + index + ": " + count);

				if (count > 0) {
					isCountGreaterThanOne = true;
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid count format at index " + index + ": " + countText);
			}

			index++;
		}

		// Fail the scenario if no count is greater than 1
		Assert.assertTrue("No count found greater than 1", isCountGreaterThanOne);
	}

	@Given("login and download report smart sales")
	public void login_and_download_report_smart_sales() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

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
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("download the report smart sales")
	public void download_the_report_smart_sales() {
		try {
			driver.findElement(By.id("Smart Salesi")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
			Thread.sleep(20000);
			driver.findElement(By.xpath("(//i[@class='icon fa fa-refresh font-size'])[2]")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("(//i[@class='icon fa fa-download fa-1x font-size'])[2]")).click();
			Thread.sleep(5000);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Given("login and check my leads Report Details smart sales")
	public void login_and_check_my_leads_Report_Details_smart_sales() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); 
			}
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify the data details smart sales")
	public void verify_the_data_details_smart_sales() {
		try {
			driver.findElement(By.id("Smart Salesi")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
			Thread.sleep(30000);
//			jse.executeScript("window.scrollBy(0,1000)");
//			Thread.sleep(2000);
			// Locate the inner div
			WebElement innerDiv = driver.findElement(By.xpath("//div[@class='report-display charts-height']"));

			// Scroll down by 500 pixels inside this div using JavascriptExecutor
			JavascriptExecutor js = (JavascriptExecutor) driver;
			// js.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 900;",
			// innerDiv);
			js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", innerDiv);
			driver.findElement(By.xpath("(//i[@class='icon fa fa-refresh font-size'])[9]")).click();

			Thread.sleep(5000);

			// verify data
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// table element
			WebElement table = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//table)[4]")));

			// all table rows
			List<WebElement> rows = table.findElements(By.tagName("tr"));

			for (int i = 0; i < rows.size(); i++) {
				List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));

				System.out.print("Row " + (i + 1) + ": ");
				for (WebElement col : cols) {
					System.out.print(col.getText() + " | ");
				}
				System.out.println();
			}

			// Verification Check if specific data exists
			boolean isDataPresent = rows.stream().flatMap(row -> row.findElements(By.tagName("td")).stream())
					.anyMatch(td -> td.getText().contains("fb"));

			Assert.assertTrue("Data verification FAILED! Expected data not found in the table.", isDataPresent);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Given("login subscribers account and check report count updated smart sales")
	public void login_subscribers_account_and_check_report_count_updated_smart_sales() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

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

	@When("click smart sales report to check update count")
	public void click_smart_sales_report_to_check_update_count() {
		try {
			driver.findElement(By.id("Smart Salesi")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();

			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("check count update smart sales")
	public void check_count_update_samrt_sales() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Step 1: Capture Initial Count
		int initialCount = getTaskCount();
		System.out.println("Initial Task Count: " + initialCount);
		Thread.sleep(2000);
		driver.findElement(By.id("Home_id")).click();
		Thread.sleep(5000);
		// Step 2: Add a New Task (Modify this according to your application)
		addNewTask();

		Thread.sleep(5000);
		driver.findElement(By.id("Home_id")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("Smart Salesi")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
		Thread.sleep(20000);
		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
		Thread.sleep(20000);

		// Step 3: Wait for the page to reflect changes
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("(//h1)[3]"),
				String.valueOf(initialCount + 1)));

		// Step 4: Capture Updated Count
		int updatedCount = getTaskCount();
		System.out.println("Updated Task Count: " + updatedCount);

		// Step 5: Verify that the count increased by 1
		Assert.assertEquals("Task count did not increase as expected!", initialCount + 1, updatedCount);
	}

// Method to fetch the task count from the page
	public int getTaskCount() {
		List<WebElement> h1Elements = driver.findElements(By.xpath("(//h1)[3]"));

		for (WebElement h1 : h1Elements) {
			String countText = h1.getText().trim();
			try {
				return Integer.parseInt(countText);
			} catch (NumberFormatException e) {
				System.out.println("Invalid count format: " + countText);
			}
		}

		return 0; // Default return value if no valid count is found
	}

// Method to perform actions to add a new task (Modify this as per your system)
	public void addNewTask() throws Exception {

		try {
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("SmartSales")).click();
			Thread.sleep(2000);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Open the dropdown for Company Name
			wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]"))).click();

			Thread.sleep(1000);

			// Input "HDFC" into the dropdown search
			WebElement companyInput = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			companyInput.sendKeys("HDFC");

			Thread.sleep(1500); // Wait for the list to populate

			// Check if matching option is visible in dropdown
			List<WebElement> dropOptions = driver.findElements(By.xpath("//span[normalize-space()='HDFC']"));

			if (!dropOptions.isEmpty()) {
				// Press Enter to select the first matching option
				companyInput.sendKeys(Keys.ENTER);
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
			WebElement prodintDropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")));
			prodintDropdown.click();

			// Step 2: Type "new" and press ENTER
			WebElement prodintinput = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input")));
			prodintinput.sendKeys("Product1");
			prodintinput.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			// Business development representative
			WebElement prodintDropdown1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")));
			prodintDropdown1.click();

			// Step 2: Type "new" and press ENTER
			WebElement prodintinput1 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			prodintinput1.sendKeys("Surbhi");
			prodintinput1.sendKeys(Keys.ENTER);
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
			WebElement winDropdown1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[10]")));
			winDropdown1.click();

			// Step 2: Type "new" and press ENTER
			WebElement wininputBox1 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[10]//input")));
			wininputBox1.sendKeys("Generate");
			wininputBox1.sendKeys(Keys.ENTER);
			Thread.sleep(10000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(30000);

			// complete task
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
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

		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}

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
}
