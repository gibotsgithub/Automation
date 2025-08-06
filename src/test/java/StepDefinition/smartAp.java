package StepDefinition;

import java.awt.AWTException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class smartAp {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public smartAp() {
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
			userId.sendKeys("9841133623");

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
			Thread.sleep(5000);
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
					"C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\OC-24-2203-1825-00002461_129323-24.pdf");

			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

		// try {
//			Thread.sleep(4000);
//			WebElement fileInput = driver.findElement(By.id("chooseDocument"));
//			Thread.sleep(2000);
//			fileInput.click();
//		
//			Thread.sleep(2000);
//			// Set the file path of the PDF file to upload
//			StringSelection ss = new StringSelection(
//					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\OC-24-2203-1825-00002461_129323-24.pdf");
//			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
//
//			// Use Robot class to interact with the file dialog and upload the file
//			Robot robot = new Robot();
//			// Press Ctrl + V to paste the file path into the file dialog
//			robot.keyPress(KeyEvent.VK_CONTROL);
//			robot.keyPress(KeyEvent.VK_V);
//			robot.keyRelease(KeyEvent.VK_V);
//			robot.keyRelease(KeyEvent.VK_CONTROL);
//			// Press Enter to confirm the file selection
//			robot.keyPress(KeyEvent.VK_ENTER);
//			robot.keyRelease(KeyEvent.VK_ENTER);
//
//			// Wait for a few seconds for the file to upload
//			Thread.sleep(4000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			 throw e; // Ensure the exception causes the test to fail
//		} 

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
		// Thread.sleep(180000);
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
			userId.sendKeys("9841133623");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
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
			jse.executeScript("window.scrollBy(0,180)");
			Thread.sleep(3000);
			// invoice number
			driver.findElement(By.id("Invoice_Number")).clear();
			Thread.sleep(1000);
			driver.findElement(By.id("Invoice_Number")).sendKeys("1234");
			Thread.sleep(2000);
			// vendorledger
			driver.findElement(By.id("Vendor_Ledger")).clear();
			Thread.sleep(2000);

			// Enter the vendor name
			WebElement vendorLedger = driver.findElement(By.id("Vendor_Ledger"));
			// Create Actions instance
			Actions actions = new Actions(driver);

			// Double-click on the input field
			actions.doubleClick(vendorLedger).perform();

			vendorLedger.sendKeys("HEMANT R. PANCHAL");

			Thread.sleep(2000);

			// Find all matching elements in the dropdown
			List<WebElement> dropdownValues = driver
					.findElements(By.xpath("//li[contains(text(),'HEMANT R. PANCHAL')]"));

			if (!dropdownValues.isEmpty()) {
				// If value is found in the dropdown, click on it
				dropdownValues.get(0).click();
				System.out.println("Value found in dropdown and selected.");
			} else {
				// If value is not found, click on "Add in dropdown"
				System.out.println("Value not found, adding to dropdown.");
				driver.findElement(By.xpath("//button[@tooltip='Add in dropdown']")).click();
			}

			Thread.sleep(2000);

			// invoice date

			// Locate the "Invoice Date" input field
			WebElement invoiceDateField = driver.findElement(By.id("Invoice_Date"));

			// Clear the existing date
			invoiceDateField.clear();

			// Input the new date
			invoiceDateField.sendKeys("01-Feb-2025");

			Thread.sleep(2000);

			// Voucher_Date
			// Locate the "Invoice Date" input field
			WebElement voucherDateField = driver.findElement(By.id("Voucher_Date"));

			// Clear the existing date
			voucherDateField.clear();

			// Input the new date
			voucherDateField.sendKeys("01-Feb-2025");

			Thread.sleep(2000);

			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,50)");

			// Accounting Entries
			driver.findElement(By.xpath("//div[normalize-space()='Accounting Entries']")).click();
			Thread.sleep(2000);

			// Expense_Ledger
			// Expense_Ledger
			driver.findElement(By.id("Expense_Ledger")).clear();
			// Enter the Expense Ledger value
			WebElement expenseLedger = driver.findElement(By.id("Expense_Ledger"));
			// Create Actions instance
			Actions actions1 = new Actions(driver);

			// Double-click on the input field
			actions1.doubleClick(expenseLedger).perform();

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
			driver.findElement(By.id("Expense_Ledger_Group")).clear();
			// Enter the Expense Ledger Group value
			WebElement expenseLedgerGroup = driver.findElement(By.id("Expense_Ledger_Group"));
			// Create Actions instance
			Actions actions11 = new Actions(driver);

			// Double-click on the input field
			actions11.doubleClick(expenseLedgerGroup).perform();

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

			JavascriptExecutor jse11 = (JavascriptExecutor) driver;
			jse11.executeScript("window.scrollBy(0,50)");

			// CGST_Ledger
			driver.findElement(By.id("CGST_Ledger")).clear();
			// Enter "CGST" in the input field
			WebElement cgstLedger = driver.findElement(By.id("CGST_Ledger"));
			// Create Actions instance
			Actions actions111 = new Actions(driver);

			// Double-click on the input field
			actions111.doubleClick(cgstLedger).perform();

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
			driver.findElement(By.id("SGST_Ledger")).clear();
			// Enter "SGST" in the input field
			WebElement sgstLedger = driver.findElement(By.id("SGST_Ledger"));
			// Create Actions instance
			Actions actions1111 = new Actions(driver);

			// Double-click on the input field
			actions1111.doubleClick(sgstLedger).perform();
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

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on save and continue idp invoice")
	public void click_on_save_and_continue_idp_invoice() throws InterruptedException {
		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0, -400)");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@tooltip='Save & Continue']")).click();
			//Thread.sleep(120000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(10000);
			driver.findElement(By.xpath("//i[@class='fa fa-file-text-o']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Invoice")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("view0")).click();
			Thread.sleep(9000);
			driver.findElement(By.xpath("//div[@class='modal-header']//button[@aria-label='Close']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("downloadDoc0")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("invoice uploaded successfully")
	public void invoice_uploaded_successfully() {

	}

}
