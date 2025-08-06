package StepDefinition;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import junit.framework.Assert;

@SuppressWarnings("deprecation")
public class copilotTest {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public copilotTest() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login for copilot questioning")
	public void login_for_copilot_questioning() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

//		
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on copilot button")
	public void click_on_copilot_button() {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("select collabpro from copilot questionning")
	public void select_collabpro_from_copilot_questionning() {

		try {
			driver.findElement(By.xpath("//button[normalize-space()='Collab Pro']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("type your collabpro question")
	public void type_your_collabpro_question() {

		try {
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("Display all tasks");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	// @SuppressWarnings("deprecation")
	@And("check answer got")
	public void check_answer_got() throws Exception {
		try {
			// Locate the table element using XPath or CSS Selector
			WebElement table = driver.findElement(By.xpath("//div[@class='table-div']//table"));

			// Get all the rows in the table
			List<WebElement> rows = table.findElements(By.tagName("tr"));

			// Limit the number of rows to print (max 5 or total available)
			int maxRowsToPrint = Math.min(5, rows.size());

			// Iterate over limited number of rows and print their columns
			for (int i = 0; i < maxRowsToPrint; i++) {
				List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));

				for (int j = 0; j < cols.size(); j++) {
					String cellText = cols.get(j).getText();
					System.out.println("Row " + i + " Column " + j + ": " + cellText);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Given("login for copilot inprogress task")
	public void login_for_copilot_inprogress_task() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on copilot button for inprogress task")
	public void click_on_copilot_button_for_inprogress_task() {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("select collabpro from copilot for inprogress task")
	public void select_collabpro_from_copilot_for_inprogress_task() {

		try {
			driver.findElement(By.xpath("//button[normalize-space()='Collab Pro']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("type your collabpro question display inprogress task")
	public void type_your_collabpro_question_display_inprogress_task() {
		try {
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("Display inprogress tasks");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("check answer got for inprogress task")
	public void check_answer_got_for_inprogress_task() throws Exception {

		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("document.querySelector('#myId').scrollTop=270");
			Thread.sleep(2000);

			// Locate the table element using XPath or CSS Selector
			WebElement table = driver.findElement(By.xpath("//div[@class='table-div']//table"));

			// Get all the rows in the table
			List<WebElement> rows = table.findElements(By.tagName("tr"));

			// Iterate over each row and column to extract and verify data
			for (int i = 0; i < rows.size(); i++) {
				List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));

				for (int j = 0; j < cols.size(); j++) {
					String cellText = cols.get(j).getText();
					System.out.println("Row " + i + " Column " + j + ": " + cellText);

					// Example: Verify the data in a specific cell
					// if (i == 1 && j == 2) { // Replace with the correct row and column index
					// Assert.assertEquals(cellText, "End");
				}
			}
			// }

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// check deepa completed task
	@Given("Deepa login for copilot completed task")
	public void Deepa_login_for_copilot_completed_task() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on copilot button for completed task")
	public void click_on_copilot_button_for_completed_task() throws InterruptedException {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("select collabpro from copilot for completed task task")
	public void select_collabpro_from_copilot_for_completed_task_task() throws InterruptedException {

		try {
			driver.findElement(By.xpath("//button[normalize-space()='Collab Pro']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("type your collabpro question display Deepa completed task")
	public void type_your_collabpro_question_display_Deepa_completed_task() {
		try {
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("Display completed task");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("check answer got for Deepa completed task")
	public void check_answer_got_for_Deepa_completed_task() throws Exception {

		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("document.querySelector('#myId').scrollTop=270");
			Thread.sleep(2000);

			// Locate the table element using XPath or CSS Selector
			WebElement table = driver.findElement(By.xpath("//div[@class='table-div']//table"));

			// Get all the rows in the table
			List<WebElement> rows = table.findElements(By.tagName("tr"));

			// Iterate over each row and column to extract and verify data
			for (int i = 0; i < rows.size(); i++) {
				List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));

				for (int j = 0; j < cols.size(); j++) {
					String cellText = cols.get(j).getText();
					System.out.println("Row " + i + " Column " + j + ": " + cellText);

					// Example: Verify the data in a specific cell
					// if (i == 1 && j == 2) { // Replace with the correct row and column index
					// Assert.assertEquals(cellText, "End");
				}
			}
			// }

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// handbook questioning
	@Given("login for handbook questioning")
	public void login_for_handbook_questioning() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9841133623");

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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on copilot for handbook questionning")
	public void click_on_copilot_for_handbook_questionning() {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("select handbook from copilot questionning")
	public void select_handbook_from_copilot_questionning() {

		try {
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("type your handbook question")
	public void type_your_handbook_question() {
		try {
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the lunch time of Newest company?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(25000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("check answer got for handbook")
	public void check_answer_got_for_handbook() throws Exception {

		try {
			// Locate the paragraph element containing the time range
			WebElement paragraph = driver.findElement(By.xpath(
					"//div[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '12 pm to 1 pm')]"));

			// Extract the text from the located element
			String paragraphText = paragraph.getText().trim();
			System.out.println("Extracted text: " + paragraphText);

			// Define the expected substring (convert to lowercase for case-insensitive
			// comparison)
			String expectedSubstring = "12 pm to 1 pm";

			// ✅ Convert both strings to lowercase for comparison
			Assert.assertTrue(paragraphText.toLowerCase().contains(expectedSubstring.toLowerCase()));

			System.out.println("✅ Test Passed: Paragraph contains expected text.");
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Test Failed: Exception occurred - " + e.getMessage());
			throw e;
		}

	}

	// handbook second que
	@Given("login for handbook second questioning")
	public void login_for_handbook_second_questioning() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9841133623");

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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on copilot for handbook second questionning")
	public void click_on_copilot_for_handbook_second_questionning() {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("select handbook from copilot second questionning")
	public void select_handbook_from_copilot_second_questionning() {

		try {
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("type your handbook second question")
	public void type_your_handbook_second_question() {
		try {
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is famous in Veer village?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(25000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("check answer got for handbook second que")
	public void check_answer_got_for_handbook_second_que() throws Exception {
		try {
			// Find a paragraph or div that contains "Kalbhairav Temple" (case-insensitive)
			WebElement paragraph = driver.findElement(By.xpath(
					"//*[self::p or self::div][contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'kalbhairav temple')]"));

			// Extract and print the text
			String paragraphText = paragraph.getText().trim();
			System.out.println("Extracted text: " + paragraphText);

			// Define the expected keyword (convert to lowercase)
			String expectedKeyword = "kalbhairav temple";

			// ✅ Case-Insensitive Verification
			Assert.assertTrue("Test Failed: 'Kalbhairav Temple' not found!",
					paragraphText.toLowerCase().contains(expectedKeyword));

			System.out.println("✅ Test Passed: 'Kalbhairav Temple' is present.");
		} catch (NoSuchElementException e) {
			System.err.println("❌ Element Not Found: 'Kalbhairav Temple' was not found on the page.");
			Assert.fail("Test Failed: Unable to locate element.");
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Test Failed: Exception occurred - " + e.getMessage());
			throw e;
		}

	}

}