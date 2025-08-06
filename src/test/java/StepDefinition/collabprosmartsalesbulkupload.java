package StepDefinition;

import static org.junit.Assert.assertEquals;

import java.time.Duration;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class collabprosmartsalesbulkupload {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public collabprosmartsalesbulkupload() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	// BULKUPLOAD

	@Given("login for bulk upload template download")
	public void login_for_bulk_upload_template_download() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
//			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//
//			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 900;", scrollableDiv);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on download sheet")
	public void click_on_download_sheet() throws InterruptedException {
		driver.findElement(By.xpath("//div[@id='fav-process-Collab Pro']//span[@title='Bulk Upload']")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//span[normalize-space()='Download Template']")).click();
		Thread.sleep(2000);
	}

	@Given("login for bulk upload csv file")
	public void login_for_bulk_upload_csv_file() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
//			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//
//			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 900;", scrollableDiv);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on upload feeled sheet")
	public void click_on_upload_feeled_sheet() {
		try {
			driver.findElement(By.xpath("//div[@id='fav-process-Collab Pro']//span[@title='Bulk Upload']")).click();
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//button[@class='mat-focus-indicator mat-raised-button mat-button-base mat-accent']"))
					.click();
			Thread.sleep(2000);
			// file upload
			try {
				Thread.sleep(4000);
				WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
				Thread.sleep(2000);

				// Optionally, use JavaScript to make the hidden file input element visible
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].style.display='block';", fileInput);

				// Set the file path directly to the file input element
				fileInput.sendKeys(
						"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\template (3).xlsx");

				Thread.sleep(4000);

				driver.findElement(By.xpath("//span[normalize-space()='Upload']")).click();
				Thread.sleep(30000);
			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}
		} catch (InterruptedException e) {

		}
	}

	@Given("login to check uploaded file")
	public void login_to_check_uploaded_file() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
//			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//
//			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 900;", scrollableDiv);
			driver.findElement(By.xpath("//div[@id='fav-process-Collab Pro']//span[@title='Bulk Upload']")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("check uploaded bulk file")
	public void check_uploaded_bulk_file() throws InterruptedException {
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-bulkupload/div/div/div[2]/mat-form-field[2]/div"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[normalize-space()='Completed']")).click();
		Thread.sleep(2000);
		// Locate the table cell containing "Collab Pro"
		WebElement taskCell = driver.findElement(By.xpath("//table//td[contains(text(), 'Collab Pro')]"));

		// Get the text and assert it contains "Collab Pro"
		String actualTaskName = taskCell.getText();
		Assert.assertTrue(actualTaskName.contains("Collab Pro"));
	}

	@Given("login to check uploaded file task in my task")
	public void login_to_check_uploaded_file_task_in_my_task() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(8000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("check uploaded bulk file task in my task")
	public void check_uploaded_bulk_file_task_in_my_task() throws InterruptedException {

		try {

			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Collab Pro')]"));

			// Navigate to the sibling div with the class 'tableScrollOnly'
			WebElement tableScrollOnlyDiv = projectManagementDiv
					.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));

			// Locate the table within this div
			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));

			// Locate the tbody, tr, td, div, and then the label
			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));

			// Click the label
			label.click();
			Thread.sleep(8000);

			// change reviewer level
			driver.findElement(
					By.xpath("//app-dropdown-select-new[@id='Status']//div[contains(@class,'ng-select-container')]"))
					.click();
			Thread.sleep(2000);
			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			reviwerinputBox.sendKeys("End");
			reviwerinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(1000);

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Given("login to check empty template upload fail")
	public void login_to_check_empty_template_upload_should_fail() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
//			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//
//			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 900;", scrollableDiv);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("empty template should be failed to upload")
	public void empty_template_shold_be_failed_to_upload() {
		try {
			driver.findElement(By.xpath("//div[@id='fav-process-Collab Pro']//span[@title='Bulk Upload']")).click();
			Thread.sleep(10000);
			driver.findElement(
					By.xpath("//button[@class='mat-focus-indicator mat-raised-button mat-button-base mat-accent']"))
					.click();
			Thread.sleep(2000);
			// file upload
			try {
				Thread.sleep(4000);
				WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
				Thread.sleep(2000);

				// Optionally, use JavaScript to make the hidden file input element visible
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].style.display='block';", fileInput);

				// Set the file path directly to the file input element
				fileInput.sendKeys(
						"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\emptytemplate.xlsx");

				Thread.sleep(4000);

				driver.findElement(By.xpath("//span[normalize-space()='Upload']")).click();
				// Thread.sleep(30000);
			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}
		} catch (InterruptedException e) {

		}

	}

	@Given("login to check invalid excel sheet name template upload fail")
	public void login_to_check_invalid_excel_sheet_name_template_upload_fail() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
//			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//
//			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 900;", scrollableDiv);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("invalid sheet name template should be failed to upload")
	public void invalid_sheet_name_template_should_be_failed_to_upload() {
		try {
			driver.findElement(By.xpath("//div[@id='fav-process-Collab Pro']//span[@title='Bulk Upload']")).click();
			Thread.sleep(10000);
			driver.findElement(
					By.xpath("//button[@class='mat-focus-indicator mat-raised-button mat-button-base mat-accent']"))
					.click();
			Thread.sleep(2000);
			// file upload
			try {
				Thread.sleep(4000);
				WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
				Thread.sleep(2000);

				// Optionally, use JavaScript to make the hidden file input element visible
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].style.display='block';", fileInput);

				// Set the file path directly to the file input element
				fileInput.sendKeys(
						"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\23323445trgfg@#$!@.xlsx");

				Thread.sleep(4000);

				driver.findElement(By.xpath("//span[normalize-space()='Upload']")).click();
				// Thread.sleep(30000);
			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}
		} catch (InterruptedException e) {

		}

	}

	@Given("login n check number of successfull n failed rows")
	public void login_n_check_number_of_successfull_n_failed_rows() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
//			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//
//			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 900;", scrollableDiv);
			driver.findElement(By.xpath("//div[@id='fav-process-Collab Pro']//span[@title='Bulk Upload']")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Verify number of successfull n failed rows")
	public void Verify_number_of_successfull_n_failed_rows() throws InterruptedException {
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-bulkupload/div/div/div[2]/mat-form-field[2]/div"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[normalize-space()='Completed']")).click();
		Thread.sleep(2000);
		try {
			// Find all rows in the table (excluding header)
			List<WebElement> rows = driver.findElements(By.xpath("//table//tbody/tr"));

			System.out.println("Total Upload Rows Found: " + rows.size());

			for (int i = 1; i <= rows.size(); i++) {
				String taskName = driver.findElement(By.xpath("//table//tbody/tr[" + i + "]/td[1]")).getText();
				String itemsInserted = driver.findElement(By.xpath("//table//tbody/tr[" + i + "]/td[5]")).getText();
				String itemsFailed = driver.findElement(By.xpath("//table//tbody/tr[" + i + "]/td[6]")).getText();

				System.out.println("Row " + i + " ➜ Task: " + taskName + " | Inserted: " + itemsInserted + " | Failed: "
						+ itemsFailed);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// SMARTSALES_BULKUPLOAD

	@Given("login for bulk upload template download smart sales")
	public void login_for_bulk_upload_template_download_smart_sales() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//					driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			
			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			jse.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 500;", scrollableDiv);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on download sheet smart sales")
	public void click_on_download_sheet_smart_sales() throws InterruptedException {
		driver.findElement(By.xpath("(//span[@title='Bulk Upload'])[2]")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//span[normalize-space()='Download Template']")).click();
		Thread.sleep(2000);
	}

	@Given("login for bulk upload csv file smart sales")
	public void login_for_bulk_upload_csv_file_smart_sales() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//					driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;

			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 60;", scrollableDiv);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on upload feeled sheet smart sales")
	public void click_on_upload_feeled_sheet_smart_sales() {
		try {
			driver.findElement(By.xpath("(//span[@title='Bulk Upload'])[2]")).click();
			Thread.sleep(10000);

			driver.findElement(
					By.xpath("//button[@class='mat-focus-indicator mat-raised-button mat-button-base mat-accent']"))
					.click();
			Thread.sleep(2000);
			// file upload
			try {
				Thread.sleep(4000);
				WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
				Thread.sleep(2000);

				// Optionally, use JavaScript to make the hidden file input element visible
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].style.display='block';", fileInput);

				// Set the file path directly to the file input element
				fileInput.sendKeys(
						"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\template (4).xlsx");

				Thread.sleep(4000);

				driver.findElement(By.xpath("//span[normalize-space()='Upload']")).click();
				Thread.sleep(30000);
			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}
		} catch (InterruptedException e) {

		}
	}

	@Given("login to check uploaded file smart sales")
	public void login_to_check_uploaded_file_smart_sales() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(8000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//
//			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 60;", scrollableDiv);
			driver.findElement(By.xpath("(//span[@title='Bulk Upload'])[2]")).click();
			Thread.sleep(10000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("check uploaded bulk file smart sales")
	public void check_uploaded_bulk_file_smart_sales() throws InterruptedException {
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-bulkupload/div/div/div[2]/mat-form-field[2]/div"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[normalize-space()='Completed']")).click();
		Thread.sleep(2000);
		// Locate the table cell containing "Smart Sales"
		WebElement taskCell = driver.findElement(By.xpath("//table//td[contains(text(), 'Smart Sales')]"));

		// Get the text and assert it contains "Smart Sales"
		String actualTaskName = taskCell.getText();
		Assert.assertTrue(actualTaskName.contains("Smart Sales"));
	}

	@Given("login to check uploaded file task in my task smart sales")
	public void login_to_check_uploaded_file_task_in_my_task_smart_sales() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(8000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("check uploaded bulk file task in my task smart sales")
	public void check_uploaded_bulk_file_task_in_my_task_smart_sales() throws InterruptedException {

		try {

			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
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
			Thread.sleep(20000);

			// Get the selected value text
			WebElement selectedOption = driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[1]"));
			String actualText = selectedOption.getText().replace("×", "").trim();
//			String actualText = selectedOption.getText();
			System.out.println("Text Found: " + actualText); 
             assertEquals("Automation", actualText);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Given("login n check number of successfull n failed rows smart sales")
	public void login_n_check_number_of_successfull_n_failed_rows_smart_sales() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//				driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(8000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);
//			WebElement scrollableDiv = driver.findElement(By.xpath("//div[@class='features-scroll']"));
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;

			// Scroll down inside the div by 900 pixels
//			jse1.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 60;", scrollableDiv);
			driver.findElement(By.xpath("(//span[@title='Bulk Upload'])[2]")).click();
			Thread.sleep(10000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Verify number of successfull n failed rows smart sales")
	public void Verify_number_of_successfull_n_failed_rows_smart_sales() throws InterruptedException {
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-bulkupload/div/div/div[2]/mat-form-field[2]/div"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[normalize-space()='Completed']")).click();
		Thread.sleep(2000);
		try {
			// Find all rows in the table (excluding header)
			List<WebElement> rows = driver.findElements(By.xpath("//table//tbody/tr"));

			System.out.println("Total Upload Rows Found: " + rows.size());

			for (int i = 1; i <= rows.size(); i++) {
				String taskName = driver.findElement(By.xpath("//table//tbody/tr[" + i + "]/td[1]")).getText();
				String itemsInserted = driver.findElement(By.xpath("//table//tbody/tr[" + i + "]/td[5]")).getText();
				String itemsFailed = driver.findElement(By.xpath("//table//tbody/tr[" + i + "]/td[6]")).getText();

				System.out.println("Row " + i + " ➜ Task: " + taskName + " | Inserted: " + itemsInserted + " | Failed: "
						+ itemsFailed);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
