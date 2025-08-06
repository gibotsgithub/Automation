package StepDefinition;

import java.time.Duration;
import java.util.List;
import java.util.Properties;
import javax.mail.BodyPart;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.MimeMultipart;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

//import static org.junit.Assert.assertTrue; // Import JUnit assertion

@SuppressWarnings("deprecation")

public class HandbookTest {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public HandbookTest() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("home page")
	public void home_page() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);

			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click the copilot icon")
	public void click_the_copilot_icon() throws InterruptedException {
		try {
			driver.findElement(By.id("chatIcon")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("welcom message is displayed")
	public void welcom_message_is_displayed() {
		System.out.println("welcom message is displayed");
		// driver.quit();

	}

	@Given("Click on Handbook FAQ")
	public void click_on_handbook_faq() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);

			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"fav-sub-process-Handbook (FAQ)\"]/img")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Create que and Ans and proceed")
	public void create_que_and_ans_and_proceed() throws InterruptedException {
		// ================== CATEGORY DROPDOWN ==================
		try {
			Thread.sleep(2000); // Let page settle

			// Click on the dropdown
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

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
			} catch (Exception e) {
				// Option not found, click on "Add" or similar fallback button
				WebElement addNewOption = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addNewOption.click();
			}

			Thread.sleep(1000);

			// ================== SUBCATEGORY DROPDOWN ==================

			// Click subcategory dropdown
			WebElement subCatDropdown = driver.findElement(By.xpath("//*[@id='SubCategory']/ng-select/div/div/div[2]"));
			subCatDropdown.click();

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
			} catch (Exception e) {
				// Click on Add New option if subcategory doesn't exist
				WebElement addSubCat = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addSubCat.click();
			}

			driver.findElement(By.id("Question")).sendKeys("What is the lunch time of Newest company?");
			Thread.sleep(1000);
			driver.findElement(By.id("Answer")).sendKeys("12 Pm to 1 Pm");
			Thread.sleep(1000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(30000);

			Thread.sleep(1000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("Created que and Ans successfully")
	public void created_que_and_ans_successfully() {
		System.out.println("Created que and Anssuccessfully");
		// driver.quit();

	}

	@Given("click on handbook copiolot")
	public void click_on_handbook_copiolot() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");
			Thread.sleep(2000);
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
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,150)");
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//div[@id='fav-process-Employee Handbook']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("user is able to access handbook easilyvthrough Co-pilot")
	public void user_is_able_to_access_handbook() {
		System.out.println("user is able to access handbook using co-pilot");
		// driver.quit();

	}

	@Given("Ask your que")
	public void ask_your_que() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");
			Thread.sleep(2000);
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
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);

//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,150)");
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//div[@id='fav-process-Employee Handbook']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the lunch time of Newest company?");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("user entered question successfully")
	public void user_entered_question_successfully() {
		System.out.println("user entered question successfully");
		// driver.quit();

	}

	@Given("verify that send button is working in copiolot")
	public void send_button() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");
			Thread.sleep(2000);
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
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);

//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,150)");
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//div[@id='fav-process-Employee Handbook']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the lunch time of Newest company?");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on submit button")
	public void click_on_submit_button() throws InterruptedException {
		try {
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Close the browser
			// driver.quit();
		}

	}

	@Then("submit button clicked successfully")
	public void submit_button_clicked_successfully() {
		System.out.println("submit button clicked successfully");
		// driver.quit();

	}

	@Given("login to get answer")
	public void login_to_answer() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			Thread.sleep(2000);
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
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,150)");
		Thread.sleep(2000);
		driver.findElement(
				By.xpath("//div[@id='fav-process-Employee Handbook']//div//a[@class='tile tile-padding default']"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the lunch time of company?");
		Thread.sleep(2000);
		driver.findElement(By.id("btn-chat")).click();
		Thread.sleep(20000);
	}

	@And("scroll copilot")
	public void scroll_copilot() throws InterruptedException {
		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("document.querySelector('#myId').scrollTop=270");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@And("get the ans string")
	public void get_the_ans_string() {
		try {
			// ✅ XPath that normalizes case (handles PM, Pm, pm, etc.)
			WebElement paragraph = driver.findElement(By.xpath(
					"//div[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '12 pm to 1 pm')]"));

			// ✅ Extract and normalize text
			String paragraphText = paragraph.getText().trim();
			System.out.println("Extracted text: " + paragraphText);

			// ✅ Convert extracted text to lowercase to avoid case mismatches
			String extractedLower = paragraphText.toLowerCase();
			String expectedSubstring = "12 pm to 1 pm";

			// ✅ Assertion: Check if extracted text contains expected text
			// (case-insensitive)
			Assert.assertTrue(extractedLower.contains(expectedSubstring));

			System.out.println("✅ Test Passed: Paragraph contains expected text.");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("got correct ans")
	public void got_correct_ans() throws InterruptedException {
		System.out.println("successfully done with this step");
		Thread.sleep(2000);
		// driver.quit();
		// driver.quit();
	}

	@Given("login to type a question")
	public void login_to_type_a_question() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.get("https://product.aiqod.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9689312755");
			Thread.sleep(2000);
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
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("type a question")
	public void type_a_question() throws InterruptedException {
		try {
			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,150)");
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//div[@id='fav-process-Employee Handbook']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the lunch time of Newest company?");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("clear a question")
	public void clear_a_question() {
		try {
			// Find the input field where you want to simulate pressing the backspace key
			WebElement inputField = driver.findElement(By.id("btn-input-smart-chat"));

			// Simulate pressing the backspace key
			for (int i = 1; i <= 20; i++) {
				inputField.sendKeys(Keys.BACK_SPACE);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("typed question cleared successfully")
	public void typed_question_cleared_successfully() {
		System.out.println("typed question cleared successfully");
		// driver.quit();

	}

	@Given("click on home")
	public void click_on_home() throws InterruptedException {
		try {
			Thread.sleep(2000);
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
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on Hnabook upload button")
	public void click_on_hnabook_upload_button() throws InterruptedException {
		try {
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("fill catagory and subcatagory")
	public void fill_catagory_and_subcatagory() throws InterruptedException {
		try {
			// categary_dropdown
			Thread.sleep(2000);
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Type in the input
			WebElement searchInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			searchInput.sendKeys("cat");
			Thread.sleep(1000); // Wait for dropdown options to load

			try {
				// Try selecting the existing option
				WebElement existingOption = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(), 'cat')]")));
				existingOption.click();
				Thread.sleep(1000);
			} catch (Exception e) {
				// If the project does not exist, add a new one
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
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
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
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on choose file button")
	public void click_on_choose_file_button() throws Exception {

		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Dress-CodePolicy_v1.1 (2).pdf");

			Thread.sleep(4000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@And("click on upload button")
	public void click_on_upload_button() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(60000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@Then("File uploaded successfully")
	public void file_uploaded_successfully() throws InterruptedException {

		try {
//			System.out.println("Verifying file upload success");
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			// XPath for the element indicating the task has been assigned
//			WebElement successMessage = wait.until(ExpectedConditions
//					.visibilityOfElementLocated(By.xpath("//h1[normalize-space()='The task has been assigned']")));
//			assertTrue("The task has been assigned", successMessage.isDisplayed());
			System.out.println("File uploaded successfully");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login to gmail account")
	public void login_to_gmail_account() throws InterruptedException {
		Thread.sleep(120000);
		String host = "imap.gmail.com";
		String id = "automationtest647@gmail.com"; // Replace with your email
		String pass = "zwwn yiql mlvg blll"; // Replace with your password

		Properties properties = new Properties();
		properties.put("mail.imap.ssl.enable", "true"); // Enable SSL
		properties.put("mail.imap.host", host);
		properties.put("mail.imap.port", "993"); // Use port 993 for SSL
		properties.put("mail.imap.ssl.trust", "*"); // <--- Add this
		try {
			// Email session setup
			Session emailSession = Session.getInstance(properties);
			Store store = emailSession.getStore("imap");
			store.connect(id, pass);

			// Open the inbox folder
			Folder emailFolder = store.getFolder("INBOX");
			emailFolder.open(Folder.READ_ONLY);

			// Fetch all messages
			Message[] messages = emailFolder.getMessages();
			System.out.println("Total Messages: " + messages.length);

			// Loop through the emails to search for a matching subject
			boolean found = false;
			for (Message message : messages) {
				if (message.getSubject() != null && message.getSubject().toLowerCase()
						.contains("file's upload report from handbook process".toLowerCase())) {
					System.out.println("Found Message with Subject: " + message.getSubject());

					// Extract the body content
					String content = getTextFromMessage(message);
					System.out.println("Body: " + content);

					// Check if the body contains the required text
					if (content.contains("Dress-CodePolicy_v1.1_2.pdf")) {
						String extractedText = "Dress-CodePolicy_v1.1_2.pdf";
						System.out.println("Extracted text: " + extractedText);
						found = true;
						break; // Exit the loop after finding the message
					} else {
						System.out.println("The required text is not found in the email body.");
					}
				}
			}

			if (!found) {
				System.out.println("No matching message with the required subject or text found.");
			}

			// Close folder and store
			emailFolder.close(false);
			store.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Function to extract the content of the email (either plain text or HTML)
	private static String getTextFromMessage(Message message) throws Exception {
		if (message.isMimeType("text/plain")) {
			return message.getContent().toString(); // For plain text
		} else if (message.isMimeType("multipart/*")) {
			MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
			return getTextFromMimeMultipart(mimeMultipart); // For multipart messages
		} else if (message.isMimeType("text/html")) {
			return message.getContent().toString(); // For HTML content
		}
		return ""; // If not plain text, HTML, or multipart
	}

	// Function to handle multipart messages and extract the content (HTML or plain
	// text)
	private static String getTextFromMimeMultipart(MimeMultipart mimeMultipart) throws Exception {
		StringBuilder result = new StringBuilder();
		int count = mimeMultipart.getCount();

		for (int i = 0; i < count; i++) {
			BodyPart bodyPart = mimeMultipart.getBodyPart(i);
			if (bodyPart.isMimeType("text/plain")) {
				result.append(bodyPart.getContent()); // Append plain text content
			} else if (bodyPart.isMimeType("text/html")) {
				result.append(bodyPart.getContent()); // Append HTML content for further parsing
			} else if (bodyPart.getContent() instanceof MimeMultipart) {
				result.append(getTextFromMimeMultipart((MimeMultipart) bodyPart.getContent())); // Recursively get
																								// content from inner
																								// multipart
			}
		}
		return result.toString();
	}

	@Then("uploaded file is present in inbox")
	public void uploaded_file() {
		System.out.println("uploaded file is present in inbox");

	}

	@Given("click on doc")
	public void click_on_doc() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(3000);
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
			Thread.sleep(3000);

//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,450)");
			driver.findElement(By.xpath("//div[@title='Documents']")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on handbk drpdwn")
	public void click_on_handbk_drpdwn() throws InterruptedException {
		try {
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//body//app-root//app-filter-search//button[2]")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("name")).click();
			Thread.sleep(5000);
//			driver.findElement(By.id("SelectDoc")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("searchElement")).sendKeys("Dress-CodePolicy_v1.1_2.pdf");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class='input-group-btn']//button[@type='submit']")).click();
			Thread.sleep(10000);
			// Assertion to verify the file presence
			boolean isFilePresent = driver
					.findElements(By.xpath("//td[contains(text(),'Dress-CodePolicy_v1.1_2.pdf')]")).size() > 0;
			Assert.assertTrue(isFilePresent);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on view button")
	public void click_on_view_button() throws InterruptedException {
		try {
			driver.findElement(By.id("view0")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("file viwed successfully")
	public void file_viwed_successfully() {
		System.out.println("file viwed successfully");
		// driver.quit();

	}

	@Given("login to ask a dress code que")
	public void dress_code_que() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			// driver.findElement(By.id("Home_id")).click();
			Thread.sleep(8000);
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

	@When("type a que")
	public void type_a_que() throws InterruptedException {
		try {
			driver.findElement(
					By.xpath("//div[@id='fav-process-Employee Handbook']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//span[contains(text(),'<')])[1]")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What are the elements of Dress code policy");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("submit a que")
	public void submit_a_que() throws InterruptedException {
		try {
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(10000);
			// Capture the response from ChatGenie
			WebElement chatResponse = driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-handbook/div/div[2]/div/app-chat-window/div/div/div/div/div[2]/ul[5]/li/div[2]/div"));
			String responseText = chatResponse.getText().toLowerCase(); // Convert to lowercase for case-insensitive
																		// matching

			// Define keywords to validate in the response
			String[] expectedKeywords = { "business attire", "appropriate", "professionalism", "clean", "shorts",
					"sportswear", "revealing", "derogatory", "judgment", "dress code" };

			// Check if at least some of the expected keywords are present
			boolean isValidResponse = false;
			for (String keyword : expectedKeywords) {
				if (responseText.contains(keyword)) {
					isValidResponse = true;
					break; // If at least one keyword is found, consider response valid
				}
			}

			// Assertion to verify the response contains relevant information
			Assert.assertTrue(isValidResponse);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("got the ans related to dress code policy")
	public void got_the_ans_related_to_dress_code_policy() {
		System.out.println("got the ans related to dress code policy");
		// driver.quit();
	}

	@Given("login to download file")
	public void login_to_download_file() throws InterruptedException {
		try {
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
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,450)");
			driver.findElement(By.xpath("//div[@title='Documents']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(4000);
			driver.findElement(By.id("downloadDoc0")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("file downloaded successfully")
	public void file_downloaded_successfully() {
		System.out.println("file downloaded successfully");
		// driver.quit();
	}

	@Given("click the document")
	public void click_the_document() throws InterruptedException {
		try {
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
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,450)");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//div[@title='Documents']")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click the handbook dropdown")
	public void click_the_handbook_dropdown() throws InterruptedException {
		try {
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(4000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on delete button")
	public void click_on_delete_button() throws InterruptedException {
		try {
			driver.findElement(By.id("delete0")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("file deleted successfully")
	public void file_deleted_successfully() {
		System.out.println("file deleted successfully");
		// driver.quit();

	}

	// word file upload
	@Given("click home to upload word file")
	public void click_home_to_upload_word_file() throws InterruptedException {
		try {

			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(1000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(1000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on Handbook upload button")
	public void click_on_Handbook_upload_button() throws InterruptedException {
		try {
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("fill catagory and subcatagory to upload word file")
	public void fill_catagory_and_subcatagory_to_upload_word_file() throws InterruptedException {
		try {
			// categary_dropdown
			Thread.sleep(2000);
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Type in the input
			WebElement searchInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			searchInput.sendKeys("cat");
			Thread.sleep(1000); // Wait for dropdown options to load

			try {
				// Try selecting the existing option
				WebElement existingOption = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(), 'cat')]")));
				existingOption.click();
				Thread.sleep(1000);
			} catch (Exception e) {
				// If the project does not exist, add a new one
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
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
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
				Thread.sleep(1000);
			} catch (Exception e1) {
				// If the project does not exist, add a new one
				// Click on Add New option if subcategory doesn't exist
				WebElement addSubCat = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addSubCat.click();
				Thread.sleep(1000);
			}

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click choose file button")
	public void click_choose_file_button() throws Exception {
//		 try {
//	            Thread.sleep(4000);
//	            WebElement fileInput = driver.findElement(By.id("chooseDocument"));
//	            Thread.sleep(2000);
//	            fileInput.click();
//	            Thread.sleep(2000);
//
//	            // Call the AutoIt executable to handle the file upload dialog
//	            Runtime.getRuntime().exec("C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\fileUpload.exe");
//
//	            Thread.sleep(4000);
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	            throw e; // Ensure the exception causes the test to fail
//	        }
//		

//				try {
//			Thread.sleep(4000);
//			WebElement fileInput = driver.findElement(By.id("chooseDocument"));
//			Thread.sleep(2000);
//			fileInput.click();
//			Thread.sleep(2000);
//
//			// Set the file path to the clipboard
//			//C:\Users\User\eclipse-workspace\Aiqodautomationdemo\src\test\resources\Dress-CodePolicy_v1.1 (2).pdf
//			String filePath = "C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Dress-CodePolicy_v1.1 (2).pdf";
//			StringSelection ss = new StringSelection(filePath);
//			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
//
//			// Use Robot class to paste the file path and press Enter
//			Robot robot = new Robot();
//			robot.keyPress(KeyEvent.VK_CONTROL);
//			robot.keyPress(KeyEvent.VK_V);
//			robot.keyRelease(KeyEvent.VK_V);
//			robot.keyRelease(KeyEvent.VK_CONTROL);
//			robot.keyPress(KeyEvent.VK_ENTER);
//			robot.keyRelease(KeyEvent.VK_ENTER);
//
//			Thread.sleep(4000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			 throw e; // Ensure the exception causes the test to fail
//		}

		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);
			Thread.sleep(2000);
			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\FIL_Stock_Market_1.docx");

			Thread.sleep(4000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@And("click upload button")
	public void click_upload_button() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(40000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@Then("File uploaded")
	public void file_uploaded() throws InterruptedException {

		try {
//			System.out.println("Verifying file upload success");
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			// XPath for the element indicating the task has been assigned
//			WebElement successMessage = wait.until(ExpectedConditions
//					.visibilityOfElementLocated(By.xpath("//h1[normalize-space()='The task has been assigned']")));
//			assertTrue("The task has been assigned", successMessage.isDisplayed());
			System.out.println("File uploaded successfully");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// cancel button check
	@Given("login and check cancel button during file upload")
	public void login_and_check_cancel_button_during_file_upload() throws InterruptedException {
		try {

			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(1000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on Handbook upload button to check cancel button")
	public void click_on_Handbook_upload_button_to_check_cancel_button() throws InterruptedException {
		try {

			Thread.sleep(2000);
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("fill catagory and subcatagory to upload file for cancel button check")
	public void fill_catagory_and_subcatagory_to_upload__file_to_check_cancel_button() throws InterruptedException {
		try {
			// categary_dropdown
			Thread.sleep(2000);
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Type in the input
			WebElement searchInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			searchInput.sendKeys("cat");
			Thread.sleep(1000); // Wait for dropdown options to load

			try {
				// Try selecting the existing option
				WebElement existingOption = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(), 'cat')]")));
				existingOption.click();
				Thread.sleep(1000);
			} catch (Exception e) {
				// If the project does not exist, add a new one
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
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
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
				Thread.sleep(1000);
			} catch (Exception e1) {
				// If the project does not exist, add a new one
				// Click on Add New option if subcategory doesn't exist
				WebElement addSubCat = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addSubCat.click();
				Thread.sleep(1000);
			}

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click choose file button to check cancel button")
	public void click_choose_file_button_to_check_cancel_button() throws Exception {

		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);
			Thread.sleep(2000);
			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\FIL_Stock_Market_1.docx");

			Thread.sleep(4000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("verify cancel button clicked")
	public void verify_cancel_button_clicked() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("cancelDocument")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// mltiupload files
	@Given("login to check multiupload file")
	public void login_to_check_multiupload_file() throws InterruptedException {
		try {

			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(1000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on Handbook upload button to check multiupload file")
	public void click_on_Handbook_upload_button_to_check_multiupload_file() throws InterruptedException {
		try {

			Thread.sleep(2000);
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("fill catagory and subcatagory to check multiupload file")
	public void fill_catagory_and_subcatagory_to_check_multiupload_file() throws InterruptedException {
		try {
			// categary_dropdown
			Thread.sleep(2000);
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Type in the input
			WebElement searchInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			searchInput.sendKeys("cat");
			Thread.sleep(1000); // Wait for dropdown options to load

			try {
				// Try selecting the existing option
				WebElement existingOption = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(), 'cat')]")));
				existingOption.click();
				Thread.sleep(1000);
			} catch (Exception e) {
				// If the project does not exist, add a new one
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
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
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
				Thread.sleep(1000);
			} catch (Exception e1) {
				// If the project does not exist, add a new one
				// Click on Add New option if subcategory doesn't exist
				WebElement addSubCat = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addSubCat.click();
				Thread.sleep(1000);
			}

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click choose file button to multiupload file")
	public void click_choose_file_button_to_multiupload_file() throws Exception {

		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, make file input visible if hidden
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Multiple file paths separated by \n
			String filesToUpload = "C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Free_Test_Data_100KB_PDF.pdf\n"
					+ "C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\350KB.pdf";

			fileInput.sendKeys(filesToUpload);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("verify multiupload files can be done")
	public void verify_multiupload_files_can_be_done() throws InterruptedException {
		try {
			Thread.sleep(10000);
			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(60000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// lockfilecheck
	@Given("login to check locked file upload")
	public void login_to_check_locked_file_upload() throws InterruptedException {
		try {

			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9604258894");
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
			Thread.sleep(1000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on Handbook upload button to check locked file upload")
	public void click_on_Handbook_upload_button_to_check_locked_file_upload() throws InterruptedException {
		try {

			Thread.sleep(2000);
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("fill catagory and subcatagory to check locked file upload")
	public void fill_catagory_and_subcatagory_to_check_locked_file_upload() throws InterruptedException {
		try {
			// categary_dropdown
			Thread.sleep(2000);
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Type in the input
			WebElement searchInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			searchInput.sendKeys("cat");
			Thread.sleep(1000); // Wait for dropdown options to load

			try {
				// Try selecting the existing option
				WebElement existingOption = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(), 'cat')]")));
				existingOption.click();
				Thread.sleep(1000);
			} catch (Exception e) {
				// If the project does not exist, add a new one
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
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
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
				Thread.sleep(1000);
			} catch (Exception e1) {
				// If the project does not exist, add a new one
				// Click on Add New option if subcategory doesn't exist
				WebElement addSubCat = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addSubCat.click();
				Thread.sleep(1000);
			}

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click choose file button to locked file upload")
	public void click_choose_file_button_to_locked_file_upload() throws Exception {

		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\locked_pdf_200KB_PDF_protected.pdf");

			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}
	}

	@Then("verify locked file upload can be done")
	public void verify_locked_file_upload_can_be_done() throws InterruptedException {
		try {
			Thread.sleep(10000);
			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(10000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(180000);
			driver.findElement(By.id("DMS_id")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("General")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("searchElement")).sendKeys("locked");
			Thread.sleep(5000);
//			driver.findElement(By.xpath("//button[@class='btn btn-default ng-star-inserted']")).click();
//			Thread.sleep(5000);
			driver.findElement(By.id("view0")).click();
			Thread.sleep(10000);
			// Wait and switch to iframe containing PDF viewer (inspect the iframe tag and
			// update src/id if needed)
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.tagName("iframe"))); // or
																									// By.id("pdfFrameId")

			// Enter the password
			driver.findElement(By.id("password")).sendKeys("test123");
			Thread.sleep(2000);

			// Click the OK button using XPath
			driver.findElement(
					By.xpath("//dialog[@id='passwordDialog']//div[@class='buttonRow']//button[normalize-space()='OK']"))
					.click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

}
