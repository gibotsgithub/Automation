package StepDefinition;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//import dev.failsafe.internal.util.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

@SuppressWarnings("deprecation")

public class BhashiniProduction {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public BhashiniProduction() {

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
			userId.sendKeys("9689312755");
			Thread.sleep(2000);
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
			driver.findElement(By.id("P_IMG")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[normalize-space()='Profile']")).click();
			Thread.sleep(2000);

			WebElement dropdownBtn = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[contains(@class,'custom-picker-languages')]")));
			dropdownBtn.click();
			Thread.sleep(2000);

			WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputTag-0")));
			input.sendKeys("Marathi");
			Thread.sleep(2000);

			WebElement marathiOption = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Marathi']")));
			marathiOption.click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[normalize-space()='Update Language']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click the copilot icon to ask que in selected lang")
	public void click_the_copilot_icon_to_ask_que_in_selected_lang() throws InterruptedException {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(4000);
			driver.findElement(By.xpath("//button[normalize-space()='Collab Pro']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("सर्व कार्य प्रदर्शित करा");
			Thread.sleep(3000);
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
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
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
			userId.sendKeys("9604258894");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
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
			driver.findElement(By.id("P_IMG")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[normalize-space()='Profile']")).click();
			Thread.sleep(2000);
			WebElement dropdownBtn = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[contains(@class,'custom-picker-languages')]")));
			dropdownBtn.click();
			Thread.sleep(2000);

			WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputTag-0")));
			input.sendKeys("Marathi");
			Thread.sleep(2000);

			WebElement marathiOption = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Marathi']")));
			marathiOption.click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[normalize-space()='Update Language']")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("open copilot and ask handbook que")
	public void open_copilot_and_ask_handbook_que() {

		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(4000);
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("नवीन कंपनीची लंच टाइम किती आहे?");
			Thread.sleep(3000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("verify ans got in choosen lang")
	public void verify_ans_got_in_choosen_lang() {
		try {
			// ✅ Find element with Marathi or English numbers
			WebElement paragraph = driver
					.findElement(By.xpath("//div[contains(translate(text(), '१२३४५६७८९०', '1234567890'), '12 ते 1')]"));

			// ✅ Extract and normalize text
			String paragraphText = paragraph.getText().trim();
			System.out.println("Extracted text: " + paragraphText);

			// ✅ Normalize extracted text (convert Marathi numbers to English)
			String extractedNormalized = paragraphText.replaceAll("१२", "12").replaceAll("१", "1");

			String expectedSubstring = "12 ते 1";

			// ✅ Assertion: Check if extracted text contains expected text
			Assert.assertTrue(extractedNormalized.contains(expectedSubstring));

			System.out.println("✅ Test Passed: Paragraph contains expected text.");

		} catch (Exception e) {
			e.printStackTrace();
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
			userId.sendKeys("9604258894");

			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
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
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("नवीन कंपनीची लंच टाइम किती आहे?");
			Thread.sleep(3000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("verify ans got in choosen lang correctly")
	public void verify_ans_got_in_choosen_lang_correctly() {
		try {
//			System.out.println(driver.getPageSource());

			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//		    WebElement replyElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.xpath("//li[contains(@class, 'other-msg')]//p[contains(text(),'ते')]")
//		    ));
			List<WebElement> elements = driver.findElements(By.xpath("//*[contains(text(),'ते')]"));
			WebElement lastOccurrence = elements.get(elements.size() - 1);
			String extractedText = lastOccurrence.getText();
			System.out.println("Extracted reply: " + extractedText);

			// String replyText = replyElement.getText().trim();
//		    System.out.println("Extracted chatbot reply: " + extractedText);

			// Validate if reply is not empty
			Assert.assertTrue("Chatbot reply is empty!", !extractedText.isEmpty());

			// Optional: Normalize numbers if needed
			String normalizedText = extractedText.replaceAll("०", "0").replaceAll("१", "1").replaceAll("२", "2")
					.replaceAll("३", "3").replaceAll("४", "4").replaceAll("५", "5").replaceAll("६", "6")
					.replaceAll("७", "7").replaceAll("८", "8").replaceAll("९", "9");

			System.out.println("Normalized reply text: " + normalizedText);

			// Validate expected phrase or number or pattern present
			String expectedSubstring = "12 ते 1";
			Assert.assertTrue("Expected phrase not found in reply!", normalizedText.contains(expectedSubstring));

			System.out.println("✅ Test Passed: Correct answer received in chosen language.");

		} catch (Exception e) {
			System.err.println("❌ Test Failed: " + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to ask que for pdf file")
	public void login_to_ask_que_for_pdf_file() throws Exception {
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
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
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
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("ड्रेस कोड धोरणाचे घटक काय आहेत?");
			Thread.sleep(3000);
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
		try {
//			// ✅ Find element with Marathi or English numbers
//			WebElement paragraph = driver.findElement(By.xpath("//li[contains(@class, 'other-msg')]//p[contains(text(),'ड्रेस कोड')]"));
			List<WebElement> elements = driver.findElements(By.xpath("//*[contains(text(),'पोशाख')]"));
			WebElement lastOccurrence = elements.get(elements.size() - 1);
			String extractedText = lastOccurrence.getText();
			System.out.println("Extracted reply: " + extractedText);
			// ✅ Extract text from the element
//			String paragraphText = paragraph.getText().trim();
//			System.out.println("Extracted text: " + extractedText);

			// ✅ Expected text (Common phrase)
			String expectedSubstring = "पोशाख";

			// ✅ Assertion to check if the paragraph contains expected text
			Assert.assertTrue(extractedText.contains(expectedSubstring));

			System.out.println("✅ Test Passed: Paragraph contains expected text.");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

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
			userId.sendKeys("9604258894");

			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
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
			Thread.sleep(3000);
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

	@Given("login and change language to hindi")
	public void login_and_change_language_to_hindi() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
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
			driver.findElement(By.id("P_IMG")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[normalize-space()='Profile']")).click();
			Thread.sleep(2000);
			WebElement dropdownBtn = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[contains(@class,'custom-picker-languages')]")));
			dropdownBtn.click();
			Thread.sleep(2000);

			WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputTag-0")));
			input.sendKeys("Hindi");
			Thread.sleep(2000);

			WebElement hindiOption = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Hindi']")));
			hindiOption.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Update Language']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on chaticon and ask que in Hindi")
	public void click_on_chaticon_and_ask_que_in_Hindi() {
		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='handbook']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("ड्रेस कोड नीति के तत्व क्या हैं?");
			Thread.sleep(3000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("verify user ans in hindi")
	public void verify_user_ans_in_hindi() {
		try {
			// ✅ Find element containing 'ड्रेस कोड'
			// WebElement paragraph =
			// driver.findElement(By.xpath("//*[contains(text(),'ड्रेस कोड')]"));
			List<WebElement> elements = driver.findElements(By.xpath("//*[contains(text(),'ड्रेस कोड')]"));
			WebElement lastOccurrence = elements.get(elements.size() - 1);
			String extractedText = lastOccurrence.getText();
			System.out.println("Extracted reply: " + extractedText);

// //li[contains(@class, 'other-msg')]//p[contains(text(),'ड्रेस कोड')]
			// ✅ Extract text from the element
			// String paragraphText = paragraph.getText().trim();
			// System.out.println("Extracted text: " + extractedText);

			// ✅ Expected text (Common phrase)
			String expectedSubstring = "ड्रेस कोड";

			// ✅ Assertion to check if the paragraph contains expected text
			Assert.assertTrue(extractedText.contains(expectedSubstring));

			System.out.println("✅ Test Passed: Paragraph contains expected text.");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

}
