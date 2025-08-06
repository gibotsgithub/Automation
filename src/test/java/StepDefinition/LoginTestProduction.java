package StepDefinition;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import javax.mail.BodyPart;
import javax.mail.Flags.Flag;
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

public class LoginTestProduction {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public LoginTestProduction() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

//	// MongoDB connection string
//	String connectionString = " mongodb://clone:clone1@103.58.164.118:27017/adb";
//
//	// Create a MongoClient
//	MongoClient mongoClient = MongoClients.create(connectionString);
//
//	// Connect to the database
//	MongoDatabase database = mongoClient.getDatabase("prod-DB");
//	MongoCollection<Document> collection = database.getCollection("otps");

	// gmails deletion here
	@Given("delete gmails for production sanity")
	public void userCleansMultipleGmailAccounts() {
		String host = "imap.gmail.com";

		Map<String, String> emailAccounts = new HashMap<>();
		emailAccounts.put("automationtest647@gmail.com", "zwwn yiql mlvg blll");
		emailAccounts.put("collabproautomation@gmail.com", "puit bnlx cvoz dion");
		emailAccounts.put("automationtest648@gmail.com", "ccqh fflw erqc zobi");
		emailAccounts.put("automationtest649@gmail.com", "niph samd ubgz unmq");

		Properties properties = new Properties();
		properties.put("mail.imap.ssl.enable", "true");
		properties.put("mail.imap.host", host);
		properties.put("mail.imap.port", "993");
		properties.put("mail.imap.ssl.trust", "*"); // <--- Add this

		for (Map.Entry<String, String> account : emailAccounts.entrySet()) {
			String email = account.getKey();
			String password = account.getValue();

			try {
				Session emailSession = Session.getInstance(properties);
				Store store = emailSession.getStore("imap");
				store.connect(email, password);

				System.out.println("📧 Connected to: " + email);

				// Do complete cleaning
				cleanInboxAndAllMailProperly(store);

				store.close();
				System.out.println("✅ Cleanup completed for: " + email);
				System.out.println("----------------------------------------------------");

			} catch (Exception e) {
				System.out.println("❌ Error cleaning account: " + email);
				e.printStackTrace();
			}
		}

		System.out.println("✅ All Gmail accounts cleaned successfully.");
	}

	public void cleanInboxAndAllMailProperly(Store store) {
		try {
			Folder inbox = store.getFolder("INBOX");
			if (inbox.exists()) {
				inbox.open(Folder.READ_WRITE);
				Message[] messages = inbox.getMessages();
				for (Message message : messages) {
					try {
						message.setFlag(Flag.DELETED, true);
					} catch (javax.mail.MessageRemovedException e) {
					}
				}
				inbox.close(true);
				System.out.println("✅ INBOX cleaned");
			}

			Folder allMail = store.getFolder("[Gmail]/All Mail");
			Folder trash = store.getFolder("[Gmail]/Trash");

			if (allMail.exists() && trash.exists()) {
				allMail.open(Folder.READ_WRITE);
				trash.open(Folder.READ_WRITE);

				Message[] allMessages = allMail.getMessages();
				if (allMessages.length > 0) {
					allMail.copyMessages(allMessages, trash);
					for (Message msg : allMessages) {
						try {
							msg.setFlag(Flag.DELETED, true);
						} catch (javax.mail.MessageRemovedException e) {
						}
					}
					allMail.close(true);
					System.out.println("✅ All Mail copied to Trash & marked deleted");

					// Optional: Clean Trash now
					Message[] trashMessages = trash.getMessages();
					for (Message msg : trashMessages) {
						try {
							msg.setFlag(Flag.DELETED, true);
						} catch (javax.mail.MessageRemovedException e) {
						}
					}
					trash.close(true);
					System.out.println("✅ Trash emptied");
				} else {
					allMail.close(false);
					trash.close(false);
					System.out.println("ℹ️ No messages found in All Mail");
				}
			} else {
				System.out.println("ℹ️ All Mail or Trash folder not found.");
			}

		} catch (Exception e) {
			System.out.println("❌ Error during full cleanup");
			e.printStackTrace();
		}
	}
	
	@Then("emails deleted succesufully")
	public void emails_deleted_succesufully() {
		try {
			System.out.println("emails are deleted");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	
	

	@Given("Admin is on the login page on production")
	public void i_am_on_the_login_page_production() {
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Maximize the browser window
			driver.manage().window().maximize();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("Admin enters valid username and password")
	public void Admin_will_enter_username_and_password_production() throws InterruptedException {
		try {
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("0558908908");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("@iqoD360@1000#");
		} catch (Exception e) {// A1000a!789 //@iqoD360@1000#
			e.printStackTrace();
			throw e;
		}
	}

	@And("Admin clicks the login button")
	public void Admin_will_click_the_login_button_production() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("Admin should be logged into the account successfully")
	public void Admin_should_be_logged_in_to_the_account_production() throws InterruptedException {
		try {
//			System.out.println("Admin logged in successfully");
			Thread.sleep(3000);
			jse.executeScript("window.scrollBy(0,900)");
			Thread.sleep(3000);
			Thread.sleep(3000);
			driver.findElement(By.id("ADMIN")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("Manange Users")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("searchElement")).sendKeys("Surbhi");
			Thread.sleep(5000);

			driver.findElement(By.id("userDelete")).click();
			Thread.sleep(3000);

			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	

	

	// subscriber_signup
	@Given("Subsriber is on home page production")
	public void Subsriber_is_on_home_page_production() throws InterruptedException {

		// driver.switchTo().newWindow(WindowType.TAB);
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
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("Subscriber will sign up production")
	public void sub_sign_up_production() throws Exception {
		try {
			driver.findElement(By.id("signUp")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("name")).sendKeys("Surbhi Raghuwanshi");
			Thread.sleep(2000);

			driver.findElement(By.id("mobileNo")).sendKeys("9689312755");
			Thread.sleep(2000);

			driver.findElement(By.id("emailId")).sendKeys("collabproautomation@gmail.com");
			Thread.sleep(2000);

			driver.findElement(By.id("loginPass")).sendKeys("Surbhi@123");
			Thread.sleep(2000);

			driver.findElement(By.id("cpassword")).sendKeys("Surbhi@123");
			Thread.sleep(2000);

			driver.findElement(By.id("TermsandConditions")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("sendOtp")).click();
			Thread.sleep(10000);

			// otp is fetching from Api

			String otp = retrieveOTPFromMongoDB("9689312755");
			// Thread.sleep(5000);
			// Find the input field for OTP and enter the retrieved OTP
			WebElement otpInputField = driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-page/ui-view/app-login/div[3]/div/form/div/div/div/div[4]/input"));
			otpInputField.sendKeys(otp);
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

//		try {
//
//			// Click on the sign-up button
//			driver.findElement(By.id("signUp")).click();
//
//			// Fill out the registration form
//			driver.findElement(By.id("name")).sendKeys("Surbhi Raghuwanshi");
//			driver.findElement(By.id("mobileNo")).sendKeys("9689312755");
//			driver.findElement(By.id("emailId")).sendKeys("collabproautomation@gmail.com");
//			driver.findElement(By.id("loginPass")).sendKeys("Surbhi@123");
//			driver.findElement(By.id("cpassword")).sendKeys("Surbhi@123");
//			driver.findElement(By.id("TermsandConditions")).click();
//
//			// Click the SEND OTP button
//			driver.findElement(By.id("sendOtp")).click();
//			// Thread.sleep(60000);
//			// Retry fetching OTP from MongoDB
//			String otp = null;
//			int maxRetries = 5; // Maximum number of retries
//			int retryInterval = 2000; // Interval between retries in milliseconds
//			int retries = 0;
//
//			while (retries < maxRetries) {
//				try {
//					otp = retrieveOTPFromMongoDB(); // Replace with your OTP retrieval logic
//					if (otp != null && !otp.isEmpty()) {
//						System.out.println("OTP retrieved: " + otp);
//						break; // Exit loop if OTP is successfully retrieved
//					}
//				} catch (Exception e) {
//					System.err.println("Error fetching OTP: " + e.getMessage());
//				}
//
//				retries++;
//				if (retries < maxRetries) {
//					System.out.println("Retrying OTP fetch (" + retries + "/" + maxRetries + ")...");
//					Thread.sleep(retryInterval);
//				} else {
//					throw new Exception("Failed to retrieve OTP after " + maxRetries + " attempts.");
//				}
//			}
//
//			// Wait for the OTP input field to be present
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//			WebElement otpInputField = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-page/ui-view/app-login/div[3]/form/div/div/div/div[4]/input"))); // Update
//																																		// XPath
//																																		// if
//																																		// necessary
//
//			// Enter the OTP
//			otpInputField.sendKeys(otp);
//
//			// Wait for the process to complete (if necessary)
//			Thread.sleep(5000);
//
//			System.out.println("Registration completed successfully!");
//
//		} catch (Exception e) {
//			System.err.println("An error occurred during the registration process: " + e.getMessage());
//			e.printStackTrace();
//		}
	}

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

	@Then("Subscriber Signed up successfully production")
	public void sub_sign_succ() {
		System.out.println("Subscriber signed up successfully");
	}

	// setup_wizard
	@Given("Subscriber will enter user name and password production")
	public void subscriber_will_enter_user_name_and_password_production() throws InterruptedException {
		// driver.switchTo().newWindow(WindowType.TAB);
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

			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9689312755");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("Subscriber will log in production")
	public void subscriber_will_log_in_production() throws InterruptedException {
		try {
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}

			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("Subscriber will create role production")
	public void subscriber_will_create_role_production() throws InterruptedException {
		try {
			driver.findElement(By.id("controlinp-org-name")).sendKeys("Surbhi pvt ltd");
			Thread.sleep(2000);

			driver.findElement(By.xpath(
					"//*[@id=\"forScroll\"]/accordion/accordion-group/div/div[2]/div/div[2]/app-dropdown-select/div/div/div/button/span[2]/span"))
					.click();
			Thread.sleep(2000);

			driver.findElement(By.id("inputTag-5")).sendKeys("Maharashtra");
			Thread.sleep(2000);

			driver.findElement(By.xpath("//span[@class='text'][normalize-space()='Maharashtra']")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@title='Select Option*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-3")).sendKeys("Cloud");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Cloud']")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("UpdateandNextOrg")).click();
			Thread.sleep(5000);

//			driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
//			Thread.sleep(5000);
			driver.findElement(By.id("rolename0")).sendKeys("super");

			Thread.sleep(2000);

			driver.findElement(By.id("rolelevel0")).sendKeys("1");
			Thread.sleep(2000);

			driver.findElement(By.id("Selectmultidrp-0roles")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("Selectmultidrp-0reports")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("saveRoles")).click();
			Thread.sleep(10000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,200)");

			driver.findElement(By.id("UpdateandNextRole")).click();
			Thread.sleep(5000);
			// Locate the div that has the horizontal scroll
			WebElement horizontalScrollElement = driver.findElement(By.cssSelector("div.arrow-steps.clearfix"));

			// Use JavaScript to scroll horizontally
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].scrollLeft += 1050;", horizontalScrollElement); // Scroll 200 pixels to the
																							// right
			Thread.sleep(3000);
			driver.findElement(By.id("User_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("Subscriber will create user production")
	public void subscriber_will_create_user_production() throws InterruptedException {
		try {

			driver.findElement(By.id("emailInput0")).sendKeys("automationtest647@gmail.com");
			Thread.sleep(2000);

//			driver.findElement(By.xpath("//button[@title='Select Department*']")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("inputTag-0")).sendKeys("IT");
//			Thread.sleep(3000);
//
//			driver.findElement(By
//					.xpath("//ul[@aria-expanded='true']//button[@class='addbtn0department'][normalize-space()='Add']"))
//					.click();
//			Thread.sleep(2000);

			// Locate and click on the dropdown button
			WebElement dropdownButton = driver.findElement(By.xpath("//button[@title='Select Department*']")); // Update
																												// locator
			dropdownButton.click();

			// Locate the input box inside the dropdown
			WebElement inputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputTag-0"))); // Update
																													// locator
			inputBox.sendKeys("IT");

			// Wait for the dropdown options to load
			Thread.sleep(2000); // Use WebDriverWait for a better approach if necessary

			// Check if the "IT" option exists in the dropdown
			boolean optionExists = driver.findElements(By.xpath("//span[normalize-space()='IT']")).size() > 0;

			if (optionExists) {
				// Select the "IT" option
				WebElement itOption = driver.findElement(By.xpath("//span[normalize-space()='IT']"));
				itOption.click();
			} else {
				// Click on the "Add New" button
				WebElement addNewButton = driver.findElement(By.xpath(
						"//ul[@aria-expanded='true']//button[@class='addbtn0department'][normalize-space()='Add']")); // Update
																														// locator
				addNewButton.click();
			}
			Thread.sleep(5000);
			driver.findElement(By.xpath("//button[@title='Select Roles*']")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("inputTag-1")).sendKeys("super");
			Thread.sleep(2000);

			driver.findElement(By.xpath("//span[normalize-space()='super']")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@title='Select superviser']")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("inputTag-2")).sendKeys("collabpro");
			Thread.sleep(2000);

			driver.findElement(By.xpath("//span[normalize-space()='collabproautomation@gmail.com']")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("Selectmultidrp-0process")).click();
			Thread.sleep(6000);

			driver.findElement(By.id("saveUsers0")).click();
			Thread.sleep(15000);
			driver.findElement(By.id("finishSetup")).click();
			Thread.sleep(10000);
//		       try {
//		            // Click on the "saveUsers0" button
//		            driver.findElement(By.id("saveUsers0")).click();
//
//		            // Create WebDriverWait with Duration
//		            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//		            // Wait until the "finishSetup" button is visible and clickable
//		            WebElement finishSetupButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("finishSetup")));
//
//		            // Click on the "finishSetup" button
//		            finishSetupButton.click();
//		            Thread.sleep(5000);
//
//		        } catch (Exception e) {
//		            e.printStackTrace();
//		            throw e;
//		        }

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("Subscriber done with the setup wizard production")
	public void subscriber_done_with_the_setup_wizard_production() {
		System.out.println("Subscriber successfully created role and user");
	}

	// Gmail_signup
	@Given("User will go on gmail page production")
	public void User_will_go_on_gmail_page_production() {
		// Email reading logic to retrieve the activation link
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

	@When("User will sign in gmail production")
	public void user_will_sign_in_gmail_production() throws Exception {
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

			driver.findElement(By.id("name")).sendKeys("Atul Bankar");
			Thread.sleep(2000);

			driver.findElement(By.id("mobileNo")).sendKeys("9604258894");
			Thread.sleep(2000);

//				driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys("atul.b@aiqod.com");
//				Thread.sleep(2000);

			driver.findElement(By.id("loginPass")).sendKeys("Atul.b@123");
			Thread.sleep(2000);

			driver.findElement(By.id("cpassword")).sendKeys("Atul.b@123");
			Thread.sleep(2000);

			driver.findElement(By.id("TermsandConditions")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("sendOtp")).click();
			Thread.sleep(10000);

			// USER OTP IS FETCHING
			// Retrieve OTP from MongoDB
			String otp = retrieveOTPFromMongoDB1("9604258894");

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
//		String connectionString = " mongodb://clone:clone1@103.58.164.118:27017/adb";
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
//		double mobileNumber = 9604258894.0;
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
//			
//		}
//
//		String otp1 = "" + otp;
//		return otp1;
//
//	}

	@Then("User signed up successfuly production")
	public void User_signed_up_successfuly_production() {
		System.out.println("user signed up successfully");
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

	// subscriber gmail verification

	@Given("Assignee will login in prod for verification")
	public void Assignee_will_login_in_prod_for_verification() throws InterruptedException {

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

			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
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

			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			// driver.findElement(By.id("CollabPro")).click();
			// driver.findElement(By.xpath("//div[@id='fav-process-Collab
			// Pro']//div//a[@class='tile tile-padding default']")).click();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("Assignee will click on collab pro for gmail verification")
	public void Assignee_will_click_on_collab_pro_for_gmail_verification() throws InterruptedException {
		try {
//		

			driver.findElement(By.id("Collab-Pro")).click();

			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("Email verification on prod")
	public void Email_verification_on_prod() throws InterruptedException {
		try {
			WebElement verifyEmailButton = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//span[normalize-space()='Verify Email ID Now']")));
			verifyEmailButton.click();

			Thread.sleep(60000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

//	@Given("Email verification on gmail inbox on prod")
//	public void Email_verification_on_gmail_inbox_on_prod() throws Exception {
//		// Email reading logic to retrieve the activation link
//		String host = "imap.gmail.com";
//		String id = "collabproautomation@gmail.com"; // Replace with your email
//		String pass = "puit bnlx cvoz dion"; // Replace with your password
//
//		Properties properties = new Properties();
//		properties.put("mail.imap.ssl.enable", "true"); // Enable SSL
//		properties.put("mail.imap.host", host);
//		properties.put("mail.imap.port", "993"); // Use port 993 for SSL
//
//		try {
//			// Email session setup
//			Session emailSession = Session.getInstance(properties);
//			Store store = emailSession.getStore("imap");
//			store.connect(id, pass);
//
//			// Open the inbox folder
//			Folder emailFolder = store.getFolder("INBOX");
//			emailFolder.open(Folder.READ_ONLY);
//
//			// Search for the email with the given subject
//			Message[] messages = emailFolder.search(new SubjectTerm("Verify your email address for AIQoD360"));
//			if (messages.length > 0) {
//				Message message = messages[0];
//				System.out.println("Subject: " + message.getSubject());
//				System.out.println("From: " + message.getFrom()[0]);
//
//				// Extract content from the email message
//				String content = getTextFromMessage(message);
//				System.out.println("Body: " + content);
//
//				// Extract the "Click Here" link from the content
//				String url = extractClickHereLink(content);
//				if (url != null) {
//					System.out.println("Navigating to URL: " + url);
//
//					// Launch the WebDriver instance and navigate to the extracted URL
//					driver.get(url); // Navigate to the extracted URL
//					System.out.println("Successfully navigated to the URL.");
//				} else {
//					System.out.println("No 'Click Here' link found.");
//				}
//			} else {
//				System.out.println("No messages found.");
//			}
//
//			// Close folder and store
//			emailFolder.close(false);
//			store.close();
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//	}
	// 2nd try
	@Given("Email verification on gmail inbox on prod")
	public void Email_verification_on_gmail_inbox_on_prod() throws Exception {
		String host = "imap.gmail.com";
		String id = "collabproautomation@gmail.com"; // Replace with your email
		String pass = "puit bnlx cvoz dion"; // Replace with your password

		Properties properties = new Properties();
		properties.put("mail.imap.ssl.enable", "true"); // Enable SSL
		properties.put("mail.imap.host", host);
		properties.put("mail.imap.port", "993"); // Use port 993 for SSL
		properties.put("mail.imap.ssl.trust", "*"); // <--- Add this
		// Email session setup
		Session emailSession = Session.getInstance(properties);
		Store store = emailSession.getStore("imap");
		store.connect(id, pass);

		Folder emailFolder = store.getFolder("INBOX");
		emailFolder.open(Folder.READ_ONLY); // Open inbox once at the start

		int maxRetries = 10; // Number of attempts to refresh
		boolean emailFound = false;

		for (int i = 0; i < maxRetries; i++) {
			// Force Gmail to refresh inbox
			emailFolder.close(false); // Close inbox before refreshing
			emailFolder.open(Folder.READ_ONLY); // Reopen in read-only mode

			// Search for the email
			Message[] messages = emailFolder.search(new SubjectTerm("Verify your email address for AIQoD360"));

			if (messages.length > 0) {
				emailFound = true;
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
					driver.get(url);
					System.out.println("Successfully navigated to the URL.");
				} else {
					System.out.println("No 'Click Here' link found.");
				}
				break;
			} else {
				System.out.println("Email not found, retrying... (" + (i + 1) + "/" + maxRetries + ")");
				Thread.sleep(60000);
			}
		}

		if (!emailFound) {
			System.out.println("Email not received after multiple attempts.");
		}

		// Close folder and store
		emailFolder.close(false);
		store.close();
	}

	@Then("Email verification on gmail inbox on prod successfull")
	public void Email_verification_on_gmail_inbox_on_prod_successfull() {
		System.out.println("Email verification on gmail inbox on prod successfull");
	}

}
