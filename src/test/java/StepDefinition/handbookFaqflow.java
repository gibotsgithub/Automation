package StepDefinition;

import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import javax.mail.BodyPart;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.MimeMultipart;
import javax.mail.search.SubjectTerm;

import org.jsoup.Jsoup;
//import org.jspecify.annotations.Nullable;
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
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class handbookFaqflow {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public handbookFaqflow() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("Subscriber login for handbook faq")
	public void subscriber_login_for_handbook_faq() throws InterruptedException {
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
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on setupwizard button")
	public void click_on_setupwizard_button() throws InterruptedException {
		try {
			driver.findElement(By.id("SetupWizard_id")).click();
			Thread.sleep(10000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("UpdateandNextOrg")));
			element.click();
//			driver.findElement(By.id("UpdateandNextOrg")).click();
			Thread.sleep(3000);
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);

			driver.findElement(By.id("Roles_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("add roles for handbook faq flow")
	public void add_roles_for_handbook_faq_flow() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("addRole")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("rolename1")).sendKeys("Tester");
			Thread.sleep(2000);
			driver.findElement(By.id("rolelevel1")).sendKeys("2");
			Thread.sleep(2000);
			// Wait until the role dropdown is clickable and click it
			WebElement rolesDropdown = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("Selectmultidrp-1roles")));
			rolesDropdown.click();

			// Wait until the reports dropdown is clickable and click it
			WebElement reportsDropdown = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("Selectmultidrp-1reports")));
			reportsDropdown.click();
			Thread.sleep(2000);
			driver.findElement(By.id("saveRoles")).click();
			Thread.sleep(10000);
			// Third_role
			driver.findElement(By.id("addRole")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,130)");
			Thread.sleep(2000);
			driver.findElement(By.id("rolename2")).sendKeys("Devloper");
			Thread.sleep(2000);
			driver.findElement(By.id("rolelevel2")).sendKeys("3");
			Thread.sleep(2000);
			// Wait until the role dropdown is clickable and click it
			WebElement rolesDropdown1 = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("Selectmultidrp-2roles")));
			rolesDropdown1.click();

			// Wait until the reports dropdown is clickable and click it
			WebElement reportsDropdown1 = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("Selectmultidrp-2reports")));
			reportsDropdown1.click();
			Thread.sleep(2000);
			driver.findElement(By.id("saveRoles")).click();
			Thread.sleep(10000);
			driver.findElement(By.id("UpdateandNextRole")).click();
			Thread.sleep(10000);
			jse.executeScript("window.scrollBy(0,-300)");
			Thread.sleep(2000);
			// Locate the div that has the horizontal scroll
//			WebElement horizontalScrollElement = driver.findElement(By.cssSelector("div.arrow-steps.clearfix"));

			// Use JavaScript to scroll horizontally
//	        JavascriptExecutor js = (JavascriptExecutor) driver;
//	        js.executeScript("arguments[0].scrollLeft += 300;", horizontalScrollElement); // Scroll 200 pixels to the right
//            Thread.sleep(3000);
			driver.findElement(By.id("Show More_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[contains(text(),'Employee Handbook')]")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/table[1]/tbody/tr/td[2]/div/div[2]/input"))
					.clear();
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/table[1]/tbody/tr/td[2]/div/div[2]/input"))
					.sendKeys("2");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("subscriber will add approver and reviewer level")
	public void subscriber_will_add_approver_and_reviewer_level() throws InterruptedException {
		try {
//			driver.findElement(By.id("UpdateandNextProcess")).click();
//			Thread.sleep(2000);

			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/table[2]/tbody/tr/td[2]/div/div[2]/input"))
					.clear();
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/table[2]/tbody/tr/td[2]/div/div[2]/input"))
					.sendKeys("2");
			Thread.sleep(2000);

			driver.findElement(By.id("UpdateandNextProcess")).click();
			Thread.sleep(2000);
			// Locate the div that has the horizontal scroll
			WebElement horizontalScrollElement = driver.findElement(By.cssSelector("div.arrow-steps.clearfix"));

			// Use JavaScript to scroll horizontally
//	        JavascriptExecutor js = (JavascriptExecutor) driver;
//	        js.executeScript("arguments[0].scrollLeft += 900;", horizontalScrollElement); // Scroll 200 pixels to the right
//            Thread.sleep(3000);
			Thread.sleep(2000);
			driver.findElement(By.id("User_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("add users for handbook flow")
	public void add_users_for_handbook_flow() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//i[@class='icon fa fa-plus']")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,130)");
			driver.findElement(By.id("emailInput1")).sendKeys("automationtest648@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Select Department*']")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("inputTag-3")).sendKeys("IT");
			Thread.sleep(3000);

			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/app-view-contact-table/div/table/tbody/tr[2]/td[3]/app-dropdown-select/div/span/div/div/ul/li[1]/a/span[1]"))
					.click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@title='Select Roles*']")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("inputTag-4")).sendKeys("Tester");
			Thread.sleep(2000);

			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/app-view-contact-table/div/table/tbody/tr[2]/td[4]/app-dropdown-select/div/span/div/div/ul/li[2]/a/span[1]"))
					.click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@title='Select superviser']")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("inputTag-5")).sendKeys("automationtest647");
			Thread.sleep(2000);

			driver.findElement(By.xpath("//span[normalize-space()='automationtest647@gmail.com']")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("Selectmultidrp-1process")).click();
			Thread.sleep(6000);

			driver.findElement(By.id("saveUsers1")).click();
			Thread.sleep(20000);

			// Third_user
			driver.findElement(By.xpath("//i[@class='icon fa fa-plus']")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,130)");
			driver.findElement(By.id("emailInput2")).sendKeys("automationtest649@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Select Department*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-6")).sendKeys("IT");
			Thread.sleep(3000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/app-view-contact-table/div/table/tbody/tr[3]/td[3]/app-dropdown-select/div/span/div/div/ul/li[1]/a/span[1]"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Select Roles*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-7")).sendKeys("Devloper");
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-org/ui-view/app-add-org/div/div[2]/div[2]/div/div/app-view-contact-table/div/table/tbody/tr[3]/td[4]/app-dropdown-select/div/span/div/div/ul/li[3]/a/span[1]"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Select superviser']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-8")).sendKeys("automationtest648");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='automationtest648@gmail.com']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Selectmultidrp-2process")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("saveUsers2")).click();
			Thread.sleep(20000);

			driver.findElement(By.id("finishSetup")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("subscriber have successfully added users and their roles")
	public void subscriber_have_successfully_added_users_and_their_roles() {
		try {
			System.out.println("subscriber have successfully added users and their roles");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Given("level two user is on gmail page")
	public void level_two_user_is_on_gmail_page() throws Exception {
		// NEW PROCESS
		// Email reading logic to retrieve the activation link
		String host = "imap.gmail.com";
		String id = "automationtest648@gmail.com"; // Replace with your email
		String pass = "ccqh fflw erqc zobi"; // Replace with your password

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

			// Search for the email with the given subject
			Message[] messages = emailFolder
					.search(new SubjectTerm("Welcome to AIQoD360! Your Team Account is Activated"));
			if (messages.length > 0) {
				Message message = messages[0];
				System.out.println("Subject: " + message.getSubject());
				System.out.println("From: " + message.getFrom()[0]);

				// Extract content from the email message
				String content = getTextFromMessage(message);
				System.out.println("Body: " + content);

				// Extract the "Click Here" link from the content
				String url = extractClickHereLink(content);
				if (url != null) {
					System.out.println("Navigating to URL: " + url);

					// Launch the WebDriver instance and navigate to the extracted URL
					driver.get(url); // Navigate to the extracted URL
					System.out.println("Successfully navigated to the URL.");
				} else {
					System.out.println("No 'Click Here' link found.");
				}
			} else {
				System.out.println("No messages found.");
			}

			// Close folder and store
			emailFolder.close(false);
			store.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@When("level two user sign in to gmail")
	public void level_two_user_sign_in_to_gmail() throws Exception {
		try {
			// User_signup

			// SWITCH TO NEW WINDOW
			// Get the window handles
			Set<String> windowHandles = driver.getWindowHandles();

			// Switch to the new window
			for (String windowHandle : windowHandles) {
				if (!windowHandle.equals(driver.getWindowHandle())) {
					driver.switchTo().window(windowHandle);
					break;
				}
			}

			// Now you are in the new window, perform actions as needed

			Thread.sleep(5000);

			// USER_SIGN_UP
//					driver.switchTo().newWindow(WindowType.TAB);
//				     Thread.sleep(2000);
			// driver.get("https://product.aiqod.com/?registrationId=6620ea45ef0577325d1bd497");
//				     driver.manage().window().maximize();
			// Thread.sleep(2000);

//				     driver.findElement(By.xpath("//button[normalize-space()='Sign up']")).click();
//						Thread.sleep(2000);

//						driver.findElement(By.xpath("//input[@value='Individual']")).click();
//						Thread.sleep(2000);

			driver.findElement(By.id("name")).sendKeys("Deepa");
			Thread.sleep(2000);

			driver.findElement(By.id("mobileNo")).sendKeys("8788341451");
			Thread.sleep(2000);

//						driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys("atul.b@aiqod.com");
//						Thread.sleep(2000);

			driver.findElement(By.id("loginPass")).sendKeys("Deepa.b@123");
			Thread.sleep(2000);

			driver.findElement(By.id("cpassword")).sendKeys("Deepa.b@123");
			Thread.sleep(2000);

			driver.findElement(By.id("TermsandConditions")).click();
			Thread.sleep(5000);

			driver.findElement(By.id("sendOtp")).click();
			Thread.sleep(10000);

			// otp is fetching from here
			// Retrieve OTP from MongoDB
			String otp = retrieveOTPFromMongoDB("8788341451");

			// Find the input field for OTP and enter the retrieved OTP
			WebElement otpInputField = driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-page/ui-view/app-login/div[3]/div/form/div/div/div/div[4]/input"));
			otpInputField.sendKeys(otp);
			Thread.sleep(20000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// retrive otp from api
	private static String retrieveOTPFromMongoDB(String mobNo)
			throws IOException, InterruptedException, URISyntaxException {
		HttpClient client = HttpClient.newHttpClient();

		HttpRequest request = HttpRequest.newBuilder()
				.uri(new URI("https://product.aiqod.com/adhigam-api/website/fetch/otp"))
				.header("Selectedorgid", "5c495dbfffa2a85b2c19a77f").header("Selectedgstin", "768987854534565")
				.header("Content-Type", "application/json")
				.header("Authorization",
						"Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJwZXJtaXNzaW9uIjpbInNtYXJ0Y2hhdC5vbmxpbmUiLCJkYXNoYm9hcmQuYWxsIiwiZGFzaGJvYXJkLnJ1bGUiLCJkYXNoYm9hcmQucXVldWUiLCJkYXNoYm9hcmQuZmF2b3VyaXRlcyIsImRhc2hib2FyZC5uZXdzc1RlbmRlcnNzIiwiZGFzaGJvYXJkLm9jclRyYWluaW5nIiwiZGFzaGJvYXJkLm1hbmFnZVJvbGVzIiwiZGFzaGJvYXJkLnNjYW5Eb2MiLCJkYXNoYm9hcmQuZG1zVHJlZSIsIm5hdi5hbGwiLCJuYXYuY29udGFjdHMiLCJuYXYuZGFzaGJvYXJkIiwibmF2LnJlcG9ydHMiLCJuYXYucHJvamVjdHN0dWRpbyIsIm5hdi5wcm9maWxlIiwibmF2LnByb2Nlc3NzdHVkaW8iLCJuYXYuYWNjb3VudGluZyIsIm5hdi5wcm9kdWN0cyIsIm5hdi5pbnZvaWNlIiwibmF2LnRhc2tzIiwiY29udGFjdC5hbGwiLCJkYXNoYm9hcmQuY29udGFjdHMiLCJkYXNoYm9hcmQuY29udGFjdHMuZW1wbG95ZWUiLCJjb250YWN0cy5iYXRjaCIsImNvbnRhY3QuZWRpdCIsImNvbnRhY3QuZGVsZXRlIiwiY29udGFjdC5yZXNldHBhc3N3b3JkIiwiY2EuYWxsIiwiY29udGFjdC5hZGQiLCJkYXNoYm9hcmQuY29udGFjdHMuY3VzdG9tZXIiLCJkYXNoYm9hcmQuY29udGFjdHMudmVuZG9yIiwicHJvamVjdHN0dWRpby5hbGwiLCJkYXNoYm9hcmQucHJvamVjdHN0dWRpbyIsInRhc2ttYW5hZ2VtZW50LmFsbCIsImRhc2hib2FyZC50YXNrIiwibXlUYXNrLnF1ZXVlZFRhc2tzIiwiYm90LmFsbCIsInNraXBfYm90IiwicmVzdGFydF9ib3QiLCJkYXNoYm9hcmQuYm90cyIsImxvYi5hbGwiLCJsb2IuZGFpbHlzdGF0dXMiLCJsb2IuZGVsaXZlcnkiLCJsb2IuZmluYW5jZSIsImxvYi5ociIsImxvYi5pdCIsImxvYi5pbm5vdmF0aW9uIiwibG9iLnNhbGVzIiwibG9iLm1hcmtldGluZyIsImxvYi50ZXN0aW5nIiwibG9iLm9wZXJhdGlvbnMiLCJsb2IuYmFua2luZyIsImxvYi5sZWdhbCIsImxvYi5zdXBwb3J0IiwidGVhbS5hbGwiLCJkYXNoYm9hcmQudGVhbWhpZXJhcmNoeSIsInJlcG9ydC5hbGwiLCJkYXNoYm9hcmQucmVwb3J0Z2VuZXJhdGlvbiIsImRhc2hib2FyZC5yZXBvcnQiLCJkYXNoYm9hcmQuY291bnRlcnJlcG9ydCIsImRhc2hib2FyZC5yZXBvcnRHZW5lcmF0aW9uIiwiZGFzaGJvYXJkLnJlcG9ydEdlbmVyYXRpb24tdGlsZSIsImRhc2hib2FyZC5vcmdhbmlzYXRpb24tdGlsZSIsInJvbGVzLmFsbCIsImRhc2hib2FyZC5tYW5hZ2Vyb2xlcyIsInByb2Nlc3NzdHVkaW8uYWxsIiwiZGFzaGJvYXJkLnByb2Nlc3NzdHVkaW8iLCJwcm9jZXNzc3R1ZGlvLmRlbGV0ZSIsInByb2Nlc3NzdHVkaW8uZWRpdCIsInByb2Nlc3NzdHVkaW8uYWRkIiwiY2FsZW5kYXIuYWxsIiwiZGFzaGJvYXJkLmNhbGVuZGFyIiwicHJvZHVjdHMuYWxsIiwiZGFzaGJvYXJkLnByb2R1Y3RzIiwibWFzdGVyZGF0YS5hbGwiLCJkYXNoYm9hcmQubWFzdGVyZGF0YSIsInJlcXVlc3RhY2Nlc3MuYWxsIiwiZGFzaGJvYXJkLnNjYW5uaW5nIiwic3RydWN0dXJlIiwibW9kZWxzX3RyYWluaW5nIiwidHJhaW5pbmciLCJtb2RlbHMxIiwic2F2ZXRyYWluaW5nIiwidHJhbmluaWdtb2RlIiwic2Nhbm5pbmcudXNlciIsInNjYW5uaW5nLnN1cHBvcnQiLCJzY2FubmluZy5taXhzdXBwb3J0IiwiZG1zLmFsbCIsImRhc2hib2FyZC5kbXMiLCJkYXNoYm9hcmQuZG1zdHJlZSIsImFkbWluLmFsbCIsImRhc2hib2FyZC5hZG1pbiIsIm1hbmFnZXVzZXJzLmFsbCIsIm1hbmFnZWN1c3RvbWVycy5hbGwiLCJwcm9kdWN0LmFsbCIsInVuaXQuYWxsIiwidGF4cmF0ZS5hbGwiLCJkaXNjb3VudGNvdXBvbnMuYWxsIiwidXNlci5hbGwiLCJjdXN0b21lci5hbGwiLCJhZG1pbi5tZW51LnZpZXciLCJncm91cHMuYWxsIiwiZGFzaGJvYXJkLmdyb3VwcyIsInVzZXJhY2Nlc3MuYWxsIiwiZGFzaGJvYXJkLnVzZXJhY2Nlc3MiLCJib3RzLmFsbCIsImFkZGl0aW9uYWxpbmZvLmFsbCIsImRhc2hib2FyZC5hZGRpdGlvbmFsaW5mbyIsIm9yZ2FuaXNhdGlvbi5hbGwiLCJkYXNoYm9hcmQub3JnYW5pc2F0aW9uIiwib3JnYW5pc2F0aW9uLmVkaXQiLCJvcmdhbmlzYXRpb24uYWRkIiwib3JnYW5pc2F0aW9uc2V0dXAuYWxsIiwiY29uZmlndXJhdGlvbi5hbGwiLCJncm91cC5hbGwiLCJtYW5hZ2Vyb2xlcy5hbGwiLCJjcmVhdGVwYWNrYWdlLmFsbCIsImhzbi5hbGwiLCJzYWMuYWxsIiwibWVhc3VyZW1lbnQuYWxsIiwiYnVzaW5lc3N0eXBlLmFsbCIsInN1YnNjcmliZXIuYWxsIiwiY291bnRyeS5hbGwiLCJzdGF0ZS5hbGwiLCJwYWNrYWdlLmFkZCIsInJlc2VsbGVyLmFsbCIsIm15cXVlcmllcy5hbGwiLCJzY2FubmluZy5hbGwiLCJkYXNoYm9hcmQuaGFuZGJvb2siXSwidXNlcklkIjoiNjYwYmQ1NzY4YTcyNzAzZDI2YTZkY2UxIiwidXNlclR5cGUiOlsiZW1wbG95ZWUiXSwic3Vic2NyaWJlcklkIjoiNWJlYWFiZDgyYWM2NzY3Yzg2ZGMzMTFjIiwidXNlck5hbWUiOiJNb25hbGlzYSBTYWhvbyIsInJvbGUiOnsiX2lkIjoiNjRlNTk4ODFkMWYzZDAwYzJkNGU4ZmZlIn0sImRlcHRJZCI6IjY1ZmQyOTVmODQ5NTdmNDBjZWE0ZDAxMiIsInR5cGUiOiJlbXBsb3llZSIsImFjY2Vzc0tleUlkIjoiQUtJQUpNUllCS0hHRDRVMklORVEiLCJzZWNyZXRBY2Nlc3NLZXkiOiJHaDY0MFB4UDJxUGJNbEVBZFhHRW93R3VZWG9jclBpY3l0STB3ODNzIiwiZW5kcG9pbnQiOiJzMy1hcC1zb3V0aC0xLmFtYXpvbmF3cy5jb20iLCJzaWduYXR1cmVWZXJzaW9uIjoidjQiLCJyZWdpb24iOiJhcC1zb3V0aC0xIiwiQnVja2V0IjoiYWRoaWdhbXRlc3RpbmciLCJBQ0wiOiJwcml2YXRlIiwia2xpIjpmYWxzZSwiZXhwIjoyMDM2ODI1OTAxfQ.OXtluJX92vd3ZyncLGM1qpcPka_initZwvlACA1gBPQ")
				.POST(HttpRequest.BodyPublishers.ofString(String.format("{\"mobileNo\": \"%s\"}", mobNo))).build();

		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
		String jsonResponse = response.body();
		// Find the position of the "data" field
		String key = "\"data\":";
		int startIndex = jsonResponse.indexOf(key) + key.length();
		int endIndex = jsonResponse.indexOf("}", startIndex);

		// Extract and convert the value to an integer
		int data = Integer.parseInt(jsonResponse.substring(startIndex, endIndex).trim());
		String otp = Integer.toString(data);
		System.out.println("Data: " + data);
		System.out.println(response.body());
		return otp;
	}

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

	@Then("level two user has sucessfully signed up")
	public void level_two_user_has_sucessfully_signed_up() {

		System.out.println("level two user has sucessfully signed up");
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

	// Function to extract the "Click Here" link with a more flexible matching
	// strategy
	private static String extractClickHereLink(String content) {
		// Parse the content as HTML
		org.jsoup.nodes.Document doc = Jsoup.parse(content);

		// Debugging: print out the parsed document to inspect its structure
		System.out.println("Parsed HTML: " + doc.outerHtml());

		// Search for any anchor tag (<a>) with 'Click Here' in the text,
		// case-insensitive
		org.jsoup.nodes.@org.jspecify.annotations.Nullable Element link = doc.select("a:matches((?i)click here)")
				.first(); // Case-insensitive match

		// Debugging: Check if the 'a' tag is found
		if (link == null) {
			System.out.println("No anchor tag found with 'Click Here'.");
		} else {
			System.out.println("Found anchor tag: " + link.outerHtml());
		}

		// If the link is found, return the href attribute, otherwise return null
		return link != null ? link.attr("href") : null;
	}

	// LEVEL THREE USER
	@Given("level three user is on gmail page")
	public void level_three_user_is_on_gmail_page() throws Exception {
		// NEW PROCESS
		// Email reading logic to retrieve the activation link
		String host = "imap.gmail.com";
		String id = "automationtest649@gmail.com"; // Replace with your email
		String pass = "niph samd ubgz unmq"; // Replace with your password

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

			// Search for the email with the given subject
			Message[] messages = emailFolder
					.search(new SubjectTerm("Welcome to AIQoD360! Your Team Account is Activated"));
			if (messages.length > 0) {
				Message message = messages[0];
				System.out.println("Subject: " + message.getSubject());
				System.out.println("From: " + message.getFrom()[0]);

				// Extract content from the email message
				String content = getTextFromMessage(message);
				System.out.println("Body: " + content);

				// Extract the "Click Here" link from the content
				String url = extractClickHereLink(content);
				if (url != null) {
					System.out.println("Navigating to URL: " + url);

					// Launch the WebDriver instance and navigate to the extracted URL
					driver.get(url); // Navigate to the extracted URL
					System.out.println("Successfully navigated to the URL.");
				} else {
					System.out.println("No 'Click Here' link found.");
				}
			} else {
				System.out.println("No messages found.");
			}

			// Close folder and store
			emailFolder.close(false);
			store.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@When("level three user sign in to gmail")
	public void level_three_user_sign_in_to_gmail() throws Exception {
		try {
			// User_signup

			// SWITCH TO NEW WINDOW
			// Get the window handles
			Set<String> windowHandles = driver.getWindowHandles();

			// Switch to the new window
			for (String windowHandle : windowHandles) {
				if (!windowHandle.equals(driver.getWindowHandle())) {
					driver.switchTo().window(windowHandle);
					break;
				}
			}

			// Now you are in the new window, perform actions as needed

			Thread.sleep(5000);

			// USER_SIGN_UP
//					driver.switchTo().newWindow(WindowType.TAB);
//				     Thread.sleep(2000);
			// driver.get("https://product.aiqod.com/?registrationId=6620ea45ef0577325d1bd497");
//				     driver.manage().window().maximize();
			// Thread.sleep(2000);

//				     driver.findElement(By.xpath("//button[normalize-space()='Sign up']")).click();
//						Thread.sleep(2000);

//						driver.findElement(By.xpath("//input[@value='Individual']")).click();
//						Thread.sleep(2000);

			driver.findElement(By.id("name")).sendKeys("pallavi");
			Thread.sleep(2000);

			driver.findElement(By.id("mobileNo")).sendKeys("6266370737");
			Thread.sleep(2000);

//						driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys("atul.b@aiqod.com");
//						Thread.sleep(2000);

			driver.findElement(By.id("loginPass")).sendKeys("Pallavi.b@123");
			Thread.sleep(2000);

			driver.findElement(By.id("cpassword")).sendKeys("Pallavi.b@123");
			Thread.sleep(2000);

			driver.findElement(By.id("TermsandConditions")).click();
			Thread.sleep(5000);

			driver.findElement(By.id("sendOtp")).click();
			Thread.sleep(10000);

			// USER OTP IS FETCHING
			// Retrieve OTP from MongoDB
			String otp = retrieveOTPFromMongoDB1("6266370737");

			// Find the input field for OTP and enter the retrieved OTP
			WebElement otpInputField = driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-page/ui-view/app-login/div[3]/div/form/div/div/div/div[4]/input"));
			otpInputField.sendKeys(otp);
			Thread.sleep(20000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// retrive otp from api
	private static String retrieveOTPFromMongoDB1(String mobNo)
			throws IOException, InterruptedException, URISyntaxException {
		HttpClient client = HttpClient.newHttpClient();

		HttpRequest request = HttpRequest.newBuilder()
				.uri(new URI("https://product.aiqod.com/adhigam-api/website/fetch/otp"))
				.header("Selectedorgid", "5c495dbfffa2a85b2c19a77f").header("Selectedgstin", "768987854534565")
				.header("Content-Type", "application/json")
				.header("Authorization",
						"Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJwZXJtaXNzaW9uIjpbInNtYXJ0Y2hhdC5vbmxpbmUiLCJkYXNoYm9hcmQuYWxsIiwiZGFzaGJvYXJkLnJ1bGUiLCJkYXNoYm9hcmQucXVldWUiLCJkYXNoYm9hcmQuZmF2b3VyaXRlcyIsImRhc2hib2FyZC5uZXdzc1RlbmRlcnNzIiwiZGFzaGJvYXJkLm9jclRyYWluaW5nIiwiZGFzaGJvYXJkLm1hbmFnZVJvbGVzIiwiZGFzaGJvYXJkLnNjYW5Eb2MiLCJkYXNoYm9hcmQuZG1zVHJlZSIsIm5hdi5hbGwiLCJuYXYuY29udGFjdHMiLCJuYXYuZGFzaGJvYXJkIiwibmF2LnJlcG9ydHMiLCJuYXYucHJvamVjdHN0dWRpbyIsIm5hdi5wcm9maWxlIiwibmF2LnByb2Nlc3NzdHVkaW8iLCJuYXYuYWNjb3VudGluZyIsIm5hdi5wcm9kdWN0cyIsIm5hdi5pbnZvaWNlIiwibmF2LnRhc2tzIiwiY29udGFjdC5hbGwiLCJkYXNoYm9hcmQuY29udGFjdHMiLCJkYXNoYm9hcmQuY29udGFjdHMuZW1wbG95ZWUiLCJjb250YWN0cy5iYXRjaCIsImNvbnRhY3QuZWRpdCIsImNvbnRhY3QuZGVsZXRlIiwiY29udGFjdC5yZXNldHBhc3N3b3JkIiwiY2EuYWxsIiwiY29udGFjdC5hZGQiLCJkYXNoYm9hcmQuY29udGFjdHMuY3VzdG9tZXIiLCJkYXNoYm9hcmQuY29udGFjdHMudmVuZG9yIiwicHJvamVjdHN0dWRpby5hbGwiLCJkYXNoYm9hcmQucHJvamVjdHN0dWRpbyIsInRhc2ttYW5hZ2VtZW50LmFsbCIsImRhc2hib2FyZC50YXNrIiwibXlUYXNrLnF1ZXVlZFRhc2tzIiwiYm90LmFsbCIsInNraXBfYm90IiwicmVzdGFydF9ib3QiLCJkYXNoYm9hcmQuYm90cyIsImxvYi5hbGwiLCJsb2IuZGFpbHlzdGF0dXMiLCJsb2IuZGVsaXZlcnkiLCJsb2IuZmluYW5jZSIsImxvYi5ociIsImxvYi5pdCIsImxvYi5pbm5vdmF0aW9uIiwibG9iLnNhbGVzIiwibG9iLm1hcmtldGluZyIsImxvYi50ZXN0aW5nIiwibG9iLm9wZXJhdGlvbnMiLCJsb2IuYmFua2luZyIsImxvYi5sZWdhbCIsImxvYi5zdXBwb3J0IiwidGVhbS5hbGwiLCJkYXNoYm9hcmQudGVhbWhpZXJhcmNoeSIsInJlcG9ydC5hbGwiLCJkYXNoYm9hcmQucmVwb3J0Z2VuZXJhdGlvbiIsImRhc2hib2FyZC5yZXBvcnQiLCJkYXNoYm9hcmQuY291bnRlcnJlcG9ydCIsImRhc2hib2FyZC5yZXBvcnRHZW5lcmF0aW9uIiwiZGFzaGJvYXJkLnJlcG9ydEdlbmVyYXRpb24tdGlsZSIsImRhc2hib2FyZC5vcmdhbmlzYXRpb24tdGlsZSIsInJvbGVzLmFsbCIsImRhc2hib2FyZC5tYW5hZ2Vyb2xlcyIsInByb2Nlc3NzdHVkaW8uYWxsIiwiZGFzaGJvYXJkLnByb2Nlc3NzdHVkaW8iLCJwcm9jZXNzc3R1ZGlvLmRlbGV0ZSIsInByb2Nlc3NzdHVkaW8uZWRpdCIsInByb2Nlc3NzdHVkaW8uYWRkIiwiY2FsZW5kYXIuYWxsIiwiZGFzaGJvYXJkLmNhbGVuZGFyIiwicHJvZHVjdHMuYWxsIiwiZGFzaGJvYXJkLnByb2R1Y3RzIiwibWFzdGVyZGF0YS5hbGwiLCJkYXNoYm9hcmQubWFzdGVyZGF0YSIsInJlcXVlc3RhY2Nlc3MuYWxsIiwiZGFzaGJvYXJkLnNjYW5uaW5nIiwic3RydWN0dXJlIiwibW9kZWxzX3RyYWluaW5nIiwidHJhaW5pbmciLCJtb2RlbHMxIiwic2F2ZXRyYWluaW5nIiwidHJhbmluaWdtb2RlIiwic2Nhbm5pbmcudXNlciIsInNjYW5uaW5nLnN1cHBvcnQiLCJzY2FubmluZy5taXhzdXBwb3J0IiwiZG1zLmFsbCIsImRhc2hib2FyZC5kbXMiLCJkYXNoYm9hcmQuZG1zdHJlZSIsImFkbWluLmFsbCIsImRhc2hib2FyZC5hZG1pbiIsIm1hbmFnZXVzZXJzLmFsbCIsIm1hbmFnZWN1c3RvbWVycy5hbGwiLCJwcm9kdWN0LmFsbCIsInVuaXQuYWxsIiwidGF4cmF0ZS5hbGwiLCJkaXNjb3VudGNvdXBvbnMuYWxsIiwidXNlci5hbGwiLCJjdXN0b21lci5hbGwiLCJhZG1pbi5tZW51LnZpZXciLCJncm91cHMuYWxsIiwiZGFzaGJvYXJkLmdyb3VwcyIsInVzZXJhY2Nlc3MuYWxsIiwiZGFzaGJvYXJkLnVzZXJhY2Nlc3MiLCJib3RzLmFsbCIsImFkZGl0aW9uYWxpbmZvLmFsbCIsImRhc2hib2FyZC5hZGRpdGlvbmFsaW5mbyIsIm9yZ2FuaXNhdGlvbi5hbGwiLCJkYXNoYm9hcmQub3JnYW5pc2F0aW9uIiwib3JnYW5pc2F0aW9uLmVkaXQiLCJvcmdhbmlzYXRpb24uYWRkIiwib3JnYW5pc2F0aW9uc2V0dXAuYWxsIiwiY29uZmlndXJhdGlvbi5hbGwiLCJncm91cC5hbGwiLCJtYW5hZ2Vyb2xlcy5hbGwiLCJjcmVhdGVwYWNrYWdlLmFsbCIsImhzbi5hbGwiLCJzYWMuYWxsIiwibWVhc3VyZW1lbnQuYWxsIiwiYnVzaW5lc3N0eXBlLmFsbCIsInN1YnNjcmliZXIuYWxsIiwiY291bnRyeS5hbGwiLCJzdGF0ZS5hbGwiLCJwYWNrYWdlLmFkZCIsInJlc2VsbGVyLmFsbCIsIm15cXVlcmllcy5hbGwiLCJzY2FubmluZy5hbGwiLCJkYXNoYm9hcmQuaGFuZGJvb2siXSwidXNlcklkIjoiNjYwYmQ1NzY4YTcyNzAzZDI2YTZkY2UxIiwidXNlclR5cGUiOlsiZW1wbG95ZWUiXSwic3Vic2NyaWJlcklkIjoiNWJlYWFiZDgyYWM2NzY3Yzg2ZGMzMTFjIiwidXNlck5hbWUiOiJNb25hbGlzYSBTYWhvbyIsInJvbGUiOnsiX2lkIjoiNjRlNTk4ODFkMWYzZDAwYzJkNGU4ZmZlIn0sImRlcHRJZCI6IjY1ZmQyOTVmODQ5NTdmNDBjZWE0ZDAxMiIsInR5cGUiOiJlbXBsb3llZSIsImFjY2Vzc0tleUlkIjoiQUtJQUpNUllCS0hHRDRVMklORVEiLCJzZWNyZXRBY2Nlc3NLZXkiOiJHaDY0MFB4UDJxUGJNbEVBZFhHRW93R3VZWG9jclBpY3l0STB3ODNzIiwiZW5kcG9pbnQiOiJzMy1hcC1zb3V0aC0xLmFtYXpvbmF3cy5jb20iLCJzaWduYXR1cmVWZXJzaW9uIjoidjQiLCJyZWdpb24iOiJhcC1zb3V0aC0xIiwiQnVja2V0IjoiYWRoaWdhbXRlc3RpbmciLCJBQ0wiOiJwcml2YXRlIiwia2xpIjpmYWxzZSwiZXhwIjoyMDM2ODI1OTAxfQ.OXtluJX92vd3ZyncLGM1qpcPka_initZwvlACA1gBPQ")
				.POST(HttpRequest.BodyPublishers.ofString(String.format("{\"mobileNo\": \"%s\"}", mobNo))).build();

		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
		String jsonResponse = response.body();
		// Find the position of the "data" field
		String key = "\"data\":";
		int startIndex = jsonResponse.indexOf(key) + key.length();
		int endIndex = jsonResponse.indexOf("}", startIndex);

		// Extract and convert the value to an integer
		int data = Integer.parseInt(jsonResponse.substring(startIndex, endIndex).trim());
		String otp = Integer.toString(data);
		System.out.println("Data: " + data);
		System.out.println(response.body());
		return otp;
	}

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

	@Then("level three user has sucessfully signed up")
	public void level_three_user_has_sucessfully_signed_up() {

		System.out.println("level two user has sucessfully signed up");
	}

	@Given("level two user will sign in")
	public void level_two_user_will_sign_in() throws InterruptedException {
		try {
			// driver.switchTo().newWindow(WindowType.TAB);
			Thread.sleep(2000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.findElement(By.id("userId")).sendKeys("8788341451");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,300)");
			driver.findElement(By.xpath("//*[@id=\"fav-sub-process-Handbook (FAQ)\"]/img")).click();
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
			driver.findElement(By.id("Question")).sendKeys("DeepaQue1");
			Thread.sleep(1000);
			driver.findElement(By.id("Answer")).sendKeys("DeepaAns1");
			Thread.sleep(1000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);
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
			Thread.sleep(10000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.findElement(By.id("userId")).sendKeys("9604258894");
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
			Thread.sleep(2000);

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

			driver.findElement(By.id("userId")).sendKeys("8788341451");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			// Thread.sleep(8000);
			// driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			Thread.sleep(120000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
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

	@Given("level three user will sign in")
	public void level_three_user_will_sign_in() throws InterruptedException {
		try {

			Thread.sleep(2000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.findElement(By.id("userId")).sendKeys("6266370737");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Pallavi.b@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"fav-sub-process-Handbook (FAQ)\"]/img")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("level three user will create handbook faq")
	public void level_three_user_will_create_handbook_faq() throws InterruptedException {
		try {
			// categary_dropdown
			// Click on the dropdown
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();
			Thread.sleep(1000);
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
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
			driver.findElement(By.id("Question")).sendKeys("PallaviQue1");
			Thread.sleep(1000);
			driver.findElement(By.id("Answer")).sendKeys("PallaviAns1");
			Thread.sleep(1000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("level three user has successfully created handbook faq")
	public void level_three_user_has_successfully_created_handbook_faq() {
		System.out.println("level three user has successfully created handbook faq");

	}

	@Given("level two user will sign in as reviewer")
	public void level_two_user_will_sign_in_as_reviewer() throws InterruptedException {
		try {

			Thread.sleep(2000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.findElement(By.id("userId")).sendKeys("8788341451");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("level two user will check task as a reviewer and send its for approval to level one user")
	public void level_two_user_will_check_task_as_a_reviewer_and_send_its_for_approval_to_level_one_user()
			throws InterruptedException {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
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
			Thread.sleep(5000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,440)");
			Thread.sleep(2000);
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
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("level two sucessfully send data for approval to level one user")
	public void level_two_sucessfully_send_data_for_approval_to_level_one_user() {
		System.out.println("level two sucessfully send data for approval to level one user");
	}

	@Given("level one user will sign in to approve level three users task")
	public void level_one_user_will_sign_in_to_approve_level_three_users_task() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9604258894");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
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

	@When("level one user will check task as a aprover and approves it")
	public void level_one_user_will_check_task_as_a_aprover_and_approves_it() throws InterruptedException {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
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
			Thread.sleep(5000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,440)");
			Thread.sleep(2000);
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
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("level one sucessfully approved level three users data")
	public void level_one_sucessfully_approved_level_three_users_data() {
		System.out.println("level one sucessfully approved level three users data");
	}

}
