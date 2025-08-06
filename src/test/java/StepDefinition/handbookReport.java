package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.junit.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class handbookReport {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public handbookReport() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login subscribers account and check handbook report count")
	public void login_subscribers_account_and_check_handbook_report_count() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");

			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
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

	@When("click handbook report")
	public void click_handbook_report() {
		try {
			driver.findElement(By.id("Employee Handbooki")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
					.click();

			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("check count handbook")
	public void check_count() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Step 1: Capture Initial Count
		int initialCount = getTaskCount1();
		System.out.println("Initial Task Count: " + initialCount);

		// Step 2: Add a New Task (Modify this according to your application)
		addNewTask1();

		driver.findElement(By.id("Home_id")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("Employee Handbooki")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
				.click();

		Thread.sleep(5000);

		// Step 3: Wait for the page to reflect changes
		wait.until(
				ExpectedConditions.textToBePresentInElementLocated(By.xpath("//h1"), String.valueOf(initialCount + 1)));

		// Step 4: Capture Updated Count
		int updatedCount = getTaskCount1();
		System.out.println("Updated Task Count: " + updatedCount);

		// Step 5: Verify that the count increased by 1
		Assert.assertEquals("Task count did not increase as expected!", initialCount + 1, updatedCount);
	}

// Method to fetch the task count from the page
	public int getTaskCount1() {
		List<WebElement> h1Elements = driver.findElements(By.xpath("//h1"));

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
	public void addNewTask1() throws Exception {

		try {
			driver.findElement(By.xpath("//img[@title='Handbook (FAQ)']")).click();
			// categary_dropdown
			Thread.sleep(2000);
			// Click on the dropdown
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			Thread.sleep(1000);
			// Type in the input
			WebElement searchInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			searchInput.sendKeys("cat");
			Thread.sleep(1000);

			try {
				// Try selecting the existing option
				WebElement existingOption = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(), 'cat')]")));
				existingOption.click();
				Thread.sleep(1000);
			} catch (Exception e) {
				WebElement addNewOption = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addNewOption.click();
				Thread.sleep(1000);
			}

			// subcat_dropdown
			Thread.sleep(1000);
			WebElement subCatDropdown = driver.findElement(By.xpath("//*[@id='SubCategory']/ng-select/div/div/div[2]"));
			subCatDropdown.click();
			Thread.sleep(1000);
			// Enter subcategory value
			WebElement subCatInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			String subCatValue = "subCat";
			subCatInput.sendKeys(subCatValue);
			Thread.sleep(1000);
			try {
				// Try to select existing subcategory
				WebElement subCatOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//div[@role='option']//span[contains(text(), 'subCat')]")));
				subCatOption.click();
			} catch (Exception e1) {
				// Click on Add New option if subcategory doesn't exist
				WebElement addSubCat = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addSubCat.click();
			}
			driver.findElement(By.id("Question")).sendKeys("DeepaQue1");
			Thread.sleep(2000);
			driver.findElement(By.id("Answer")).sendKeys("DeepaAns1");
			Thread.sleep(2000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// Verify report count update for handbook file upload
	@Given("login and check handbook report count update after file upload")
	public void login_and_check_handbook_report_count_update_after_file_upload() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");

			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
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

	@When("click handbook report to check file upload update count")
	public void click_handbook_report_n_chk_updt_file_cnt() {
		try {
			driver.findElement(By.id("Employee Handbooki")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
					.click();

			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("check count handbook pdf file upload")
	public void check_count_handbook_pdf_file_upload() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Step 1: Capture Initial Count
		int initialCount = getTaskCount2();
		System.out.println("Initial Task Count: " + initialCount);

		// Step 2: Add a New Task (Modify this according to your application)
		addNewTask2();

		driver.findElement(By.id("Home_id")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("Employee Handbooki")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
				.click();

		Thread.sleep(10000);

		// Step 3: Wait for the page to reflect changes
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("(//h1)[2]"),
				String.valueOf(initialCount + 1)));

		// Step 4: Capture Updated Count
		int updatedCount = getTaskCount2();
		System.out.println("Updated Task Count: " + updatedCount);

		// Step 5: Verify that the count increased by 1
		Assert.assertEquals("Task count did not increase as expected!", initialCount + 1, updatedCount);
	}

// Method to fetch the task count from the page
	public int getTaskCount2() {
		List<WebElement> h1Elements = driver.findElements(By.xpath("(//h1)[2]"));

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
	public void addNewTask2() throws Exception {

		try {
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
		
			Thread.sleep(1000);
			// categary_dropdown
			Thread.sleep(2000);
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();
			Thread.sleep(1000);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement searchInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			searchInput.sendKeys("cat");
			Thread.sleep(1000);

			try {
				// Try selecting the existing option
				WebElement existingOption = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(), 'cat')]")));
				existingOption.click();
			} catch (Exception e) {
				// Option not found, click on "Add" or similar fallback button
				WebElement addNewOption = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addNewOption.click();
			}

			// subcat_dropdown
			Thread.sleep(1000);
			WebElement subCatDropdown = driver.findElement(By.xpath("//*[@id='SubCategory']/ng-select/div/div/div[2]"));
			subCatDropdown.click();
			Thread.sleep(1000);
			
			WebElement subCatInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			String subCatValue = "subCat";
			subCatInput.sendKeys(subCatValue);
			Thread.sleep(1000);
			try {
				// Try to select existing subcategory
				WebElement subCatOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//div[@role='option']//span[contains(text(), 'subCat')]")));
				subCatOption.click();
				Thread.sleep(1000);
			} catch (Exception e1) {
				// Click on Add New option if subcategory doesn't exist
				WebElement addSubCat = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addSubCat.click();
				Thread.sleep(1000);
			}

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
			try {
				Thread.sleep(4000);
				WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
				Thread.sleep(2000);

				// Optionally, use JavaScript to make the hidden file input element visible
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].style.display='block';", fileInput);

				// Set the file path directly to the file input element
				fileInput.sendKeys(
						"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\260KB.pdf");

				Thread.sleep(4000);

				driver.findElement(By.id("uploadDocument")).click();
				Thread.sleep(60000);
			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// check reduced count when file delete
	@Given("login and check handbook report if file delete")
	public void login_and_check_handbook_report_if_file_delete() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");

			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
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

	@When("click handbook report to check reduced count")
	public void click_handbook_report_to_check_reduced_count() {
		try {
			driver.findElement(By.id("Employee Handbooki")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
					.click();

			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("check  reducedcount handbook pdf delete")
	public void check_reducedcount_handbook_pdf_delete() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Step 1: Capture Initial Count
		int initialCount = getTaskCount3();
		System.out.println("Initial Task Count: " + initialCount);

		// Step 2: Add a New Task (Modify this according to your application)
		deleteFile();

		driver.findElement(By.id("Home_id")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("Employee Handbooki")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[3]/div/a/i"))
				.click();

		Thread.sleep(10000);

		// Step 3: Wait for the page to reflect changes
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("(//h1)[2]"),
				String.valueOf(initialCount - 1)));

		// Step 4: Capture Updated Count
		int updatedCount = getTaskCount3();
		System.out.println("Updated Task Count: " + updatedCount);

		// Step 5: Verify that the count increased by 1
		Assert.assertEquals("Task count did not reduce as expected!", initialCount - 1, updatedCount);
	}

// Method to fetch the task count from the page
	public int getTaskCount3() {
		List<WebElement> h1Elements = driver.findElements(By.xpath("(//h1)[2]"));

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
	public void deleteFile() throws Exception {

		try {
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("DMS_id")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("delete0")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(60000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login and download handbook report")
	public void login_and_download_handbook_report() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");

			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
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

	@When("download the handbook report")
	public void download_the_handbook_report() {
		try {
			driver.findElement(By.id("Employee Handbooki")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//i[@class='icon fa fa-refresh font-size']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/app-reports-dashboard/div/div[1]/div/div/div[1]/div[2]/div/div[4]/a/i"))
					.click();
			Thread.sleep(5000);
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/app-reports-dashboard/div/div[2]/div/div/div[1]/div[2]/div/div[4]/a/i"))
//					.click();
//			Thread.sleep(2000);
			driver.findElement(By.id("getStatus")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

	}

}
