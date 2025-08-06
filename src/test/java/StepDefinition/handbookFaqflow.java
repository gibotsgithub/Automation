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

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class handbookFaqflow {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public handbookFaqflow() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

//package StepDefinition;
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//import java.time.Duration;
//import java.util.Set;
//
//import org.bson.Document;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import com.mongodb.client.MongoClient;
//import com.mongodb.client.MongoClients;
//import com.mongodb.client.MongoCollection;
//import com.mongodb.client.MongoDatabase;
//
//import io.cucumber.java.en.And;
//
//public class handbookFaqflow {
//	WebDriver driver;
//
//	public handbookFaqflow() {
//		this.driver = ScreenshotHook.getDriver();
//	}

//	@Given("Subscriber login for handbook faq")
//	public void subscriber_login_for_handbook_faq() throws InterruptedException {
//		// ASSIGNEE_LOGIN
//
//		try {
//			// Open the URL
//			driver.get("https://product.aiqod.com/");
//
//			// Add an explicit wait for the page to load
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//			
//			driver.manage().window().maximize();
//			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("8358026474");
//			Thread.sleep(2000);
//			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
//			Thread.sleep(2000);
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//	}
//
//	@When("click on setupwizard button")
//	public void click_on_setupwizard_button() throws InterruptedException {
//		try {
//			driver.findElement(By.id("SetupWizard_id")).click();
//			Thread.sleep(3000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,400)");
//			driver.findElement(By.id("UpdateandNextOrg")).click();
//			Thread.sleep(3000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//
//	}
//
//	@And("add roles for handbook faq flow")
//	public void add_roles_for_handbook_faq_flow() throws InterruptedException {
//		try {
//			Thread.sleep(2000);
//			driver.findElement(By.id("addRole")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("rolename1")).sendKeys("Tester");
//			Thread.sleep(2000);
//			driver.findElement(By.id("rolelevel1")).sendKeys("2");
//			Thread.sleep(2000);
//			driver.findElement(By.id("Selectmultidrp-1roles")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Selectmultidrp-1reports")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("saveRoles")).click();
//			Thread.sleep(2000);
//			// Third_role
//			driver.findElement(By.id("addRole")).click();
//			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,130)");
//			Thread.sleep(2000);
//			driver.findElement(By.id("rolename2")).sendKeys("Devloper");
//			Thread.sleep(2000);
//			driver.findElement(By.id("rolelevel2")).sendKeys("3");
//			Thread.sleep(2000);
//			driver.findElement(By.id("Selectmultidrp-2roles")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Selectmultidrp-2reports")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("saveRoles")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("UpdateandNextRole")).click();
//			Thread.sleep(2000);
////			driver.findElement(By.id("UpdateandNextProcess")).click();
////			Thread.sleep(2000);
//
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/table/tbody/tr/td[2]/div/div[2]/input"))
//					.sendKeys(Keys.BACK_SPACE);
//			Thread.sleep(2000);
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/table/tbody/tr/td[2]/div/div[2]/input"))
//					.sendKeys("2");
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//	}
//
//	@And("subscriber will add approver and reviewer level")
//	public void subscriber_will_add_approver_and_reviewer_level() throws InterruptedException {
//		try {
//			driver.findElement(By.id("UpdateandNextProcess")).click();
//			Thread.sleep(2000);
////		driver.findElement(By.id("UpdateandNextProcess")).click();
////		Thread.sleep(2000);
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/table/tbody/tr/td[2]/div/div[2]/input"))
//					.sendKeys(Keys.BACK_SPACE);
//			Thread.sleep(2000);
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/table/tbody/tr/td[2]/div/div[2]/input"))
//					.sendKeys("2");
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("UpdateandNextProcess")).click();
//			Thread.sleep(2000);
//		driver.findElement(By.id("UpdateandNextProcess")).click();
//		Thread.sleep(2000);
////		driver.findElement(By.xpath("//*[@id=\"step-6\"]/div/div/table/tbody/tr/td[2]/div/div[2]/input"))
////				.sendKeys(Keys.BACK_SPACE);
////		Thread.sleep(2000);
////		driver.findElement(By.xpath("//*[@id=\\\"step-6\\\"]/div/div/table/tbody/tr/td[2]/div/div[2]/input"))
////				.sendKeys("2");
//			Thread.sleep(2000);
//			 driver.findElement(By.id("UpdateandNextProcess")).click();
//			Thread.sleep(2000);
////			 driver.findElement(By.id("UpdateandNextProcess")).click();
////			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//	}
//
//	@And("add users for handbook flow")
//	public void add_users_for_handbook_flow() throws InterruptedException {
//		try {
//			driver.findElement(By.xpath("//i[@class='icon fa fa-plus']")).click();
//			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,130)");
//			driver.findElement(By.id("emailInput1")).sendKeys("automationtest648@gmail.com");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@title='Select Department*']")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id(
//					"inputTag-4"))
//					.sendKeys("IT");
//			Thread.sleep(3000);
//
//			driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/app-view-contact-table/div/table/tbody/tr[2]/td[3]/app-dropdown-select/div/span/div/div/ul/li[1]/a/span[1]")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.xpath("//button[@title='Select Roles*']")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id(
//					"inputTag-5"))
//					.sendKeys("Tester");
//			Thread.sleep(2000);
//
//			driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/app-view-contact-table/div/table/tbody/tr[2]/td[4]/app-dropdown-select/div/span/div/div/ul/li[2]/a/span[1]"))
//					.click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.xpath("//button[@title='Select superviser']")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id(
//					"inputTag-6"))
//					.sendKeys("automationtest647");
//			Thread.sleep(2000);
//
//			driver.findElement(By.xpath("//span[normalize-space()='automationtest647@gmail.com']")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("Selectmultidrp-1process")).click();
//			Thread.sleep(6000);
//
//			driver.findElement(By.id("saveUsers")).click();
//			Thread.sleep(15000);
//
//			// Third_user
//			driver.findElement(By.xpath("//i[@class='icon fa fa-plus']")).click();
//			Thread.sleep(2000);
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//			jse1.executeScript("window.scrollBy(0,130)");
//			driver.findElement(By.id("emailInput2")).sendKeys("automationtest649@gmail.com");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@title='Select Department*']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id(
//					"inputTag-8"))
//					.sendKeys("IT");
//			Thread.sleep(3000);
//			driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/app-view-contact-table/div/table/tbody/tr[3]/td[3]/app-dropdown-select/div/span/div/div/ul/li[1]/a/span[1]")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@title='Select Roles*']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id(
//					"inputTag-9"))
//					.sendKeys("Devloper");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/app-view-contact-table/div/table/tbody/tr[3]/td[4]/app-dropdown-select/div/span/div/div/ul/li[3]/a/span[1]"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@title='Select superviser']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id(
//					"inputTag-10"))
//					.sendKeys("automationtest648");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath(
//					"//span[normalize-space()='automationtest648@gmail.com']"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Selectmultidrp-2process")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("saveUsers")).click();
//			Thread.sleep(10000);
//
//			driver.findElement(By.id("finishSetup")).click();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//	}
//
//	@Then("subscriber have successfully added users and their roles")
//	public void subscriber_have_successfully_added_users_and_their_roles() {
//		try {
//			System.out.println("subscriber have successfully added users and their roles");
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	@Given("level two user is on gmail page")
//	public void level_two_user_is_on_gmail_page() throws Exception {
//		try {
//			driver.get("https://www.gmail.com");
//
//			driver.manage().window().maximize();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@When("level two user sign in to gmail")
//	public void level_two_user_sign_in_to_gmail() throws InterruptedException {
//		try {
//			// Find the email input field and enter your email
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId")));
//			emailField.sendKeys("automationtest648@gmail.com");
//
//			// WebElement emailInput = driver.findElement(By.id("identifierId"));
//			// emailInput.sendKeys("automationtest647@gmail.com");
//			Thread.sleep(6000);
//
//			// Click on the Next button
//			WebElement nextButton = driver.findElement(By.id("identifierNext"));
//			nextButton.click();
//			Thread.sleep(9000);
//
//			// Wait for the password input field to be visible
//			WebElement passwordInput = driver.findElement(By.xpath("//input[@name='Passwd']"));
//			Thread.sleep(2000);
//			// Enter your password
//			passwordInput.sendKeys("Atul.b@123");
//			Thread.sleep(9000);
//
//			// Click on the Next button
//			WebElement passwordNextButton = driver.findElement(By.id("passwordNext"));
//			passwordNextButton.click();
//
//			Thread.sleep(10000);
//
//			// Wait for the Gmail inbox to load
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='main']")));
//			Thread.sleep(3000);
//
//			driver.findElement(By.xpath("//div[@aria-label='Refresh']")).click();
//			Thread.sleep(5000);
//			driver.findElement(By.xpath("//div[@aria-label='Refresh']")).click();
//			Thread.sleep(5000);
//			// Locate the email rows (adjust the XPath if needed)
//			List<WebElement> emailRows = wait.until(ExpectedConditions
//					.visibilityOfAllElementsLocatedBy(By.xpath("//tr[@class='zA zE' or @class='zA yO']")));
//
//			if (emailRows.size() > 0) {
//				// Check if the first email is the security alert email
//				WebElement firstEmailSubject = emailRows.get(0).findElement(By.xpath(".//span[@class='bog']/span"));
//				if (firstEmailSubject.getText().contains("Security alert")) {
//					System.out.println("Security alert email detected.");
//
//					// Click on the second email if it exists
//					if (emailRows.size() > 1) {
//						emailRows.get(1).click();
//						System.out.println("Clicked on the second email.");
//					} else {
//						System.out.println("No second email found.");
//					}
//				} else {
//					// Click on the first email
//					emailRows.get(0).click();
//					System.out.println("Clicked on the first email.");
//				}
//				Thread.sleep(5000);
//				// Wait for the email content to load and click on the link with text "Click
//				// Here"
//				WebElement clickHereLink = wait
//						.until(ExpectedConditions.elementToBeClickable(By.linkText("Click here")));
//				clickHereLink.click();
//				Thread.sleep(5000);
//				System.out.println("Clicked on the 'Click Here' link.");
//
//			} else {
//				System.out.println("No emails found.");
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//
////driver.findElement(By.linkText("Click Here")).click();
//
//	}
//
//	@And("level two user sin up yourself")
//	public void level_two_user_sin_up_yourself() throws InterruptedException {
//		try {
//			// User_signup
//
//			// SWITCH TO NEW WINDOW
//			// Get the window handles
//			Set<String> windowHandles = driver.getWindowHandles();
//
//			// Switch to the new window
//			for (String windowHandle : windowHandles) {
//				if (!windowHandle.equals(driver.getWindowHandle())) {
//					driver.switchTo().window(windowHandle);
//					break;
//				}
//			}
//
//			// Now you are in the new window, perform actions as needed
//
//			Thread.sleep(5000);
//
//			// USER_SIGN_UP
////					driver.switchTo().newWindow(WindowType.TAB);
////				     Thread.sleep(2000);
//			// driver.get("https://product.aiqod.com/?registrationId=6620ea45ef0577325d1bd497");
////				     driver.manage().window().maximize();
//			// Thread.sleep(2000);
//
////				     driver.findElement(By.xpath("//button[normalize-space()='Sign up']")).click();
////						Thread.sleep(2000);
//
////						driver.findElement(By.xpath("//input[@value='Individual']")).click();
////						Thread.sleep(2000);
//
//			driver.findElement(By.id("name")).sendKeys("Deepa");
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("mobileNo")).sendKeys("8788341451");
//			Thread.sleep(2000);
//
////						driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys("atul.b@aiqod.com");
////						Thread.sleep(2000);
//
//			driver.findElement(By.id("loginPass")).sendKeys("Deepa.b@123");
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("cpassword")).sendKeys("Deepa.b@123");
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("TermsandConditions")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("sendOtp")).click();
//			Thread.sleep(2000);
//
//			// otp is fetching from here
//			// Retrieve OTP from MongoDB
//			String otp = retrieveOTPFromMongoDB();
//
//			// Find the input field for OTP and enter the retrieved OTP
//			WebElement otpInputField = driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-page/ui-view/app-login/div[3]/form/div/div/div/div[4]/input"));
//			otpInputField.sendKeys(otp);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//
//	}
//
//	private static String retrieveOTPFromMongoDB() {
//		// DataBaseConnection
//		// MongoDB connection string
//		String connectionString = "mongodb://pprod:prOd121233@172.168.0.146:27017/?authSource=prod-DB";
//
//		// Create a MongoClient
//		MongoClient mongoClient = MongoClients.create(connectionString);
//
//		// Connect to the database
//		MongoDatabase database = mongoClient.getDatabase("prod-DB");
//		MongoCollection<Document> collection = database.getCollection("otps");
//
//		// assignee OTP IS FETCHIG
//		// Define the mobile number for which you want to select OTP
//		double mobileNumber = 8788341451.0;
//		// double number = Double.valueOf(mobileNumber);
//		System.out.println(mobileNumber);
//
//		// Create a filter to find the document with the given mobile number
//		Document filter = new Document("mobileNo", mobileNumber);
//
//		// Perform the find operation with the query
//		// Find the document
//		Document otpDocument = collection.find(filter).first();
//		String strValue = otpDocument.toString();
//		// Check if the document is not null and contains the "otp" field
//		int otp = -1;
//		if (strValue != null && otpDocument.containsKey("otp")) {
//			// Retrieve the value of the "otp" field
//			otp = otpDocument.getInteger("otp");
//
//			// Now you have the OTP value stored in the 'otp' variable
//			System.out.println("OTP: " + otp);
//		} else {
//			// Handle case where document is null or "otp" field is not found
//			System.out.println("OTP not found in the document.");
//
//			// return null;
//		}
//
//		String otp1 = "" + otp;
//		return otp1;
//	}
//
//	@Then("level two user has sucessfully signed up")
//	public void level_two_user_has_sucessfully_signed_up() {
//		try {
//			System.out.println("level two user has sucessfully signed up");
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			// Close the browser
//			// driver.quit();
//		}
//
//	}
//
//	// LEVEL THREE USER
//	@Given("level three user is on gmail page")
//	public void level_three_user_is_on_gmail_page() throws Exception {
//		try {
//			driver.get("https://www.gmail.com");
//
//			driver.manage().window().maximize();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@When("level three user sign in to gmail")
//	public void level_three_user_sign_in_to_gmail() throws InterruptedException {
//		try {
//			// Find the email input field and enter your email
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId")));
//			emailField.sendKeys("automationtest649@gmail.com");
//
//			// WebElement emailInput = driver.findElement(By.id("identifierId"));
//			// emailInput.sendKeys("automationtest647@gmail.com");
//			Thread.sleep(4000);
//
//			// Click on the Next button
//			WebElement nextButton = driver.findElement(By.id("identifierNext"));
//			nextButton.click();
//			Thread.sleep(4000);
//
//			// Wait for the password input field to be visible
//			WebElement passwordInput = driver.findElement(By.xpath("//input[@name='Passwd']"));
//			Thread.sleep(2000);
//			// Enter your password
//			passwordInput.sendKeys("Atul.b@123");
//			Thread.sleep(9000);
//
//			// Click on the Next button
//			WebElement passwordNextButton = driver.findElement(By.id("passwordNext"));
//			passwordNextButton.click();
//
//			Thread.sleep(10000);
//
//			// Wait for the Gmail inbox to load
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='main']")));
//
//			driver.findElement(By.xpath("//div[@aria-label='Refresh']")).click();
//			Thread.sleep(5000);
//			driver.findElement(By.xpath("//div[@aria-label='Refresh']")).click();
//			Thread.sleep(5000);
//			// Locate the email rows (adjust the XPath if needed)
//			List<WebElement> emailRows = wait.until(ExpectedConditions
//					.visibilityOfAllElementsLocatedBy(By.xpath("//tr[@class='zA zE' or @class='zA yO']")));
//
//			if (emailRows.size() > 0) {
//				// Check if the first email is the security alert email
//				WebElement firstEmailSubject = emailRows.get(0).findElement(By.xpath(".//span[@class='bog']/span"));
//				if (firstEmailSubject.getText().contains("Security alert")) {
//					System.out.println("Security alert email detected.");
//
//					// Click on the second email if it exists
//					if (emailRows.size() > 1) {
//						emailRows.get(1).click();
//						System.out.println("Clicked on the second email.");
//					} else {
//						System.out.println("No second email found.");
//					}
//				} else {
//					// Click on the first email
//					emailRows.get(0).click();
//					System.out.println("Clicked on the first email.");
//				}
//				Thread.sleep(5000);
//				// Wait for the email content to load and click on the link with text "Click
//				// Here"
//				WebElement clickHereLink = wait
//						.until(ExpectedConditions.elementToBeClickable(By.linkText("Click here")));
//				clickHereLink.click();
//				Thread.sleep(5000);
//				System.out.println("Clicked on the 'Click Here' link.");
//
//			} else {
//				System.out.println("No emails found.");
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
////driver.findElement(By.linkText("Click Here")).click();
//
//	}
//
//	@And("level three user sin up yourself")
//	public void level_three_user_sin_up_yourself() throws InterruptedException {
//		try {
//			// User_signup
//
//			// SWITCH TO NEW WINDOW
//			// Get the window handles
//			Set<String> windowHandles = driver.getWindowHandles();
//
//			// Switch to the new window
//			for (String windowHandle : windowHandles) {
//				if (!windowHandle.equals(driver.getWindowHandle())) {
//					driver.switchTo().window(windowHandle);
//					break;
//				}
//			}
//
//			// Now you are in the new window, perform actions as needed
//
//			Thread.sleep(5000);
//
//			// USER_SIGN_UP
////					driver.switchTo().newWindow(WindowType.TAB);
////				     Thread.sleep(2000);
//			// driver.get("https://product.aiqod.com/?registrationId=6620ea45ef0577325d1bd497");
////				     driver.manage().window().maximize();
//			// Thread.sleep(2000);
//
////				     driver.findElement(By.xpath("//button[normalize-space()='Sign up']")).click();
////						Thread.sleep(2000);
//
////						driver.findElement(By.xpath("//input[@value='Individual']")).click();
////						Thread.sleep(2000);
//
//			driver.findElement(By.id("name")).sendKeys("pallavi");
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("mobileNo")).sendKeys("6266370737");
//			Thread.sleep(2000);
//
////						driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys("atul.b@aiqod.com");
////						Thread.sleep(2000);
//
//			driver.findElement(By.id("loginPass")).sendKeys("Pallavi.b@123");
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("cpassword")).sendKeys("Pallavi.b@123");
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("TermsandConditions")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("sendOtp")).click();
//			Thread.sleep(2000);
//
//			// USER OTP IS FETCHING
//			// Retrieve OTP from MongoDB
//			String otp = retrieveOTPFromMongoDB1();
//
//			// Find the input field for OTP and enter the retrieved OTP
//			WebElement otpInputField = driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-page/ui-view/app-login/div[3]/form/div/div/div/div[4]/input"));
//			otpInputField.sendKeys(otp);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//
//	}
//
//	private static String retrieveOTPFromMongoDB1() {
//		// DataBaseConnection
//		// MongoDB connection string
//		String connectionString = "mongodb://pprod:prOd121233@172.168.0.146:27017/?authSource=prod-DB";
//
//		// Create a MongoClient
//		MongoClient mongoClient = MongoClients.create(connectionString);
//
//		// Connect to the database
//		MongoDatabase database = mongoClient.getDatabase("prod-DB");
//		MongoCollection<Document> collection = database.getCollection("otps");
//
//		// assignee OTP IS FETCHIG
//		// Define the mobile number for which you want to select OTP
//		double mobileNumber = 6266370737.0;
//		// double number = Double.valueOf(mobileNumber);
//		System.out.println(mobileNumber);
//
//		// Create a filter to find the document with the given mobile number
//		Document filter = new Document("mobileNo", mobileNumber);
//
//		// Perform the find operation with the query
//		// Find the document
//		Document otpDocument = collection.find(filter).first();
//		String strValue = otpDocument.toString();
//		// Check if the document is not null and contains the "otp" field
//		int otp = -1;
//		if (strValue != null && otpDocument.containsKey("otp")) {
//			// Retrieve the value of the "otp" field
//			otp = otpDocument.getInteger("otp");
//
//			// Now you have the OTP value stored in the 'otp' variable
//			System.out.println("OTP: " + otp);
//		} else {
//			// Handle case where document is null or "otp" field is not found
//			System.out.println("OTP not found in the document.");
//
//			// return null;
//		}
//
//		String otp1 = "" + otp;
//		return otp1;
//
//	}
//
//	@Then("level three user has sucessfully signed up")
//	public void level_three_user_has_sucessfully_signed_up() {
//		try {
//			System.out.println("level two user has sucessfully signed up");
//		} catch (Exception e) {
//			e.printStackTrace();
//		} 
//	}

	@Given("level two user will sign in")
	public void level_two_user_will_sign_in() throws InterruptedException {
		try {
			// driver.switchTo().newWindow(WindowType.TAB);
			Thread.sleep(2000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.findElement(By.id("userId")).sendKeys("9841133623");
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
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,300)");
			driver.findElement(By.xpath("//img[@title='Handbook (FAQ)']")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("level two user will create handbook faq")
	public void level_two_user_will_create_handbook_faq() throws InterruptedException {
		try {
			// categary_dropdown
			Thread.sleep(1000);
			// Click on the dropdown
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
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Enter subcategory value
			WebElement subCatInput = wait1.until(ExpectedConditions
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
			driver.findElement(By.id("Question")).sendKeys("nithiyaQue1");
			Thread.sleep(5000);
			driver.findElement(By.id("Answer")).sendKeys("nithiyaAns1");
			Thread.sleep(5000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("level two user has successfully created handbook faq")
	public void level_two_user_has_successfully_created_handbook_faq() {
		try {
			System.out.println("level two user has successfully created handbook faq");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Given("level one user will login")
	public void level_one_user_will_login() throws InterruptedException {
		try {
			// driver.switchTo().newWindow(WindowType.TAB);
			Thread.sleep(2000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.findElement(By.id("userId")).sendKeys("8637625561");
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
//		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
//		Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("level one user click on my task")
	public void level_one_user_click_on_my_task() throws InterruptedException {
		try {
//			driver.findElement(By.xpath("//div[@id='fav-process-Employee Handbook']//span[@title='list View']"))
//					.click();
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("level one user will approve the faq by level two user")
	public void level_one_user_will_approve_the_faq_by_level_two_user() throws InterruptedException {
		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Handbook (FAQ)')]"));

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
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,440)");
			WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//app-dropdown-select-new[@id='Action']//div[contains(@class,'ng-select-container')]")));
			dropdown.click();
			Thread.sleep(500); // Let input appear
			WebElement input = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//div[@role='combobox']//input[@type='text']")));
			input.clear();
			input.sendKeys("Approved");
			Thread.sleep(500);

			WebElement option = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Approved']")));
			option.click();
			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);

//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-process-container/ui-view/app-new-task-list/div[2]/div[2]/tabset/div/tab[2]/div[2]/div/div[2]/div/div[1]/div/div[2]/table/tbody/tr[1]/td[1]/div/label/div/span/i"))
//					.click();
//			Thread.sleep(5000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,440)");
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpVal-Action")).click();
//			Thread.sleep(2000); // button[@title='Revise']
//			driver.findElement(By.xpath(
//					"//div[@class='btn-group bootstrap-select custom-drop-down custom-picker-Action -Action show-menu-arrow ng-untouched ng-pristine ng-valid open']//input[@aria-label='Search']"))
//					.sendKeys("Approved");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='Approved']")).click();
//			Thread.sleep(2000); // span[normalize-space()='Approved']
//			driver.findElement(By.id("completep_id")).click();
//			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("level two will login to check handbook faq")
	public void level_two_will_login_to_check_handbook_faq() throws InterruptedException {
		try {
			// driver.switchTo().newWindow(WindowType.TAB);
			Thread.sleep(2000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.findElement(By.id("userId")).sendKeys("9841133623");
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
			// driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg
			// refreshTime']")).click();
			// Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("level two user click on handbook")
	public void level_two_user_click_on_handbook() throws InterruptedException {
		try {
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,500)");
//		Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@title='Documents']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("view0")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("level two has created handbook faq successfuly")
	public void level_two_has_created_handbook_faq_successfuly() {
		try {
			System.out.println("level two has created handbook faq successfuly");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//	@Given("level three user will sign in")
//	public void level_three_user_will_sign_in() throws InterruptedException {
//		try {
//			// driver.switchTo().newWindow(WindowType.TAB);
//			Thread.sleep(2000);
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			Thread.sleep(2000);
//		
//		driver.findElement(By.id("userId")).sendKeys("6266370737");
//		Thread.sleep(2000);
//		driver.findElement(By.id("password")).sendKeys("Pallavi.b@123");
//		Thread.sleep(2000);
//		driver.findElement(By.id("signIn")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//		Thread.sleep(2000);
////		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
////		Thread.sleep(3000);
//		driver.findElement(By.id("Home_id")).click();
//		Thread.sleep(2000);
//
////		JavascriptExecutor jse = (JavascriptExecutor) driver;
////		jse.executeScript("window.scrollBy(0,300)");
//		driver.findElement(By.xpath("//*[@id=\"fav-sub-process-Handbook (FAQ)\"]/img")).click();
//		Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@When("level three user will create handbook faq")
//	public void level_three_user_will_create_handbook_faq() throws InterruptedException {
//		try {
//			// categary_dropdown
//			Thread.sleep(4000);
//			driver.findElement(By.id("drpVal-Category")).click();
//
//			Thread.sleep(2000);
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
//					"drpinp-Category")));
//			searchInput.sendKeys("cat");
//			Thread.sleep(2000);
//
//			try {
//				WebElement projectOption = wait.until(
//						ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='cat']")));
//				projectOption.click();
//				Thread.sleep(5000);
//			} catch (Exception e) {
//				// If the project does not exist, add a new one
//				wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
//						"//button[@class='mat-focus-indicator addbtn addbtncs mat-button mat-button-base']")))
//						.click();
//				Thread.sleep(5000);
//			}
//			// driver.findElement(By.id("Category0")).sendKeys("Cat");
//			// driver.findElement(By.id("SubCategory1")).sendKeys("subCat");
//			// subcat_dropdown
//			Thread.sleep(4000);
//			driver.findElement(By.id("drpVal-SubCategory")).click();
//			Thread.sleep(2000);
//			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement searchInput1 = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath(
//					"drpinp-SubCategory")));
//			searchInput1.sendKeys("subCat");
//			Thread.sleep(2000);
//			try {
//				WebElement projectOption = wait1.until(ExpectedConditions
//						.visibilityOfElementLocated(By.xpath("//span[@class='text'][normalize-space()='subCat']")));
//				projectOption.click();
//				Thread.sleep(2000);
//			} catch (Exception e1) {
//				// If the project does not exist, add a new one
//				wait1.until(ExpectedConditions.elementToBeClickable(By.xpath(
//						"//button[@class='mat-focus-indicator addbtn addbtncs mat-button mat-button-base']")))
//						.click();
//				Thread.sleep(5000);
//			}
//			driver.findElement(By.id("Question")).sendKeys("PallaviQue1");
//			Thread.sleep(5000);
//			driver.findElement(By.id("Answer")).sendKeys("PallaviAns1");
//			Thread.sleep(5000);
//			driver.findElement(By.id("proceedcp_id")).click();
//			Thread.sleep(5000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//	}
//
//	@Then("level three user has successfully created handbook faq")
//	public void level_three_user_has_successfully_created_handbook_faq() {
//		System.out.println("level three user has successfully created handbook faq");
//
//	}
//
//	@Given("level two user will sign in as reviewer")
//	public void level_two_user_will_sign_in_as_reviewer() throws InterruptedException {
//		try {
//			// driver.switchTo().newWindow(WindowType.TAB);
//			Thread.sleep(2000);
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			Thread.sleep(2000);
//		
//		driver.findElement(By.id("userId")).sendKeys("8788341451");
//		Thread.sleep(2000);
//		driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
//		Thread.sleep(2000);
//		driver.findElement(By.id("signIn")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//		Thread.sleep(2000);
//		//driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
//		//Thread.sleep(3000);
//		driver.findElement(By.id("Home_id")).click();
//		Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		} 
//
//	}
//
//	@When("level two user will check task as a reviewer and send its for approval to level one user")
//	public void level_two_user_will_check_task_as_a_reviewer_and_send_its_for_approval_to_level_one_user()
//			throws InterruptedException {
//		try {
//			driver.findElement(By.id("MyTasks_id")).click();
//			Thread.sleep(2000);
//			// Locate the div with the class 'queuetop'
//						WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));
//
//						// From this div, locate the div containing the text 'Project Management'
//						WebElement projectManagementDiv = queueTopDiv
//								.findElement(By.xpath("//div[contains(text(), 'Handbook (FAQ)')]"));
//
//						// Navigate to the sibling div with the class 'tableScrollOnly'
//						WebElement tableScrollOnlyDiv = projectManagementDiv
//								.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));
//
//						// Locate the table within this div
//						WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));
//
//						// Locate the tbody, tr, td, div, and then the label
//						WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));
//
//						// Click the label
//						label.click();
//
//			
//			
//			
//			
//			
//			
//			
//			
//			
//			
////			driver.findElement(By.xpath(
////					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-process-container/ui-view/app-new-task-list/div[2]/div[2]/tabset/div/tab[2]/div[2]/div/div[2]/div/div[1]/div/div[2]/table/tbody/tr[1]/td[1]/div/label/div/span/i"))
////					.click();
//			Thread.sleep(5000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,440)");
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpVal-Action")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id(
//					"inputTag-2"))
//					.sendKeys("Approved");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='Approved']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("completep_id")).click();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@Then("level two sucessfully send data for approval to level one user")
//	public void level_two_sucessfully_send_data_for_approval_to_level_one_user() {
//		System.out.println("level two sucessfully send data for approval to level one user");
//	}
//
//	@Given("level one user will sign in to approve level three users task")
//	public void level_one_user_will_sign_in_to_approve_level_three_users_task() throws InterruptedException {
//		try {
//			// driver.switchTo().newWindow(WindowType.TAB);
//			Thread.sleep(2000);
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			Thread.sleep(2000);
//		
//		driver.findElement(By.id("userId")).sendKeys("9604258894");
//		Thread.sleep(2000);
//		driver.findElement(By.id("password")).sendKeys("Atul.b@123");
//		Thread.sleep(2000);
//		driver.findElement(By.id("signIn")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//		Thread.sleep(2000);
//		//driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
//		//Thread.sleep(3000);
//		driver.findElement(By.id("Home_id")).click();
//		Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@When("level one user will check task as a aprover and approves it")
//	public void level_one_user_will_check_task_as_a_aprover_and_approves_it() throws InterruptedException {
//		try {
//			driver.findElement(By.id("MyTasks_id")).click();
//			Thread.sleep(2000);
//			// Locate the div with the class 'queuetop'
//						WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));
//
//						// From this div, locate the div containing the text 'Project Management'
//						WebElement projectManagementDiv = queueTopDiv
//								.findElement(By.xpath("//div[contains(text(), 'Handbook (FAQ)')]"));
//
//						// Navigate to the sibling div with the class 'tableScrollOnly'
//						WebElement tableScrollOnlyDiv = projectManagementDiv
//								.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));
//
//						// Locate the table within this div
//						WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));
//
//						// Locate the tbody, tr, td, div, and then the label
//						WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));
//
//						// Click the label
//						label.click();
//
//			
//			
//			
//			
//			
//			
////			driver.findElement(By.xpath(
////					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-process-container/ui-view/app-new-task-list/div[2]/div[2]/tabset/div/tab[2]/div[2]/div/div[2]/div/div[1]/div/div[2]/table/tbody/tr[1]/td[1]/div/label/div/span/i"))
////					.click();
//			Thread.sleep(5000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,440)");
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpVal-Action")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id(
//					"inputTag-2"))
//					.sendKeys("Approved");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='Approved']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("completep_id")).click();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//	}
//
//	@Then("level one sucessfully approved level three users data")
//	public void level_one_sucessfully_approved_level_three_users_data() {
//		System.out.println("level one sucessfully approved level three users data");
//	}

}
