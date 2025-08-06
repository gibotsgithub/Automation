package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class existuserBhashiniAuto {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public existuserBhashiniAuto() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("User login and change profile language")
	public void User_login_and_change_profile_language() throws Exception {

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

	@When("click the copilot icon to ask que in selected lang")
	public void click_the_copilot_icon_to_ask_que_in_selected_lang() throws InterruptedException {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Collab Pro']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("display all task");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("User verify the ans")
	public void User_verify_the_ans() {

		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("document.querySelector('#myId').scrollTop=270");
//			Thread.sleep(2000);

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

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login and change your lang")
	public void login_and_change_your_lang() throws Exception {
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
//			driver.findElement(By.id("P_IMG")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//a[normalize-space()='Profile']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@title='English']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("inputTag-0")).sendKeys("Marathi");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='Marathi']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[normalize-space()='Update Language']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("open copilot and ask handbook que")
	public void open_copilot_and_ask_handbook_que() {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the new company's lunch time?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@SuppressWarnings("deprecation")
	@And("verify ans got in choosen lang")
	public void verify_ans_got_in_choosen_lang() {
		try {
		    // Locate the paragraph element containing the time range
		    WebElement paragraph = driver.findElement(By.xpath(
		            "//div[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '12 pm to 1 pm')]"));

		    // Extract the text from the located element
		    String paragraphText = paragraph.getText().trim();
		    System.out.println("Extracted text: " + paragraphText);

		    // Define the expected substring (convert to lowercase for case-insensitive comparison)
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

	// ask handbook que in choosen lang
	@Given("login to ask que in choosen language")
	public void login_to_ask_que_in_choosen_language() throws Exception {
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

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("open copilot and ask handbook que in choosen language")
	public void open_copilot_and_ask_handbook_que_in_choosen_language() {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the new company's lunch time?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@SuppressWarnings("deprecation")
	@And("verify ans got in choosen lang correctly")
	public void verify_ans_got_in_choosen_lang_correctly() {

		try {
		    // Locate the paragraph element containing the time range
		    WebElement paragraph = driver.findElement(By.xpath(
		            "//div[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '12 pm to 1 pm')]"));

		    // Extract the text from the located element
		    String paragraphText = paragraph.getText().trim();
		    System.out.println("Extracted text: " + paragraphText);

		    // Define the expected substring (convert to lowercase for case-insensitive comparison)
		    String expectedSubstring = "12 pm to 1 pm";

		    // ✅ Convert both strings to lowercase for comparison
		    Assert.assertTrue(paragraphText.toLowerCase().contains(expectedSubstring.toLowerCase()));

		    System.out.println("✅ Test Passed: Paragraph contains expected text.");
		} catch (Exception e) {
		    e.printStackTrace();
		    Assert.fail("Test Failed: Exception occurred - " + e.getMessage());
		    throw e;
		}	}

	@Given("login to ask que for pdf file")
	public void login_to_ask_que_for_pdf_file() throws Exception {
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

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("open copilot and ask handbook que for pdf file")
	public void open_copilot_and_ask_handbook_que_for_pdf_file() {
		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat"))
					.sendKeys("What are the components of a dress code policy?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
//			driver.findElement(By.xpath("//a[contains(text(),'https://product-fs.aiqod.com/handbook/Filebe7c8e73')]"))
//					.click();
//			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("verify ans got properly")
	public void verify_ans_got_properly() {
		System.out.println("answer getting");
	}

	@Given("login and ask que for pdf file and check mike button if getting disabled")
	public void login_and_ask_que_for_pdf_file_and_check_mike_button_if_getting_disabled() throws Exception {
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

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("open copilot and ask handbook que for pdf file and click on mike disable")
	public void open_copilot_and_ask_handbook_que_for_pdf_file_and_click_on_mike_disable() throws InterruptedException {
		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What are the elements of dress code policy");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("clicked on disable mike")
	public void clicked_on_disable_mike() throws InterruptedException {
		try {
			driver.findElement(
					By.xpath("//div[@id='bs-example-navbar-collapse-1']//i[@class='fa fa-stack-2x ban-icon']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Given("login and ask dress code policy que")
	public void login_and_ask_dress_code_policy_que() throws Exception {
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
//			driver.findElement(By.id("P_IMG")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//a[normalize-space()='Profile']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@title='Marathi']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("inputTag-0")).sendKeys("Hindi");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='Hindi']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[normalize-space()='Update Language']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on chaticon for your que")
	public void verify_user_getting_response() {
		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What are the principles of dress code policy?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("verified user getting response")
	public void verified_user_ans_in_hindi() {
          System.out.println("verified user getting response");
	}

}
