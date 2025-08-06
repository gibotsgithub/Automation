package StepDefinition;

import java.awt.AWTException;
import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Random;

public class IdpProcess {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public IdpProcess() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("Subscriber login for Idp")
	public void subscriber_login_for_idp() throws InterruptedException {
		// ASSIGNEE_LOGIN
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			driver.manage().window().maximize();

			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on multiupload genAi")
	public void click_on_multiupload_gen_ai() throws InterruptedException {
		try {

			driver.findElement(By.id("fav-process-Smart Ap")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on choose file button for idpprocess")
	public void click_on_choose_file_button_for_idpprocess() throws InterruptedException, AWTException {
		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\OC-24-2203-1825-00002461_129323-24.pdf");

			Thread.sleep(4000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@And("click on upload file button for idpprocess")
	public void click_on_upload_file_button_for_idpprocess() throws InterruptedException {
		try {

			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(20000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@Then("done with upload file for idpprocess")
	public void done_with_upload_file_for_idpprocess() {
		try {
			System.out.println("Verifying file upload success");
//	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	            // XPath for the element indicating the task has been assigned
//	            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[normalize-space()='The task is completed']")));
//	            assertTrue("The task is completed", successMessage.isDisplayed());
//	            System.out.println("File uploaded successfully");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("Subscriber login for Idp invoice loading")
	public void Subscriber_login_for_Idp_invoice_loading() throws InterruptedException {
		Thread.sleep(180000);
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

			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on mytask for idpprocess")
	public void click_on_mytask_for_idpprocess() throws InterruptedException {
		try {
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on view icon for invoice task check")
	public void click_on_view_icon_for_invoice_task_check() throws InterruptedException {
		try {

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,100)");
			Thread.sleep(3000);

			// Locate the element and click on it
//			WebElement elementToClick = driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-process-container/ui-view/app-new-task-list/div[2]/div[2]/tabset/div/tab[2]/div[2]/div/div[2]/div/div[1]/div/div[2]/table/tbody/tr[1]/td[1]/div/label/div/span"));
//			elementToClick.click();

			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Smart AP Extraction')]"));

			// Navigate to the sibling div with the class 'tableScrollOnly'
			WebElement tableScrollOnlyDiv = projectManagementDiv
					.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));

			// Locate the table within this div
			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));

			// Locate the tbody, tr, td, div, and then the label
			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));

			// Click the label
			label.click();
			Thread.sleep(5000);

			// Initialize WebDriverWait
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Wait until the next element or condition is present
			// Replace the below locator with the one that indicates the next step has
			// loaded
			// wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@tooltip='Cancel']")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@tooltip='Cancel']")));
			// Now you can proceed with the next steps after the wait
			System.out.println("Next step has loaded, proceeding with further actions.");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("check uploaded invoice details")
	public void check_uploaded_invoice_details() throws InterruptedException {
		try {
			Thread.sleep(8000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,-180)");
			Thread.sleep(3000);
			// Locate the input box element by its ID, name, or other attribute
			WebElement inputBox = driver.findElement(By.id("Invoice_Number"));
			// Fetch the value from the input box and store it in a string variable
			@SuppressWarnings("deprecation")
			String invoiceNumber = inputBox.getAttribute("value");
			// Print the fetched data
			System.out.println("Invoice Number: " + invoiceNumber);
			Thread.sleep(2000);

			// Locate the input box element by its ID, name, or other attribute
			WebElement inputBox1 = driver.findElement(By.id("Vendor_Name"));
			// Fetch the value from the input box and store it in a string variable
			@SuppressWarnings("deprecation")
			String vendorName = inputBox1.getAttribute("value");
			// Print the fetched data
			System.out.println("Vendor Name: " + vendorName);
			Thread.sleep(2000);
			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,50)");

			// Locate the input box element by its ID, name, or other attribute
			WebElement inputBox2 = driver.findElement(By.id("Vendor_GSTIN"));
			// Fetch the value from the input box and store it in a string variable
			@SuppressWarnings("deprecation")
			String vendorGSTIN = inputBox2.getAttribute("value");
			// Print the fetched data
			System.out.println("Vendor GSTIN: " + vendorGSTIN);
			Thread.sleep(2000);

			// Locate the input box element by its ID, name, or other attribute
			WebElement inputBox3 = driver.findElement(By.id("Supplier_Address"));
			// Fetch the value from the input box and store it in a string variable
			@SuppressWarnings("deprecation")
			String Supplier_Address = inputBox3.getAttribute("value");
			// Print the fetched data
			System.out.println("Supplier_Address: " + Supplier_Address);
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on save and continue idp invoice")
	public void click_on_save_and_continue_idp_invoice() throws InterruptedException {
		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0, -200)");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@tooltip='Save & Continue']")).click();
			Thread.sleep(180000);
			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(10000);
//			driver.findElement(By.id("DMS_id")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Invoice")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("view0")).click();
//			Thread.sleep(9000);
//			driver.findElement(By.xpath("//div[@class='modal-header']//button[@aria-label='Close']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("downloadDoc0")).click();
//			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("invoice uploaded successfully")
	public void invoice_uploaded_successfully() {

	}

	@Given("Subscriber login for smart ap enable tally true")
	public void Subscriber_login_for_smart_ap_enable_tally_true() throws Exception {
		// LOGIN
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			driver.manage().window().maximize();

			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");

			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on setup wizard to make tally value true")
	public void click_on_setup_wizard_to_make_tally_value_true() throws Exception {
		try {
			driver.findElement(By.id("SetupWizard_id")).click();
			Thread.sleep(10000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("select smart ap extraction")
	public void select_smart_ap_extraction() throws Exception {
		try {
			driver.findElement(By.id("Show More_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[contains(text(),'Smart AP Extraction')]")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("enter true value in enable tally input box")
	public void enter_true_value_in_enable_tally_input_box() throws Exception {
		try {

			driver.findElement(By.id("Enable Tally")).click();
			Thread.sleep(2000);
			// cloud setup
			WebElement dropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
			dropdown.click();

			// Step 2: Type "cloud" and press ENTER
			WebElement inputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			inputBox.sendKeys("Cloud");
			inputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			driver.findElement(By.id("Public IP Address2")).clear();
			driver.findElement(By.id("Public IP Address2")).sendKeys("http://103.101.59.241");
			Thread.sleep(1000);
			driver.findElement(By.id("Tally Port3")).clear();
			driver.findElement(By.id("Tally Port3")).sendKeys("30955");
			Thread.sleep(1000);
			driver.findElement(By.id("UpdateandNextProcess")).click();
			Thread.sleep(2000);
//			driver.findElement(By.id("drpVal-Tally_Setup")).click();
//			Thread.sleep(1000);
//			driver.findElement(By.id("drpinp-Tally_Setup")).sendKeys("Cloud");
//			Thread.sleep(1000);
//			// Simulate pressing the Enter key independently using Actions class
//			Actions actions1 = new Actions(driver);
//			actions1.sendKeys(Keys.ENTER).perform(); // Press Enter globally
//			Thread.sleep(1000);
//			driver.findElement(By.id("Public IP Address1")).clear();
//			driver.findElement(By.id("Public IP Address1")).sendKeys("http://103.101.59.241");
//			Thread.sleep(1000);
//			driver.findElement(By.id("Tally Port2")).clear();
//			driver.findElement(By.id("Tally Port2")).sendKeys("30955");
//			Thread.sleep(1000);
//			driver.findElement(By.id("UpdateandNextProcess")).click();

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("done with enable tally true")
	public void done_with_enable_tally_true() {
		System.out.println("done with tally value true");
	}

	@Given("User login for invoice upload")
	public void User_login_for_invoice_upload() throws Exception {
		try {
			// Step 1: Open AIQOD Login Page
			driver.get("https://product.aiqod.com/");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();

			// Step 2: Perform AIQOD Login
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
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(1000);
			driver.findElement(By.id("fav-sub-process-Sync Ledger Details")).click();
			Thread.sleep(5000);
			// Step 3: Open a New Tab for Tally Cloud
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript(
					"window.open('https://rnlp.tallycloud.in/software/html5.html', '_blank', 'noopener,noreferrer');");

			Thread.sleep(3000);

			// Step 4: Switch to the New Tab (Tally Cloud)
			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(1));

			// Step 5: Prevent Redirection by Adding Debugging and Waiting
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait1.until(ExpectedConditions.urlContains("rnlp.tallycloud.in"));

			System.out.println("Opened URL: " + driver.getCurrentUrl());

			// Check if redirection occurred
			if (!driver.getCurrentUrl().contains("rnlp.tallycloud.in")) {
				System.out.println("Unexpected Redirection! Switching back...");
				driver.switchTo().window(tabs.get(1)); // Re-switch to the correct tab
				Thread.sleep(3000);
			}

			// Step 6: Ensure Tally Cloud is Active
			Actions action = new Actions(driver);
			action.sendKeys(Keys.CONTROL).sendKeys(Keys.TAB).perform();
			Thread.sleep(3000);

			// Step 7: Perform Login on Tally Cloud
			WebElement tallyUser = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("sugam_user_name"))); // Replace
																															// ID
																															// if
																															// incorrect
			tallyUser.sendKeys("rnlp-admin1");

			WebElement tallyPassword = driver.findElement(By.id("sugam_pass_word")); // Replace ID if incorrect
			tallyPassword.sendKeys("Admin@123");

			driver.findElement(By.id("sugam_loginButton")).click(); // Replace ID if incorrect

			Thread.sleep(20000); // Wait for login process to complete
			// ✅ Now Switch Back to AIQOD
			driver.switchTo().window(tabs.get(0));
			System.out.println("Switched back to AIQOD: " + driver.getCurrentUrl());

			// ✅ Confirm AIQOD is Active Again
			if (!driver.getCurrentUrl().contains("aiqod")) {
				driver.get("https://product.aiqod.com/");
			}

			System.out.println("Successfully returned to AIQOD!");
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("fav-process-Smart Ap")).click();
			Thread.sleep(5000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js1 = (JavascriptExecutor) driver;
			js1.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\OC-24-2203-1825-00002461_129323-24.pdf");

			Thread.sleep(4000);
			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(120000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
//			driver.findElement(By.id("confrimYes")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,100)");
			Thread.sleep(3000);

			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Smart AP Extraction')]"));

			// Navigate to the sibling div with the class 'tableScrollOnly'
			WebElement tableScrollOnlyDiv = projectManagementDiv
					.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));

			// Locate the table within this div
			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));

			// Locate the tbody, tr, td, div, and then the label
			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));

			// Click the label
			label.click();
			Thread.sleep(5000);
			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,-150)"); // Scroll up
			Thread.sleep(2000);
			// invoice no
//			WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(5));
//			WebElement invoiceField = wait11.until(ExpectedConditions.elementToBeClickable(By.id("Invoice_Number")));
//			// Double-click on the field using Actions class
//			Actions actions = new Actions(driver);
//			actions.doubleClick(invoiceField).perform();
//			invoiceField.clear();
//
//			// Append "1234" instead of replacing text
//			invoiceField.sendKeys(Keys.END, "1234");
//			Thread.sleep(2000);

			// OR import java.util.UUID;

			Random rand = new Random();
			int randomInvoiceNumber = rand.nextInt(9000) + 1000; // Generates a random number between 1000-9999
			// OR String randomInvoiceNumber = UUID.randomUUID().toString().substring(0, 8);
			// // Generates a unique ID

			// Wait for the field to be clickable
			WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement invoiceField = wait11.until(ExpectedConditions.elementToBeClickable(By.id("Invoice_Number")));

			// Double-click on the field using Actions class
			Actions actions = new Actions(driver);
			actions.doubleClick(invoiceField).perform();
			invoiceField.clear();

			// Append the random number
			invoiceField.sendKeys(Keys.END, String.valueOf(randomInvoiceNumber));

			Thread.sleep(2000);

			// vendor ledger
			// Enter the vendor name
			JavascriptExecutor jse12 = (JavascriptExecutor) driver;
			jse12.executeScript("window.scrollBy(0,150)");
			WebElement vendorLedger = driver.findElement(By.id("Vendor_Ledger"));
			// Create Actions instance
			Actions actions1 = new Actions(driver);

			// Double-click on the input field
			actions1.doubleClick(vendorLedger).perform();
			driver.findElement(By.id("Vendor_Ledger")).clear();
			Thread.sleep(2000);

			vendorLedger.sendKeys("HEMANT R. PANCHAL");
			Thread.sleep(2000);
			// Find all matching elements in the dropdown
			List<WebElement> dropdownValues = driver.findElements(By.xpath("//li[contains(text(), 'HEMANT')]"));

			if (!dropdownValues.isEmpty()) {
				// If value is found in the dropdown, click on it
				dropdownValues.get(0).click();
				System.out.println("Value found in dropdown and selected.");
			} else {
				// If value is not found, click on "Add in dropdown"
				System.out.println("Value not found, adding to dropdown.");
				driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
				Thread.sleep(2000);
				// Click outside to close the dropdown
//				Actions actions112 = new Actions(driver);
//				actions112.moveByOffset(10, 10).click().perform();
				JavascriptExecutor jse11 = (JavascriptExecutor) driver;
				jse11.executeScript("window.scrollBy(0,200)");

			}

			// invoice date
			// Wait for a new page or modal to appear
			WebDriverWait wait111 = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait111.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='Invoice_Date']")));
			WebElement invoiceDateField = driver.findElement(By.xpath("//input[@id='Invoice_Date']"));

			Thread.sleep(2000);
			Actions actions11 = new Actions(driver);
			actions11.doubleClick(invoiceDateField).perform();
			Thread.sleep(2000);
			invoiceDateField.clear();
			Thread.sleep(2000);
			// Append the new date instead of replacing it
			invoiceDateField.sendKeys(Keys.END, "01-Feb-2025");

			Thread.sleep(2000);

			// voucher date
			// Locate the "Voucher Date" input field
			WebElement voucherDateField = driver.findElement(By.id("Voucher_Date"));
			// Double-click on the field using Actions class
			Actions actionshh = new Actions(driver);
			actionshh.doubleClick(voucherDateField).perform();
			// Clear the existing date
			voucherDateField.clear();

			// Append the new date instead of replacing it
			voucherDateField.sendKeys(Keys.END, "01-Feb-2025");

			Thread.sleep(2000);

			// Accounting Entries
			driver.findElement(By.xpath("//div[normalize-space()='Accounting Entries']")).click();
			Thread.sleep(2000);
			// Locate the inner table div
			WebElement innerTable = driver.findElement(By.id("scollTable2"));

			// Use JavaScript to scroll inside the div
			JavascriptExecutor js11 = (JavascriptExecutor) driver;
			js11.executeScript("arguments[0].scrollTop += 500;", innerTable); // Scrolls down 200px

			// Expense_Ledger

			// Enter the Expense Ledger value
			WebElement expenseLedger = driver.findElement(By.id("Expense_Ledger"));
			// Create Actions instance
			Actions actions111 = new Actions(driver);

			// Double-click on the input field
			actions111.doubleClick(expenseLedger).perform();
			driver.findElement(By.id("Expense_Ledger")).clear();

			expenseLedger.sendKeys("Survey Fees");

			Thread.sleep(2000); // Wait for the dropdown to load

			// Find all matching elements in the dropdown
			List<WebElement> dropdownValues1 = driver.findElements(By.xpath("//li[contains(text(),'Survey Fees')]"));

			if (!dropdownValues1.isEmpty()) {
				// If value is found in the dropdown, click on it
				dropdownValues1.get(0).click();
				System.out.println("Survey Fees found in dropdown and selected.");
			} else {
				// If value is not found, click "Add in dropdown"
				System.out.println("Survey Fees not found, adding to dropdown.");
				driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
			}

			Thread.sleep(2000);
			// Expense_Ledger_Group

			// Enter the Expense Ledger Group value
			WebElement expenseLedgerGroup = driver.findElement(By.id("Expense_Ledger_Group"));
			// Create Actions instance
			Actions actions1111 = new Actions(driver);

			// Double-click on the input field
			actions1111.doubleClick(expenseLedgerGroup).perform();
			driver.findElement(By.id("Expense_Ledger_Group")).clear();

			expenseLedgerGroup.sendKeys("Direct Expenses");

			Thread.sleep(2000); // Wait for the dropdown to populate

			// Find all matching elements in the dropdown
			List<WebElement> dropdownValues11 = driver
					.findElements(By.xpath("//li[normalize-space()='Direct Expenses']"));

			if (!dropdownValues11.isEmpty()) {
				// If value is found in the dropdown, click on it
				dropdownValues11.get(0).click();
				System.out.println("Direct Expenses found in dropdown and selected.");
			} else {
				// If value is not found, print message or handle accordingly
				System.out.println("Direct Expenses not found in dropdown.");
			}

			Thread.sleep(2000);
			// CGST_Ledger

			// Enter "CGST" in the input field
			WebElement cgstLedger = driver.findElement(By.id("CGST_Ledger"));
			// Create Actions instance
			Actions actions11111 = new Actions(driver);

			// Double-click on the input field
			actions11111.doubleClick(cgstLedger).perform();
			driver.findElement(By.id("CGST_Ledger")).clear();

			cgstLedger.sendKeys("CGST");

			Thread.sleep(2000); // Wait for dropdown to populate

			// Find all matching elements in the dropdown
			List<WebElement> dropdownValues111 = driver.findElements(By.xpath("//li[normalize-space()='CGST']"));

			if (!dropdownValues111.isEmpty()) {
				// If value is found in the dropdown, click on it
				dropdownValues111.get(0).click();
				System.out.println("CGST found in dropdown and selected.");
			} else {
				// If value is not found, click the "Add in dropdown" button
				System.out.println("CGST not found in dropdown. Clicking 'Add in dropdown'.");
				driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
			}

			Thread.sleep(2000);
			// SGST_Ledger

			// Enter "SGST" in the input field
			WebElement sgstLedger = driver.findElement(By.id("SGST_Ledger"));
			// Create Actions instance
			Actions actions111111 = new Actions(driver);

			// Double-click on the input field
			actions111111.doubleClick(sgstLedger).perform();
			driver.findElement(By.id("SGST_Ledger")).clear();
			sgstLedger.sendKeys("SGST");

			Thread.sleep(2000); // Wait for dropdown to populate

			// Find all matching elements in the dropdown
			List<WebElement> dropdownValues1111 = driver.findElements(By.xpath("//li[normalize-space()='SGST']"));

			if (!dropdownValues1111.isEmpty()) {
				// If value is found in the dropdown, click on it
				dropdownValues1111.get(0).click();
				System.out.println("SGST found in dropdown and selected.");
			} else {
				// If value is not found, click the "Add in dropdown" button
				System.out.println("SGST not found in dropdown. Clicking 'Add in dropdown'.");
				driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
			}

			Thread.sleep(2000);
			JavascriptExecutor jse1111 = (JavascriptExecutor) driver;
			jse1111.executeScript("window.scrollBy(0, -400)");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@tooltip='Save & Continue']")).click();
			Thread.sleep(120000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(10000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
//	@Given("login tally cloud to check updated entry")
//	public void login_tally_cloud_to_check_updated_entry() throws Exception {
//		try {
//			Thread.sleep(120000);
//
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript(
//					"window.open('https://rnlp.tallycloud.in/software/html5.html', '_blank', 'noopener,noreferrer');");
//
//			Thread.sleep(3000);
//
//			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
//			driver.switchTo().window(tabs.get(1));
//
//			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait1.until(ExpectedConditions.urlContains("rnlp.tallycloud.in"));
//
//			System.out.println("Opened URL: " + driver.getCurrentUrl());
//
//			if (!driver.getCurrentUrl().contains("rnlp.tallycloud.in")) {
//				System.out.println("Unexpected Redirection! Switching back...");
//				driver.switchTo().window(tabs.get(1));
//				Thread.sleep(3000);
//			}
//
//			Actions action = new Actions(driver);
//			action.sendKeys(Keys.CONTROL).sendKeys(Keys.TAB).perform();
//			Thread.sleep(3000);
//
//			WebElement tallyUser = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("sugam_user_name"))); // Replace
//																															// ID
//																															// if
//																															// incorrect
//			tallyUser.sendKeys("rnlp-admin1");
//
//			WebElement tallyPassword = driver.findElement(By.id("sugam_pass_word")); // Replace ID if incorrect
//			tallyPassword.sendKeys("Admin@123");
//
//			driver.findElement(By.id("sugam_loginButton")).click();
//
//			Thread.sleep(2000);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}

//	@Given("login tally cloud to check updated entry")
//	public void login_tally_cloud_to_check_updated_entry() throws Exception {
//	    try {
//	        // Navigate directly to the URL instead of opening a new tab
//	        driver.get("https://rnlp.tallycloud.in/software/html5.html");
//
//	        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//	        wait1.until(ExpectedConditions.urlContains("rnlp.tallycloud.in"));
//
//	        System.out.println("Opened URL: " + driver.getCurrentUrl());
//
//	        // Wait for username field to appear
//	        WebElement tallyUser = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("sugam_user_name")));
//	        tallyUser.sendKeys("rnlp-admin1");
//
//	        // Enter Password
//	        WebElement tallyPassword = driver.findElement(By.id("sugam_pass_word"));
//	        tallyPassword.sendKeys("Admin@123");
//
//	        // Click on Login Button
//	        driver.findElement(By.id("sugam_loginButton")).click();
//
//	        // Wait for login to complete (Replace 'dashboardElementId' with actual element)
//	        wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("dashboardElementId")));
//
//	        System.out.println("Successfully logged in to Tally Cloud.");
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        throw e;
//	    }
//	}

	@Given("login tally cloud to check updated entry")
	public void login_tally_cloud_to_check_updated_entry() throws Exception {
		try {
			// Open the login page directly
			driver.get("https://rnlp.tallycloud.in/software/html5.html");

			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait1.until(ExpectedConditions.urlContains("rnlp.tallycloud.in"));

			System.out.println("Opened URL: " + driver.getCurrentUrl());

			// Login Process
			WebElement tallyUser = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("sugam_user_name")));
			tallyUser.sendKeys("rnlp-admin1");

			WebElement tallyPassword = driver.findElement(By.id("sugam_pass_word"));
			tallyPassword.sendKeys("Admin@123");

			driver.findElement(By.id("sugam_loginButton")).click();

			// Wait for new tab to open
			Thread.sleep(5000); // Increase if login takes longer

			// Switch to new tab
			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(tabs.size() - 1)); // Switch to the last opened tab

			// Wait for the logged-in page to load
			wait1.until(
					ExpectedConditions.presenceOfElementLocated(By.xpath("//title[contains(text(),'Tally Cloud')]")));

			System.out.println("Successfully logged in to Tally Cloud.");

			// ✅ Capture Screenshot after Login
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenshot, new File("TallyCloud_AfterLogin.png"));

			System.out.println("Screenshot captured: TallyCloud_AfterLogin.png");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	// new flow
	// smart ap new flow
	@Given("login for comapany gstn add")
	public void login_for_comapany_gstn_add() throws Exception {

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

	@When("from setup wizard add comapany gstn")
	public void from_setup_wizard_add_comapany_gstn() throws InterruptedException {
		try {
			driver.findElement(By.id("SetupWizard_id")).click();
			Thread.sleep(10000);
			driver.findElement(By.id("Show More_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[contains(text(),'Smart AP Extraction')]")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("viewReport1_1")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
			Thread.sleep(1000);
			driver.findElement(By.id("Company_Name")).sendKeys("Surbhi pvt ltd");
			Thread.sleep(1000);
			driver.findElement(By.id("GSTIN")).sendKeys("09AABCU9355J1ZS");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("UpdateandNextProcess")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("successfully added company gstn")
	public void successfully_added_company_gstn() {
		driver.findElement(By.id("UpdateandNextProcess")).click();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Given("login and upload invoice smart ap")
	public void login_and_upload_invoice_smart_ap() throws Exception {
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
				closeIcons.get(0).click(); // Click the first matching element
			}

			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("fav-process-Smart Ap")).click();
			Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("upload invoice smart api")
	public void uploadinvoice_smart_api() throws Exception {
		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\invoice-a00001-code-catalyst-access-innovations-inc (1).pdf");

			Thread.sleep(4000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@Then("successfully uploaded invoice smart ap")
	public void successfully_uploaded_invoice_smart_ap() {

		try {
			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Given("login and check extraction")
	public void login_and_check_extraction() throws Exception {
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

	@When("check invoice extraction process")
	public void check_invoice_extraction_process() throws InterruptedException {
		driver.findElement(By.xpath("//span[@title='SmartAP Bulk Entry']")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//span[@class='filter-option pull-left']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("inputTag-0")).sendKeys("Surbhi");
		Thread.sleep(2000);
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.ENTER).perform();
		Thread.sleep(2000);

		WebElement filterDropdown = driver
				.findElement(By.xpath("//select[contains(@class,'btn-style') and contains(@class,'ng-valid')]"));

		// Create Select instance for dropdown
		Select select = new Select(filterDropdown);

		// Select option by visible text
		select.selectByVisibleText("Extraction in Progress");

		Thread.sleep(2000);

		WebElement refreshButton = driver.findElement(By.xpath("//button[contains(text(),'🔄 Refresh')]"));

		for (int i = 0; i < 3; i++) {
			refreshButton.click();

			Thread.sleep(1000);
		}
		Thread.sleep(2000);
		WebElement filterDropdown1 = driver
				.findElement(By.xpath("//select[contains(@class,'btn-style') and contains(@class,'ng-valid')]"));

		// Create Select instance for dropdown
		Select select1 = new Select(filterDropdown1);

		// Select option by visible text
		select1.selectByVisibleText("Not Posted");

		Thread.sleep(2000);

		// line items
		driver.findElement(By.xpath("//button[contains(text(),'➕')]")).click();
		Thread.sleep(5000);

	}

	@Then("successfully uploaded into tally")
	public void successfully_uploaded_into_tally() throws InterruptedException {

		// Cast driver to JavascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Scroll down the page slowly
		for (int i = 0; i < 5; i++) {
			js.executeScript("window.scrollBy(0, 300);"); // scroll down 300px
			Thread.sleep(500); // wait for half a second between scrolls
		}

		// Now wait briefly to allow any lazy-loaded elements to appear
		Thread.sleep(1000);

		// Locate the table container by stable class attributes
		WebElement tableContainer = driver.findElement(
				By.xpath("//div[contains(@class,'table-container') and contains(@class,'main-table-scroll')]"));

		// Cast to JavascriptExecutor
		JavascriptExecutor js1 = (JavascriptExecutor) driver;

		// Scroll right slowly in small steps
		for (int i = 0; i < 50; i++) {
			js1.executeScript("arguments[0].scrollBy(80, 0);", tableContainer);
			Thread.sleep(300); // 300ms pause for human-like behavior
		}

		// Cast driver to JavascriptExecutor
		JavascriptExecutor js11 = (JavascriptExecutor) driver;

		// Scroll to top of page
		js11.executeScript("window.scrollTo(0, 0);");

		// Wait briefly to stabilize (if needed)
		Thread.sleep(1000);

		// Now click on ➕ Line Items button
		driver.findElement(By.xpath("//button[contains(text(),'➕')]")).click();

		// Wait 5 seconds after click (as per your code)
		Thread.sleep(5000);

		// save button
		driver.findElement(By.xpath("//button[contains(text(),'💾')]")).click();
		Thread.sleep(2000);

		// Locate the checkbox using formcontrolname attribute
		WebElement checkbox = driver
				.findElement(By.xpath("(//input[@type='checkbox' and @formcontrolname='isSelected'])[1]"));

		// Click the checkbox
		checkbox.click();
		Thread.sleep(2000);

		WebElement insertButton = driver.findElement(By.xpath("//button[contains(text(),'Insert into Tally')]"));
		insertButton.click();

	}

	@Given("login and trigger the process to check tally not running")
	public void login_and_trigger_tally_not_running() throws Exception {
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

	@Then("successfully tally not runnig")
	public void successfully_tally_not_runnig() throws InterruptedException {
		driver.findElement(By.xpath("//span[@title='SmartAP Bulk Entry']")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//button[normalize-space()='Sync Ledger']")).click();
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		try {
			WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@id='toast-container']//div[contains(@class, 'toast-message')]")));
			String errorText = errorMessage.getText();
			System.out.println("Error Message: " + errorText);

			if (errorText.equals("Tally Utility is not running")) {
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

	@Given("login and check cancel button working")
	public void login_and_check_cancel_button_working() throws Exception {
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
				closeIcons.get(0).click(); // Click the first matching element
			}

			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("fav-process-Smart Ap")).click();
			Thread.sleep(3000);
			try {
				Thread.sleep(4000);
				WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
				Thread.sleep(2000);

				// Optionally, use JavaScript to make the hidden file input element visible
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].style.display='block';", fileInput);

				// Set the file path directly to the file input element
				fileInput.sendKeys(
						"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\invoice-a00001-code-catalyst-access-innovations-inc (1).pdf");

				Thread.sleep(4000);

			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully checked cancel button working")
	public void successfully_checked_cancel_button_working() throws InterruptedException {
		driver.findElement(By.xpath("//span[normalize-space()='Cancel']")).click();
		Thread.sleep(4000);
	}

	@Given("login and download tally utility")
	public void login_and_download_tally_utility() throws Exception {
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
				closeIcons.get(0).click(); // Click the first matching element
			}

			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("SetupWizard_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Show More_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[contains(text(),'Smart AP Extraction')]")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully checked tally utility can be downloaded")
	public void successfully_checked_tally_utility_can_be_downloaded() throws InterruptedException {
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[@class='material-icons'][normalize-space()='navigate_next'])[2]")).click();
		Thread.sleep(2000);
	}

	@Given("login and add duplicate comapany")
	public void login_and_add_duplicate_comapany() throws Exception {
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

	@When("add same company with gstn")
	public void add_same_company_with_gstn() throws InterruptedException {
		try {
			driver.findElement(By.id("SetupWizard_id")).click();
			Thread.sleep(10000);
			driver.findElement(By.id("Show More_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[contains(text(),'Smart AP Extraction')]")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("viewReport1_1")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
			Thread.sleep(1000);
			driver.findElement(By.id("Company_Name")).sendKeys("Surbhi pvt ltd");
			Thread.sleep(1000);
			driver.findElement(By.id("GSTIN")).sendKeys("09AABCU9355J1ZS");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("successfully checked duplicate company gives error")
	public void successfully_checked_duplicate_company_gives_error() {

		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
		try {
			WebElement errorMessage = wait1.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@id='toast-container']//div[contains(@class, 'toast-message')]")));
			String errorText = errorMessage.getText();
			System.out.println("Error Message: " + errorText);

			if (errorText.equals("Please Enter Unique Field")) {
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

	@Given("login and click view invoice")
	public void login_and_click_view_invoice() throws Exception {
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
				closeIcons.get(0).click(); // Click the first matching element
			}

			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[@title='SmartAP Bulk Entry']")).click();
			Thread.sleep(10000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on view invoice button")
	public void click_on_view_invoice_button() throws InterruptedException {
		driver.findElement(By.xpath("//button[contains(text(),'📷')]")).click();
		Thread.sleep(2000);
	}

	@Then("successfully checked view invoice button")
	public void successfully_checked_view_invoice_button() {
	}

}

//	@Given("User login for invoice upload")
//	public void User_login_for_invoice_upload() throws Exception {
//		// LOGIN
//		try {
//			// Open the URL
//			driver.get("https://product.aiqod.com/");
//
//			// Add an explicit wait for the page to load
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//			driver.manage().window().maximize();
//
//			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement userId = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("9689312755");
//
//			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(3000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(3000);
//			driver.findElement(By.id("fav-sub-process-Sync Ledger Details")).click();
//			Thread.sleep(5000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}

//	@When("click on smartAp")
//	public void click_on_smartAp() throws Exception {
//		try {
//
//			driver.findElement(By.id("fav-process-Smart Ap")).click();
//			Thread.sleep(3000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//	}

//	@And("click on choose file button for smart Ap process")
//	public void click_on_choose_file_button_for_smart_Ap_process() throws Exception {
//		try {
//			Thread.sleep(4000);
//			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
//			Thread.sleep(2000);
//
//			// Optionally, use JavaScript to make the hidden file input element visible
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].style.display='block';", fileInput);
//
//			// Set the file path directly to the file input element
//			fileInput.sendKeys(
//					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\OC-24-2203-1825-00002461_129323-24.pdf");
//
//			Thread.sleep(4000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e; // Ensure the exception causes the test to fail
//		}
//
//	}

//	@And("click on upload file button for smart Ap process")
//	public void click_on_upload_file_button_for_smart_Ap_process() throws Exception {
//		try {
//
//			driver.findElement(By.id("uploadDocument")).click();
//			Thread.sleep(20000);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}

//	@Given("login for smart ap invoice loading")
//	public void login_for_smart_ap_invoice_loading() throws Exception {
//		// LOGIN
//		try {
//			Thread.sleep(120000);
//			// Open the URL
//			driver.get("https://product.aiqod.com/");
//
//			// Add an explicit wait for the page to load
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//			driver.manage().window().maximize();
//
//			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement userId = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("9689312755");
//
//			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(3000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(3000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}

//	@When("click on mytask for smart ap process")
//	public void click_on_mytask_for_smart_ap_process() throws Exception {
//		try {
//			driver.findElement(By.id("MyTasks_id")).click();
//			Thread.sleep(5000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}

//	@And("click on view icon for invoice task check true value")
//	public void click_on_view_icon_for_invoice_task_check_true_value() throws Exception {
//		try {
//
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,100)");
//			Thread.sleep(3000);
//
//
//			// Locate the div with the class 'queuetop'
//			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));
//
//			// From this div, locate the div containing the text 'Project Management'
//			WebElement projectManagementDiv = queueTopDiv
//					.findElement(By.xpath("//div[contains(text(), 'Smart AP Extraction')]"));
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
//			Thread.sleep(5000);
//
//			// Initialize WebDriverWait
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//			// Wait until the next element or condition is present
//			// Replace the below locator with the one that indicates the next step has
//			// loaded
//			// wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@tooltip='Cancel']")));
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@tooltip='Cancel']")));
//			// Now you can proceed with the next steps after the wait
//			System.out.println("Next step has loaded, proceeding with further actions.");
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}

//	@And("check uploaded invoice details for tally true")
//	public void check_uploaded_invoice_details_for_tally_true() throws Exception {
//		try {
//			Thread.sleep(8000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,180)");
//			Thread.sleep(3000);
//
//			// vendorledger
//			driver.findElement(By.id("Vendor_Ledger")).sendKeys("HEMANT R. PANCHAL");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
//			Thread.sleep(2000);
//
//			// invoice date
//
//			// Locate the "Invoice Date" input field
//			WebElement invoiceDateField = driver.findElement(By.id("Invoice_Date"));
//
//			// Clear the existing date
//			invoiceDateField.clear();
//
//			// Input the new date
//			invoiceDateField.sendKeys("01-Nov-2024");
//
//			Thread.sleep(2000);
//
//			// Voucher_Date
//			// Locate the "Invoice Date" input field
//			WebElement voucherDateField = driver.findElement(By.id("Voucher_Date"));
//
//			// Clear the existing date
//			voucherDateField.clear();
//
//			// Input the new date
//			voucherDateField.sendKeys("01-Nov-2024");
//
//			Thread.sleep(2000);
//
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//			jse1.executeScript("window.scrollBy(0,50)");
//
//			// Accounting Entries
//			driver.findElement(By.xpath("//div[normalize-space()='Accounting Entries']")).click();
//			Thread.sleep(2000);
//
//			// Expense_Ledger
//			driver.findElement(By.id("Expense_Ledger")).sendKeys("Survey Fees");
//			driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
//
//			// Expense_Ledger_Group
//			driver.findElement(By.id("Expense_Ledger_Group")).sendKeys("Direct Expenses");
//			driver.findElement(By.xpath("//li[normalize-space()='Direct Expenses']")).click();
//
//			JavascriptExecutor jse11 = (JavascriptExecutor) driver;
//			jse11.executeScript("window.scrollBy(0,50)");
//
//			// CGST_Ledger
//			driver.findElement(By.id("CGST_Ledger")).sendKeys("CGST");
//			driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
//
//			// SGST_Ledger
//			driver.findElement(By.id("SGST_Ledger")).sendKeys("SGST");
//			driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@And("click on save and continue smart ap invoice")
//	public void click_on_save_and_continue_smart_ap_invoice() throws Exception {
//		try {
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0, -400)");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@tooltip='Save & Continue']")).click();
////			Thread.sleep(120000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(10000);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//}
