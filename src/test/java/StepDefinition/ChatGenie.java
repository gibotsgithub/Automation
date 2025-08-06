package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ChatGenie {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public ChatGenie() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login for chatgenie")
	public void login_for_chatgenie() throws Exception {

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
			Thread.sleep(3000);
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

	@When("click on setup wizard for chatgenie")
	public void click_on_setup_wizard_for_chatgenie() throws InterruptedException {

		try {
			driver.findElement(By.id("SetupWizard_id")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("Show More_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[contains(text(),'Chat Plugin')]")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("click on chatlogin to copy code")
	public void click_on_chatlogin_to_copy_code() {

		try {
			driver.findElement(By.id("Chat Plugin_id")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click on copy code")
	public void click_on_copy_code() {

		try {
			driver.findElement(By.xpath("//div[@class='copy-code']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("successfully copied chatgenie code")
	public void successfully_copied_chatgenie_code() {
		System.out.println("successfully copied chatgenie code");
	}

	@Given("login for creating queAns chatgenie")
	public void login_for_creating_queAns_chatgenie() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click on chatGenie button")
	public void click_on_chatGenie_button() {
		try {
			driver.findElement(
					By.xpath("//div[@id='fav-process-Chat Genie']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("create QueAns for chatGenie")
	public void create_QueAns_for_chatGenie() throws InterruptedException {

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
			Thread.sleep(1000);
			driver.findElement(By.id("Description1")).sendKeys("Description");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(1000);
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
			driver.findElement(By.id("Question")).sendKeys("chatgeniefaq1");
			Thread.sleep(1000);
			driver.findElement(By.id("Answer")).sendKeys("chatgenieans1");
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on proceed button in chat genie form")
	public void click_on_proceed_button_in_chat_genie_form() {

		try {
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("successfully created chatgenie QueAns")
	public void successfully_created_chatgenie_QueAns() {
		System.out.println("successfully created chatgenie QueAns");

	}

	@Given("login for approving queAns chatgenie")
	public void login_for_approving_queAns_chatgenie() throws InterruptedException {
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

	@When("level one user click on my task for chatginie")
	public void level_one_user_click_on_my_task() throws InterruptedException {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("level one user will approve the chat faq by level two user")
	public void level_one_user_will_approve_the_faq_by_level_two_user() throws InterruptedException {
		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Chat FAQ'
			WebElement projectManagementDiv = queueTopDiv.findElement(By.xpath("//div[contains(text(), 'Chat FAQ')]"));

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

	@Given("login to chech faq in dms")
	public void login_to_chech_faq_in_dms() throws Exception {
		try {
			// DEEPA_LOGIN
			Thread.sleep(180000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click on dms")
	public void click_on_dms() throws InterruptedException {

		try {
			driver.findElement(By.xpath("//div[@title='Documents']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("click on chatgenie to check faq")
	public void click_on_chatgenie_to_check_faq() throws InterruptedException {

		try {
			driver.findElement(By.id("Chat-Genie")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("click on view button to check faq")
	public void click_on_view_button_to_check_faq() throws InterruptedException {

		try {
			driver.findElement(By.id("view0")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("successfully viewd created faq in DMS")
	public void successfully_viewd_created_faq_in_DMS() {
		System.out.println("successfully viewd created faq in DMS");
	}

//	@Given("login for asking que on copilot queAns chatgenie")
//	public void login_for_asking_que_on_copilot_queAns_chatgenie() throws Exception {
//		try {
//			// DEEPA_LOGIN
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("8788341451");
//
//			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(2000);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//	}
//
//	@When("click on copilot for chat que")
//	public void click_on_copilot_for_chat_que() {
//
//		try {
//			driver.findElement(By.id("chatIcon")).click();
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//		}
//	}
//
//	@And("select chatginie option")
//	public void select_chatginie_option() {
//
//		try {
//			driver.findElement(By.xpath("//button[normalize-space()='Chat Genie']")).click();
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//		}
//
//	}
//
//	@And("ask a question in text box")
//	public void ask_a_question_in_text_box() throws InterruptedException {
//
//		try {
//			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("What is the answer of chatGenieQue1");
//			Thread.sleep(10000);
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//		}
//
//	}

	@Given("login to download created chatfaq")
	public void login_to_download_created_chatfaq() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on dms to download chat faq")
	public void click_on_dms_to_download_chat_faq() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//div[@title='Documents']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("select chatgenie to download the chatfaq")
	public void select_chatgenie_to_download_the_chatfaq() throws InterruptedException {
		try {
			driver.findElement(By.id("Chat-Genie")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("click on download button to download chatfaq")
	public void click_on_download_button_to_download_chatfaq() throws InterruptedException {
		try {
			driver.findElement(By.id("downloadDoc0")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully downloaded the chatfaq")
	public void successfully_downloaded_the_chatfaq() {
		System.out.println("successfully downloaded the chatfaq");
	}

	@Given("login to delete chatfaq from dms")
	public void login_to_delete_chatfaq_from_dms() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on dms to delete chat faq")
	public void click_on_dms_to_delete_chat_faq() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//div[@title='Documents']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("select chatgenie from dms")
	public void select_chatgenie_from_dms() throws InterruptedException {
		try {
			driver.findElement(By.id("Chat-Genie")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("click on delete icon")
	public void And_click_on_delete_icon() throws InterruptedException {
		try {
			driver.findElement(By.id("delete0")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Given("login to check error msg when sub cat not filled")
	public void login_to_check_error_msg_when_sub_cat_not_filled() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on chat genie to check err msg")
	public void click_on_chat_genie_to_check_err_msg() {
		try {
			driver.findElement(
					By.xpath("//div[@id='fav-process-Chat Genie']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("deleberately dont select sub cat field")
	public void deleberately_dont_select_sub_cat_field() throws InterruptedException {
		try {
			driver.findElement(By.id("Question")).sendKeys("ChatGenieQue1");
			Thread.sleep(5000);
			driver.findElement(By.id("Answer")).sendKeys("ChatGenieAns1");
			Thread.sleep(5000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Then("successfully checked the err msg")
	public void successfully_checked_the_err_msg() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		try {
			WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@id='toast-container']//div[contains(@class, 'toast-message')]")));
			String errorText = errorMessage.getText();
			System.out.println("Error Message: " + errorText);

			if (errorText.equals("Please fill all mandatory fields, in Correct format")) {
				System.out.println("Test passed: Correct error message displayed.");
			} else {
				System.out.println("Test failed: Incorrect error message.");
				Assert.fail("Incorrect error message displayed: " + errorText);
			}
		} catch (Exception e) {
			System.out.println("No error message appeared or it disappeared before we could find it.");
			Assert.fail("Error message was expected but not found!");
		}
	}

	@Given("login to check close btn working")
	public void login_to_check_close_btn_working() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click chatgenie to chk cls btn")
	public void click_chatgenie_to_chk_cls_btn() {
		try {
			driver.findElement(
					By.xpath("//div[@id='fav-process-Chat Genie']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click on close btn")
	public void click_on_close_btn() throws InterruptedException {
		try {
			driver.findElement(By.id("closecp_id")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Given("login to check add new clickable")
	public void login_to_check_add_new_clickable() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click chat genie to check add new btn")
	public void click_chat_genie_to_check_add_new_btn() {
		try {
			driver.findElement(
					By.xpath("//div[@id='fav-process-Chat Genie']//div//a[@class='tile tile-padding default']"))
					.click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click add new btn")
	public void click_add_new_btn() throws InterruptedException {
		try {

			// Click on the dropdown
			WebElement dropdown = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown.click();

			Thread.sleep(2000);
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
				// If the project does not exist, add a new one
				wait.until(ExpectedConditions.elementToBeClickable(
						By.xpath("//button[@class='mat-focus-indicator addbtn addbtncs mat-button mat-button-base']")))
						.click();
				Thread.sleep(1000);
			}
			Thread.sleep(1000);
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
				Thread.sleep(1000);
				
			}
			
			driver.findElement(By.id("Question")).sendKeys("ChatGenieQue21");
			Thread.sleep(1000);
			driver.findElement(By.id("Answer")).sendKeys("ChatGenieAns21");
			Thread.sleep(1000);

			// click add new
			driver.findElement(By.id("add_new_id")).click();
			Thread.sleep(5000);

			// second chat que

			// categary_dropdown
			Thread.sleep(1000);

			// Click on the dropdown
			WebElement dropdown1 = driver.findElement(By.xpath(
					"/html/body/modal-container/div/div/div/div[2]/div/app-additional-info/div/form/div[1]/div[1]/div/div/app-dropdown-select-new/ng-select/div/div/div[2]"));
			dropdown1.click();

			Thread.sleep(2000);
			// Type in the input
			WebElement searchInput1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			searchInput1.sendKeys("cat");
			Thread.sleep(1000);

			try {
				// Try selecting the existing option
				WebElement existingOption = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(), 'cat')]")));
				existingOption.click();
			} catch (Exception e) {
				   // Option not found, click on "Add" or similar fallback button
		        WebElement addNewOption = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")
		        ));
		        addNewOption.click();
			}
			Thread.sleep(1000);
			
			// subcat_dropdown
			Thread.sleep(1000);
			WebElement subCatDropdown1 = driver.findElement(By.xpath("//*[@id='SubCategory']/ng-select/div/div/div[2]"));
			subCatDropdown1.click();
			Thread.sleep(1000);
			
			WebElement subCatInput1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@aria-expanded='true']//input[@type='text']")));
			String subCatValue1 = "subCat";
			subCatInput1.sendKeys(subCatValue1);
			Thread.sleep(1000);
			try {
				// Try to select existing subcategory
				WebElement subCatOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//div[@role='option']//span[contains(text(), 'subCat')]")));
				subCatOption.click();
			} catch (Exception e1) {
				// Click on Add New option if subcategory doesn't exist
				WebElement addSubCat = wait.until(
						ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addSubCat.click();
				
			}
			
			Thread.sleep(1000);
			driver.findElement(By.id("Question")).sendKeys("ChatGenieQue21");
			Thread.sleep(1000);
			driver.findElement(By.id("Answer")).sendKeys("ChatGenieAns21");
			Thread.sleep(1000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

	}

	@Given("login to revise a chat faq")
	public void login_to_revise_a_chat_faq() throws Exception {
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

	@When("click my task to revise")
	public void click_my_task_to_revise() throws Exception {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("revise the task")
	public void revise_the_task() throws Exception {

		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Chat FAQ'
			WebElement projectManagementDiv = queueTopDiv.findElement(By.xpath("//div[contains(text(), 'Chat FAQ')]"));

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
			// driver.findElement(By.xpath("drpVal-Action")).click();
			Thread.sleep(2000); // button[@title='Revise']
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-process-container/ui-view/app-new-task-list/div[1]/app-timeline-view/div[2]/div/div[1]/manual-bot/div/div/div/div/div/div/div[2]/div[2]/app-additional-info/div/form/div[1]/div/div/app-dropdown-select/div/span/div/div/div/input"))
//					.sendKeys("Approved");
//			Thread.sleep(2000);
			// driver.findElement(By.xpath("//span[normalize-space()='Approved']")).click();
			// Thread.sleep(2000); // span[normalize-space()='Approved']
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login to check revised que in my task")
	public void login_to_check_revised_que_in_my_task() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click on my task to check revised que")
	public void click_on_my_task_to_check_revised_que() throws Exception {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("send back revised task for approval")
	public void send_back_revised_task_for_approval() throws Exception {
		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Chat FAQ'
			WebElement projectManagementDiv = queueTopDiv.findElement(By.xpath("//div[contains(text(), 'Chat FAQ')]"));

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

	@Given("Approver login to reject chat faq")
	public void Approver_login_to_reject_chat_faq() throws Exception {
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

	@When("click my task to refuse chatque")
	public void click_my_task_to_refuse_chatque() throws Exception {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("select reject dropdown")
	public void select_reject_dropdown() throws Exception {
		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Chat FAQ'
			WebElement projectManagementDiv = queueTopDiv.findElement(By.xpath("//div[contains(text(), 'Chat FAQ')]"));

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
			input.sendKeys("Reject");
			Thread.sleep(500);

			WebElement option = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Reject']")));
			option.click();
			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("reject the task")
	public void reject_the_task() {
		System.out.println("reject the task");
	}

	@Given("user login to ask que in chatgenie copilot")
	public void user_login_to_ask_que_in_chatgenie_copilot() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click on make a wish icon")
	public void click_on_make_a_wish_icon() throws InterruptedException {

		try {
			driver.findElement(By.id("chattoggle")).click();
			Thread.sleep(2000);
//			driver.findElement(By.id("name")).sendKeys("xyz");
//			Thread.sleep(2000);
//			driver.findElement(By.id("mobile")).sendKeys("8788341451");
//			Thread.sleep(2000);
//			driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
//			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("type your que in input box")
	public void type_your_que_in_input_box() throws InterruptedException {

		try {
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("pricing of chatgenie");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(2000);
			// JavascriptExecutor jse = (JavascriptExecutor) driver;
			// jse.executeScript("document.querySelector('#myId').scrollTop=260");
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("verify your answer")
	public void verify_your_answer() {
		try {
//			// Locate the paragraph using an XPath expression
//			WebElement paragraph = driver
//					.findElement(By.xpath("//p[normalize-space()='ChatGenie provides 0.5 GB of free storage.']"));
//
//			// Extract the text from the located element
//			String paragraphText = paragraph.getText();
//
//			// Print the extracted text
//			System.out.println("Extracted text: " + paragraphText);
//
//			// Store the extracted text in a variable
//			String extractedText = paragraphText;
//			// Define the substring to check
//			String substring = "ChatGenie provides 0.5 GB of free storage.";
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
			// Locate the element containing the paragraph text
//		    WebElement paragraph = driver.findElement(By.xpath(
//		        "(//div[@class='htmlCode ng-tns-c59-0 bot-msg ng-star-inserted'])[1]"));
//
//		    // Extract the text from the located element
//		    String paragraphText = paragraph.getText().trim();
//		    System.out.println("Extracted text: " + paragraphText);
//
//		    // Define expected substrings
//		    String expectedSubstring1 = "FREE";
//		    String expectedSubstring2 = "1890";
//
//		    // ✅ Assert if either one of the expected substrings is present
//		    Assert.assertTrue(
//		        paragraphText.contains(expectedSubstring1) || paragraphText.contains(expectedSubstring2)
//		    );
//
//		    System.out.println("✅ Test Passed: Paragraph contains either 'FREE' or '1890'.");
			List<WebElement> messageDivs = driver.findElements(By.xpath("//div[contains(@class, 'bot-msg')]"));

			// Check that there are at least 2 messages to avoid IndexOutOfBoundsException
			String paragraphText = "";
			if (messageDivs.size() >= 2) {
				// Get the second last one
				WebElement secondLastMessage = messageDivs.get(messageDivs.size() - 1);

				// Get the text
				paragraphText = secondLastMessage.getText().trim();

				System.out.println("Second last bot message: " + paragraphText);
			} else {
				System.out.println("Less than 2 messages found.");
			}

			// Extract the text from the located element
			// String paragraphText = messageText.getText().trim();
			System.out.println("Extracted text: " + paragraphText);

			// Define expected substrings
			String expectedSubstring3 = "Free";
			String expectedSubstring4 = "free";
			String expectedSubstring1 = "FREE";
			String expectedSubstring2 = "1890";

			// ✅ Assert if either one of the expected substrings is present
			Assert.assertTrue(paragraphText.contains(expectedSubstring1) || paragraphText.contains(expectedSubstring2)
					|| paragraphText.contains(expectedSubstring4) || paragraphText.contains(expectedSubstring3));

			System.out.println("✅ Test Passed: Paragraph contains either 'FREE' or '0.5'.");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully verified the ans")
	public void successfully_verified_the_ans() {

		System.out.println("successfully verified the ans");
	}

	// without que mark
	@Given("user login to ask que without que mark in chatgenie copilot")
	public void user_login_to_ask_que_without_que_mark_in_chatgenie_copilot() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click on make a wish icon to check without que mark")
	public void click_on_make_a_wish_icon_to_check_without_que_mark() throws InterruptedException {

		try {
			driver.findElement(By.id("chattoggle")).click();
			Thread.sleep(2000);
//			driver.findElement(By.id("name")).sendKeys("xyz");
//			Thread.sleep(2000);
//			driver.findElement(By.id("mobile")).sendKeys("8788341451");
//			Thread.sleep(2000);
//			driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
//			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("type your que without que mark in input box")
	public void type_your_que_without_que_mark_in_input_box() throws InterruptedException {

		try {
			driver.findElement(By.id("btn-input-smart-chat"))
					.sendKeys("how much free storage does chatgenie providing");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(2000);
			// JavascriptExecutor jse = (JavascriptExecutor) driver;
			// jse.executeScript("document.querySelector('#myId').scrollTop=260");
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("verify your answer for without que mark")
	public void verify_your_answer_for_without_que_mark() {
		try {
//			// Locate the paragraph using an XPath expression
//			WebElement paragraph = driver
//					.findElement(By.xpath("//p[normalize-space()='ChatGenie provides 0.5 GB of free storage.']"));
//
//			// Extract the text from the located element
//			String paragraphText = paragraph.getText();
//
//			// Print the extracted text
//			System.out.println("Extracted text: " + paragraphText);
//
//			// Store the extracted text in a variable (if needed for further use)
//			String extractedText = paragraphText;
//			// Define the substring to check
//			String substring = "ChatGenie provides 0.5 GB of free storage.";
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
			// Locate the element containing the paragraph text
//		    WebElement paragraph = driver.findElement(By.xpath(
//		        "(//div[@class='htmlCode ng-tns-c59-0 bot-msg ng-star-inserted'])[1]"));
			// Find all bot message divs
			List<WebElement> messageDivs = driver.findElements(By.xpath("//div[contains(@class, 'bot-msg')]"));

			// Check that there are at least 2 messages to avoid IndexOutOfBoundsException
			String paragraphText = "";
			if (messageDivs.size() >= 2) {
				// Get the second last one
				WebElement secondLastMessage = messageDivs.get(messageDivs.size() - 1);

				// Get the text
				paragraphText = secondLastMessage.getText().trim();

				System.out.println("Second last bot message: " + paragraphText);
			} else {
				System.out.println("Less than 2 messages found.");
			}

			// Extract the text from the located element
			// String paragraphText = messageText.getText().trim();
			System.out.println("Extracted text: " + paragraphText);

			// Define expected substrings
			String expectedSubstring3 = "Free";
			String expectedSubstring4 = "free";
			String expectedSubstring1 = "FREE";
			String expectedSubstring2 = "0.5";

			// ✅ Assert if either one of the expected substrings is present
			Assert.assertTrue(paragraphText.contains(expectedSubstring1) || paragraphText.contains(expectedSubstring2)
					|| paragraphText.contains(expectedSubstring4) || paragraphText.contains(expectedSubstring3));

			System.out.println("✅ Test Passed: Paragraph contains either 'FREE' or '0.5'.");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully verified the ans for without que mark")
	public void successfully_verified_the_ans_for_without_que_mark() {

		System.out.println("successfully verified the ans for without que mark");
	}

	// ask que by changing language
	@Given("user login to ask by changing language in chatgenie copilot")
	public void user_login_to_ask_by_changing_language_in_chatgenie_copilot() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click on make a wish icon to check by changing language")
	public void click_on_make_a_wish_icon_to_check_by_changing_language() throws InterruptedException {

		try {
			driver.findElement(By.id("chattoggle")).click();
			Thread.sleep(5000);
//			driver.findElement(By.id("name")).sendKeys("xyz");
//			Thread.sleep(2000);
//			driver.findElement(By.id("mobile")).sendKeys("8788341451");
//			Thread.sleep(2000);
//			driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
//			Thread.sleep(2000);
			try {
				// Locate the <select> element
				WebElement languageDropdown = driver
						.findElement(By.xpath("//select[contains(@class,'custom-select')]"));

				// Create a Select object
				Select select = new Select(languageDropdown);

				// Select by value
				select.selectByValue("mr-IN");

				// Optionally, verify selected option
				WebElement selectedOption = select.getFirstSelectedOption();
				System.out.println("✅ Selected language: " + selectedOption.getText());

			} catch (Exception e) {
				e.printStackTrace();
				throw e;
			}

			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("type your que by changing language in input box")
	public void type_your_que_by_changing_language_in_input_box() throws InterruptedException {

		try {
			driver.findElement(By.id("btn-input-smart-chat")).sendKeys("चॅटजेनीची किंमत काय आहे?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(2000);
			// JavascriptExecutor jse = (JavascriptExecutor) driver;
			// jse.executeScript("document.querySelector('#myId').scrollTop=260");
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("verify your answer for by changing language")
	public void verify_your_answer_for_by_changing_language() {
		try {
//			// Locate the paragraph using an XPath expression
//			WebElement paragraph = driver
//					.findElement(By.xpath("//p[contains(text(),'चॅटजेनी ०.५ जीबी मोफत स्टोरेज प्रदान करते.')]"));
//
//			// Extract the text from the located element
//			String paragraphText = paragraph.getText();
//
//			// Print the extracted text
//			System.out.println("Extracted text: " + paragraphText);
//
//			// Store the extracted text in a variable (if needed for further use)
//			String extractedText = paragraphText;
//			// Define the substring to check
//			String substring = "चॅटजेनी ०.५ जीबी मोफत स्टोरेज प्रदान करते.";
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
			// Locate the element containing the paragraph text
//		    WebElement paragraph = driver.findElement(By.xpath(
//		        "(//div[@class='htmlCode ng-tns-c59-0 bot-msg ng-star-inserted'])[1]"));
//
//		    // Extract the text from the located element
//		    String paragraphText = paragraph.getText().trim();
//		    System.out.println("Extracted text: " + paragraphText);
//
//		    // Define expected substrings
//		    String expectedSubstring1 = "मोफत";
//		    String expectedSubstring2 = "१८९०";
//
//		    // ✅ Assert if either one of the expected substrings is present
//		    Assert.assertTrue(
//		        paragraphText.contains(expectedSubstring1) || paragraphText.contains(expectedSubstring2)
//		    );
//
//		    System.out.println("✅ Test Passed: Paragraph contains either 'FREE' or '1890'.");
			List<WebElement> messageDivs = driver.findElements(By.xpath("//div[contains(@class, 'bot-msg')]"));

			// Check that there are at least 2 messages to avoid IndexOutOfBoundsException
			String paragraphText = "";
			if (messageDivs.size() >= 2) {
				// Get the second last one
				WebElement secondLastMessage = messageDivs.get(messageDivs.size() - 1);

				// Get the text
				paragraphText = secondLastMessage.getText().trim();

				System.out.println("Second last bot message: " + paragraphText);
			} else {
				System.out.println("Less than 2 messages found.");
			}

			// Extract the text from the located element
			// String paragraphText = messageText.getText().trim();
			System.out.println("Extracted text: " + paragraphText);

			// Define expected substrings
			String expectedSubstring3 = "मोफत";
			String expectedSubstring4 = "१८९०";
			String expectedSubstring1 = "किंमत";
			String expectedSubstring2 = " रुपये ";

			// ✅ Assert if either one of the expected substrings is present
			Assert.assertTrue(paragraphText.contains(expectedSubstring1) || paragraphText.contains(expectedSubstring2)
					|| paragraphText.contains(expectedSubstring4) || paragraphText.contains(expectedSubstring3));

			System.out.println("✅ Test Passed: Paragraph contains either 'FREE' or '0.5'.");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully verified the ans for by changing language")
	public void successfully_verified_the_ans_for_by_changing_language() {

		System.out.println("successfully verified the ans for by changing language");
	}

	// check link
	@Given("user login to verify link in chatgenie copilot")
	public void user_login_to_verify_link_in_chatgenie_copilot() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");

			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click on make a wish icon to check link")
	public void click_on_make_a_wish_icon_to_check_link() throws InterruptedException {

		try {
			driver.findElement(By.id("chattoggle")).click();
			Thread.sleep(2000);
//			driver.findElement(By.id("name")).sendKeys("xyz");
//			Thread.sleep(2000);
//			driver.findElement(By.id("mobile")).sendKeys("8788341451");
//			Thread.sleep(2000);
//			driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
//			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("type your que in input box to check link")
	public void type_your_que_in_input_box_to_check_link() throws InterruptedException {

		try {
			driver.findElement(By.id("btn-input-smart-chat"))
					.sendKeys("how much free storage does chatgenie providing?");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			// Thread.sleep(2000);
			// JavascriptExecutor jse = (JavascriptExecutor) driver;
			// jse.executeScript("document.querySelector('#myId').scrollTop=260");
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("click the link")
	public void click_the_link() throws Exception {
		try {

//		driver.findElement(By.xpath("//a[contains(text(),'https://product-fs.aiqod.com/handbook/File19478881')]")).click();
//		Thread.sleep(5000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully verified the link")
	public void successfully_verified_the_link() {

		System.out.println("successfully verified the link");
	}

	@Given("checking chatgenie response from different site")
	public void subscriber_login_for_help_tour_production() throws Exception {
		try {
			driver.get("https://demoaiqod.great-site.net/?i=3");
			driver.findElement(By.id("chattoggle")).click();
			driver.findElement(By.id("name")).sendKeys("abc");
			driver.findElement(By.id("mobile")).sendKeys("1234567890");
			driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
			driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
			driver.findElement(By.id("btn-input-smart-chat"))
					.sendKeys("Are Acimol and Acimol-Forte suitable for menstrual pain?");
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(20000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("verify the ans given by chatgenie")
	public void verify_the_ans_given_by_chatgenie() {
		try {

			// Wait for the specific response element to be present
			WebElement responseElement = wait.until(
					ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(text(),'Menstrual')]")));

			// Extract the response text
			String responseText = responseElement.getText();

			// Define the expected key portion of the response
			String expectedKeyText = "Menstrual";

			// Validate the response text using partial matching
			if (responseText.contains(expectedKeyText)) {
				System.out.println("Response validation passed!");
			} else {
				// Log the failure details
				System.out.println("Response validation failed!");
				System.out.println("Actual Response: " + responseText);

				// Throw an exception to fail the scenario
				throw new AssertionError("Response validation failed! Expected text not found in the response.");
			}

		} catch (Exception e) {
			// Handle any exceptions and print the stack trace
			e.printStackTrace();
			throw e;
		}
	}

//		 try {
//	   
//
//	            // Wait for the specific response element to be present
//	            WebElement responseElement = wait.until(ExpectedConditions.presenceOfElementLocated(
//	                By.xpath("//p[contains(text(),'PG MAX offers a variety of safety products including safety helmets')]")
//	            ));
//
//	            // Extract the response text
//	            String responseText = responseElement.getText();
//
//	            // Define the expected key portion of the response
//	            String expectedKeyText = "PG MAX offers a variety of safety products including safety helmets";
//                 System.out.println(responseText);
//	            // Validate the response text using partial matching
//	            if (responseText.contains(expectedKeyText)) {
//	                System.out.println("Response validation passed!");
//	            } else {
//	                System.out.println("Response validation failed!");
//	                System.out.println("Actual Response: " + responseText);
//	            }
//
//	        } catch (Exception e) {
//	       
//	            e.printStackTrace();
//	            throw e;
//	        } 
}
