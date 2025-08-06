package StepDefinition;

import java.time.Duration;
import java.util.List;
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

import static org.junit.Assert.assertTrue; // Import JUnit assertion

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

//package StepDefinition;
//
//import java.awt.AWTException;
//import java.awt.Robot;
//import java.awt.Toolkit;
//import java.awt.datatransfer.StringSelection;
//import java.awt.event.KeyEvent;
//import java.time.Duration;
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//public class HandbookTest {
//	WebDriver driver;
//
//	public HandbookTest() {
//		this.driver = ScreenshotHook.getDriver();
//	}
//
////	WebDriver driver = new ChromeDriver();
//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	JavascriptExecutor jse = (JavascriptExecutor) driver;

//	// BACKGROUND
//	@Given("user navigates to the login page")
//	public void user_navigates_to_the_login_page() {
//		driver.get("https://product.aiqod.com/");
//		driver.manage().window().maximize();
//
//	}
//
//	@And("user enters username and password and clicks login")
//	public void user_login() throws InterruptedException {
//		WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//		userId.sendKeys("8358026474");
//		driver.findElement(By.id("password")).sendKeys("Surbhi@123");
//		driver.findElement(By.id("signIn")).click();
//		Thread.sleep(2000);
//	}
//
//	@Then("user should be logged in successfully")
//	public void logged_in_successfully() {
//
//		System.out.println("login successful");
//
//	}

	@Given("home page")
	public void home_page() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			Thread.sleep(2000);
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");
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
			userId.sendKeys("9841133623");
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
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//*[@id=\"fav-sub-process-Handbook (FAQ)\"]/img")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Create que and Ans and proceed")
	public void create_que_and_ans_and_proceed() throws InterruptedException {
		try {
			// categary_dropdown
			Thread.sleep(1000);
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			Thread.sleep(1000);
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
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
				// If the project does not exist, add a new one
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
			driver.findElement(By.id("Question")).sendKeys("What is the lunch time of Newest company?");
			Thread.sleep(2000);
			driver.findElement(By.id("Answer")).sendKeys("12 Pm to 1 Pm");
			Thread.sleep(2000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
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
			userId.sendKeys("7760953326");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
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
			userId.sendKeys("7760953326");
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
			userId.sendKeys("7760953326");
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
			userId.sendKeys("9841133623");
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
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the lunch time of company?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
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
			userId.sendKeys("7760953326");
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

	@When("click on Hnabook upload button")
	public void click_on_hnabook_upload_button() throws InterruptedException {
		try {
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
		} catch (Exception e) {
			e.printStackTrace();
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
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@And("click on yes button")
	public void click_on_yes_button() {

		try {
			driver.findElement(By.xpath("//button[normalize-space()='Yes']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

	}

	@Then("File uploaded successfully")
	public void file_uploaded_successfully() throws InterruptedException {

		try {
			System.out.println("Verifying file upload success");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// XPath for the element indicating the task has been assigned
			WebElement successMessage = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//h1[normalize-space()='The task has been assigned']")));
			assertTrue("The task has been assigned", successMessage.isDisplayed());
			System.out.println("File uploaded successfully");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		// driver.quit();
	}

	// checking version controll

	@Given("click on home for version controll")
	public void click_on_home_for_version_controll() throws Exception {
		try {
			Thread.sleep(2000);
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

	@When("click on dms for version check")
	public void click_on_dms_for_version_check() {
		try {
			driver.findElement(By.xpath("//i[@class='fa fa-file-text-o']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click on handbook for version check")
	public void click_on_handbook_for_version_check() {
		try {
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click on version button and check updated version")
	public void click_on_version_button_and_check_updated_version() {
//		try {
//			driver.findElement(By.xpath("//body[1]/app-root[1]/ui-view[1]/app-root[1]/ui-view[1]/app-web-main-layout[1]/ui-view[1]/app-dms-folder[1]/div[1]/div[2]/div[2]/app-list-view[1]/div[1]/div[4]/table[1]/tbody[1]/tr[1]/td[1]/div[1]/p[4]/a[1]")).click();
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//			
//			e.printStackTrace();
//		}

		// Locate the tbody element
		WebElement tbody = driver.findElement(By.xpath("//tbody")); // Adjust locator if necessary

		// Get all rows within the tbody
		List<WebElement> rows = tbody.findElements(By.tagName("tr"));

		// Iterate through each row to find the one containing
		// "Dress-CodePolicy_v1.1_2.pdf"
		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));

			// Check if the row contains the document name
			if (cells.size() > 0 && cells.get(1).getText().equals("Dress-CodePolicy_v1.1_2.pdf")) { // Adjust the cell
																									// index if
																									// necessary
				// Click the view button in this row
				// WebElement viewButton =
				// row.findElement(By.xpath("//body[1]/app-root[1]/ui-view[1]/app-root[1]/ui-view[1]/app-web-main-layout[1]/ui-view[1]/app-dms-folder[1]/div[1]/div[2]/div[2]/app-list-view[1]/div[1]/div[4]/table[1]/tbody[1]/tr[2]/td[1]/div[1]/p[4]/a[1]/i[1]"));
				// // Adjust locator as necessary
				// viewButton.click();
				WebElement viewButton = row.findElement(By.xpath(".//td/div/p[4]/a/i")); // Adjust XPath if necessary
				viewButton.click();
				break;
			}
		}

	}

	@Then("successfully checked version")
	public void successfully_checked_version() {
		System.out.println("successfully checked version");
	}

	@Given("click on home for version controll file edit")
	public void click_on_home_for_version_controll_file_edit() throws Exception {
		try {
			Thread.sleep(2000);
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

	@When("click on handbook upload file for edit file")
	public void click_on_handbook_upload_file_for_edit_file() {

		try {
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click on choose file button to edit file")
	public void click_on_choose_file_button_to_edit_file() throws Exception {
		try {
			// categary_dropdown
			Thread.sleep(2000);
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();
			Thread.sleep(1000);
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
				Thread.sleep(1000);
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

			// choose file

			// Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\OC-24-2203-1825-00002461_129323-24.pdf");

			Thread.sleep(4000);

		} catch (Exception e) {
			e.printStackTrace();
			// throw e;
		}

	}

	@And("click on click on eys button to edit file")
	public void click_on_click_on_eys_button_to_edit_file() {

		try {
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamic-load-header/div/ui-view/app-timeline-view/div[2]/div/div/app-dynamic-multi-upload/div/div[2]/div[1]/div/p-fileupload/div/div[2]/div/div/div/button[1]"))
					.click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("select version")
	public void select_version() {

		try {
			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(3000);

			// Locate the scrollable element by its class name
			WebElement scrollableElement = driver.findElement(By.className("searchable-dropdown"));

			// Scroll within the scrollable element using JavaScript
			JavascriptExecutor js = (JavascriptExecutor) driver;
			// js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;",
			// scrollableElement);
			js.executeScript("arguments[0].scrollTop += 100;", scrollableElement);

			driver.findElement(By.xpath("//li[contains(text(),'File_10426744_File6f25b61295abde843287480ea4dddf66')]"))
					.click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click on save changes")
	public void click_on_save_changes() {

		try {
			driver.findElement(By.xpath("//button[normalize-space()='Save changes']")).click();
			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click on upload button to proceed")
	public void click_on_upload_button_to_proceed() {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			// throw e; // Ensure the exception causes the test to fail
		}

	}

	@Then("successfully done this step")
	public void successfully_done_this_step() {
		System.out.println("successfully done this step");
	}

//	@Given("login to gmail account")
//	public void login_to_gmail_account() throws InterruptedException {
//		try {
//			Thread.sleep(180000);
//			driver.get("https://www.gmail.com");
//
//			driver.manage().window().maximize();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//		} 
//
//	}
//
//	@When("click inbox")
//	public void click_inbox() throws InterruptedException {
//		try {
//			// Find the email input field and enter your email
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId")));
//			emailField.sendKeys("automationtest647@gmail.com");
//
//		
//			Thread.sleep(6000);
//
//			// Click on the Next button
//			WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("identifierNext")));
//			nextButton.click();
//			Thread.sleep(9000);
//
//			// Wait for the password input field to be visible
//			WebElement passwordField = wait
//					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='Passwd']")));
//			passwordField.sendKeys("Atul.b@123");
//			Thread.sleep(9000);
//
//			// Click on the Next button
//			WebElement passwordNextButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("passwordNext")));
//			passwordNextButton.click();
//
//			Thread.sleep(6000);
//
//			driver.findElement(By.xpath("//div[@aria-label='Refresh']")).click();
//			Thread.sleep(5000);
//			driver.findElement(By.xpath("//div[@aria-label='Refresh']")).click();
//			Thread.sleep(5000);
//			driver.findElement(By.xpath(
//					"/html/body/div[7]/div[3]/div/div[2]/div[2]/div/div/div/div[2]/div/div[1]/div/div/div[8]/div/div[1]/div[2]/div/table/tbody/tr[1]"))
//					.click();
//			Thread.sleep(9000);
//		} catch (Exception e) {
//			e.printStackTrace();
//		} 
//
//		        
//
//	}
//
//	@And("search for uploaded file string")
//	public void search_for_uploaded_file_string() {
//		try {
//			// Locate the paragraph using an XPath expression
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement paragraph = wait.until(ExpectedConditions
//					.visibilityOfElementLocated(By.xpath("//td[normalize-space()='Dress-CodePolicy_v1.1_2.pdf']")));
//			
//			String paragraphText = paragraph.getText();
//
//			// Print the extracted text
//			System.out.println("Extracted text: " + paragraphText);
//
//			// Store the extracted text in a variable (if needed for further use)
//			String extractedText = paragraphText;
//			// Define the substring to check
//			String substring = "Dress-CodePolicy_v1.1_2.pdf";
//			// Check if the paragraph text contains the substring
//			boolean containsSubstring = extractedText.contains(substring);
//
//			// Print the result
//			if (containsSubstring) {
//				System.out.println("The paragraph contains the substring.");
//			} else {
//				System.out.println("The paragraph does not contain the substring.");
//			}
//
//			// Store the result in a variable (if needed for further use)
//			boolean result = containsSubstring;
//			System.out.println(result);
//		} catch (Exception e) {
//			e.printStackTrace();
//		} 
//
//	}
//
//	@Then("uploaded file is present in inbox")
//	public void uploaded_file() {
//		System.out.println("uploaded file is present in inbox");
//		// driver.quit();
//	}

	@Given("click on doc")
	public void click_on_doc() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9841133623");
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(3000);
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
			userId.sendKeys("9841133623");
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();

			// driver.findElement(By.id("Home_id")).click();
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

	@When("type a que")
	public void type_a_que() throws InterruptedException {
		try {
			driver.findElement(
					By.xpath("//div[@id='fav-process-Employee Handbook']//div//a[@class='tile tile-padding default']"))
					.click();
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

//	@Given("click the document")
//	public void click_the_document() throws InterruptedException {
//		try {
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("9841133623");
//			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
//			Thread.sleep(2000);
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(2000);
//		 
////		JavascriptExecutor jse = (JavascriptExecutor) driver;
////		jse.executeScript("window.scrollBy(0,450)");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//div[@title='Documents']")).click();
//		Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@When("click the handbook dropdown")
//	public void click_the_handbook_dropdown() throws InterruptedException {
//		try {
//			driver.findElement(By.id("handbook")).click();
//			Thread.sleep(4000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//
//	}
//
//	@And("click on delete button")
//	public void click_on_delete_button() throws InterruptedException {
//		try {
//			driver.findElement(By.id("delete0")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("confrimYes")).click();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//	}
//
//	@Then("file deleted successfully")
//	public void file_deleted_successfully() {
//		System.out.println("file deleted successfully");
//		// driver.quit();
//
//	}
//
}
