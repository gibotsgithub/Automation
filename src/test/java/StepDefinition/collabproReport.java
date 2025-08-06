package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.junit.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class collabproReport {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public collabproReport() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login subscribers account and check report count")
	public void login_subscribers_account_and_check_report_count() throws Exception {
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

//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(8000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click collabpro report")
	public void click_collabpro_report() {
		try {
			driver.findElement(By.id("CollabProi")).click();
			Thread.sleep(5000);
			driver.findElement(
					By.xpath("//div[@class='refresh-last-updated']//i[@class='fa fa-refresh fa-lg refreshTime']"))
					.click();

			Thread.sleep(30000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

//	@Then("check count")
//	public void check_count() {
//		
//        List<WebElement> h1Elements = driver.findElements(By.xpath("//h1"));
//
//       
//        int index = 1;
//        for (WebElement h1 : h1Elements) {
//            String count = h1.getText().trim();
//            System.out.println("Count " + index + ": " + count);
//            index++;
//        }
//	}

	@Then("check count")
	public void check_count() {
		List<WebElement> h1Elements = driver.findElements(By.xpath("//h1"));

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

	@Given("login and download report")
	public void login_and_download_report() throws Exception {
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

//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(8000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("download the report")
	public void download_the_report() {
		try {
			driver.findElement(By.id("CollabProi")).click();
			Thread.sleep(5000);
			driver.findElement(
					By.xpath("//div[@class='refresh-last-updated']//i[@class='fa fa-refresh fa-lg refreshTime']"))
					.click();
			Thread.sleep(5000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/app-reports-dashboard/div/div[2]/div/div/div[1]/div[2]/div/div[2]/a/i"))
					.click();
			Thread.sleep(5000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/app-reports-dashboard/div/div[2]/div/div/div[1]/div[2]/div/div[4]/a/i"))
					.click();
			Thread.sleep(5000);
			driver.findElement(By.id("getStatus")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Given("login and check Pending Tasks Report Details-MyTeam data details")
	public void login_and_check_Pending_Tasks_Report_DetailsMyTeam_data_details() throws Exception {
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
				closeIcons.get(0).click();
			}

//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(8000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify the data details")
	public void verify_the_data_details() {
		try {
			driver.findElement(By.id("CollabProi")).click();
			Thread.sleep(5000);
			driver.findElement(
					By.xpath("//div[@class='refresh-last-updated']//i[@class='fa fa-refresh fa-lg refreshTime']"))
					.click();
			Thread.sleep(5000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/app-reports-dashboard/div/div[2]/div/div/div[1]/div[2]/div/div[2]/a/i"))
					.click();

			Thread.sleep(5000);

			// verify data
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// table element
			WebElement table = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/app-reports-dashboard/div/div[2]/div/div/div[2]/div[2]/table-chart")));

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
					.anyMatch(td -> td.getText().contains("new project-01"));

			Assert.assertTrue("Data verification FAILED! Expected data not found in the table.", isDataPresent);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Given("login subscribers account and check report count updated")
	public void login_subscribers_account_and_check_report_count_updated() throws Exception {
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
			Thread.sleep(2000);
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

	@When("click collabpro report to check update count")
	public void click_collabpro_report_to_check_update_count() {
		try {
			driver.findElement(By.id("CollabProi")).click();
			Thread.sleep(10000);
			driver.findElement(
					By.xpath("//div[@class='refresh-last-updated']//i[@class='fa fa-refresh fa-lg refreshTime']"))
					.click();

			Thread.sleep(30000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("check count update")
	public void check_count_update() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Step 1: Capture Initial Count
		int initialCount = getTaskCount();
		System.out.println("Initial Task Count: " + initialCount);
		Thread.sleep(5000);
		// Step 2: Add a New Task (Modify this according to your application)
		addNewTask();

		Thread.sleep(1000);
		driver.findElement(By.id("Home_id")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("CollabProi")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[2]/div/a/i"))
				.click();
		Thread.sleep(20000);
		driver.findElement(By.xpath(
				"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[1]/ul/li[2]/div/a/i"))
				.click();

		Thread.sleep(20000);

		// Step 3: Wait for the page to reflect changes
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("(//h1)[2]"),
				String.valueOf(initialCount + 1)));

		// Step 4: Capture Updated Count
		int updatedCount = getTaskCount();
		System.out.println("Updated Task Count: " + updatedCount);

		// Step 5: Verify that the count increased by 1
		Assert.assertEquals("Task count did not increase as expected!", initialCount + 1, updatedCount);
	}

// Method to fetch the task count from the page
	public int getTaskCount() {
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
	public void addNewTask() throws Exception {

		try {
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Collab-Pro")).click();
			Thread.sleep(5000);
			// PRODUCTS
			// Step 1: Click the dropdown to activate the input field
			WebElement dropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
			dropdown.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement inputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			inputBox.sendKeys("Product1");
			inputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// TASK
			driver.findElement(By.id("Task1")).sendKeys("Task 1@#@# project managmnet");
			Thread.sleep(2000);

			// Task Description
			driver.findElement(By.id("Task Description")).sendKeys("This is&*%^ task description");
			Thread.sleep(2000);

			// dept
			// Step 1: Click the dropdown to activate the input field
			WebElement dropdown1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")));
			dropdown1.click();

			// Step 2: Type "IT" and press ENTER
			WebElement inputBox1 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			inputBox1.sendKeys("IT");
			inputBox1.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// project
			// Step 1: Click the dropdown to activate the input field
			WebElement dropdown11 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")));
			dropdown11.click();

			// Step 2: Type "new project-01" and press ENTER
			WebElement inputBox11 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input")));
			inputBox11.sendKeys("new project-01");
			// Small wait to allow options to load
			Thread.sleep(1000);

			try {
				// Try clicking the existing matching option
				WebElement matchingOption = wait.until(ExpectedConditions.elementToBeClickable(
						By.xpath("//div[@role='option']//span[normalize-space(text())='new project-01']")));
				matchingOption.click();
			} catch (Exception e) {
				// If not found, click the Add option
				WebElement addNewOption = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addNewOption.click();
			}

			// STATUS
			// Step 1: Click the dropdown to activate the input field
			WebElement dropdown111 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")));
			dropdown111.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement inputBox111 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			inputBox111.sendKeys("Status1");
			inputBox111.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// START DATE
			driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[1]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[normalize-space()='1']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();

			// priority
			// Step 1: Click the dropdown to activate the input field
			WebElement prioritydropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[5]")));
			prioritydropdown.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement priorityinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[5]//input")));
			priorityinputBox.sendKeys("High");
			priorityinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// END DATE
			driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
			Thread.sleep(2000);
//						driver.findElement(By.xpath("//div[normalize-space()='28']")).click();
//						Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);

			// assign to
			// Step 1: Click the dropdown to activate the input field
			WebElement assigntodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[6]")));
			assigntodropdown.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement assigntoinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[6]//input")));
			assigntoinputBox.sendKeys("Atul Bankar");
			assigntoinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// reviewer
			// Step 1: Click the dropdown to activate the input field
			WebElement reviwertodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[7]")));
			reviwertodropdown.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[7]//input")));
			reviwerinputBox.sendKeys("Deepa");
			reviwerinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			try {
				JavascriptExecutor jse = (JavascriptExecutor) driver;
				jse.executeScript("window.scrollBy(0,200)");
				Thread.sleep(2000);
				driver.findElement(By.id("proceedcp_id")).click();
				Thread.sleep(20000);
			} catch (InterruptedException e) {

				e.printStackTrace();
				throw e;
			}

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

}
