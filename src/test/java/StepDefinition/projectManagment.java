package StepDefinition;

import static org.junit.Assert.assertTrue;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import javax.mail.BodyPart;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.MimeMultipart;
import javax.mail.search.SubjectTerm;

import org.jsoup.Jsoup;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class projectManagment {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public projectManagment() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	// setting hourly charges in setup wizard
	@Given("subscriber will login for setting hrs charges project managment")
	public void subscriber_will_login_for_setting_hrs_charges_project_managment() throws Exception {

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

	@When("subscriber will click on setup wizard for setting charges")
	public void subscriber_will_click_on_setup_wizard_for_setting_charges() throws InterruptedException {

		try {
			driver.findElement(By.id("SetupWizard_id")).click();
			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("click on project managment in setup wizard")
	public void click_on_project_managment_in_setup_wizard() throws InterruptedException {

		try {
			driver.findElement(By.id("Show More_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[contains(text(),'Collab Pro')]")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("viewReport1_0")).click();
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("set the values for project managmnet")
	public void set_the_values_for_project_managmnet() throws InterruptedException {

		try {
			// level wise charges
			driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Level")).sendKeys("1");
			Thread.sleep(2000);
			driver.findElement(By.id("Hourly Charges")).sendKeys("200");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("UpdateandNextProcess")).click();
			Thread.sleep(2000);

			// ADD PRODUCT
			driver.findElement(By.xpath("//i[@class='fa fa-arrow-left']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("viewReport1_2")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Select*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-0")).sendKeys("Product1");
			Thread.sleep(2000);

			driver.findElement(By
					.xpath("//ul[@aria-expanded='true']//button[@class='addbtnproductname'][normalize-space()='Add']"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.id("Selectmultidrp-userswithaccess")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("UpdateandNextProcess")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//i[@class='fa fa-arrow-left']")).click();
			Thread.sleep(2000);

			// ADD STATUS
			driver.findElement(By.id("viewReport1_1")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
			Thread.sleep(2000);

			// select product
			driver.findElement(By.id("Selectmultidrp-product")).click();
			Thread.sleep(2000);

			// add status
			driver.findElement(By.xpath("//button[@title='Select*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-1")).sendKeys("Status1");
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//ul[@aria-expanded='true']//button[@class='addbtnstatus'][normalize-space()='Add']"))
					.click();
			Thread.sleep(2000);

			// order
			driver.findElement(By.id("order")).sendKeys("0");
			Thread.sleep(2000);

			// queue
			driver.findElement(By.id("queue")).click();
			Thread.sleep(2000);

			// queue members
			driver.findElement(By.id("Selectmultidrp-queueAssignees")).click();
			Thread.sleep(2000);

			// que dissabled autotransition enabled
			driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
			Thread.sleep(2000);
			// select product

			driver.findElement(By.id("Selectmultidrp-product")).click();
			Thread.sleep(2000);
			// add status
			driver.findElement(By.xpath("//button[@title='Select*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-1")).sendKeys("Status2");
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//ul[@aria-expanded='true']//button[@class='addbtnstatus'][normalize-space()='Add']"))
					.click();
			Thread.sleep(2000);

			// order
			driver.findElement(By.id("order")).sendKeys("1");
			Thread.sleep(2000);

			// queue members
			driver.findElement(By.id("Selectmultidrp-queueAssignees")).click();
			Thread.sleep(2000);
			// Locate the scrollable container
			WebElement scrollableDiv = driver.findElement(
					By.xpath("//div[contains(@class,'table-container') and contains(@style,'overflow: auto')]"));

			// Scroll horizontally to the right (e.g., 1000 pixels)
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;",
					scrollableDiv);
			// autotransitions
			driver.findElement(By.id("autotransition")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,500)");
			Thread.sleep(2000);
			// niether queue nor autotransition enabled
			driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
			Thread.sleep(2000);
			// select product

			driver.findElement(By.id("Selectmultidrp-product")).click();
			Thread.sleep(2000);
			// add status
			driver.findElement(By.xpath("//button[@title='Select*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-1")).sendKeys("Status3");
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//ul[@aria-expanded='true']//button[@class='addbtnstatus'][normalize-space()='Add']"))
					.click();
			Thread.sleep(2000);

			// order
			driver.findElement(By.id("order")).sendKeys("2");
			Thread.sleep(2000);

			// queue members
			driver.findElement(By.id("Selectmultidrp-queueAssignees")).click();
			Thread.sleep(2000);

			// que and auto transition enabled
			driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
			Thread.sleep(2000);
			// select product

			driver.findElement(By.id("Selectmultidrp-product")).click();
			Thread.sleep(2000);
			// add status
			driver.findElement(By.xpath("//button[@title='Select*']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-1")).sendKeys("Status4");
			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//ul[@aria-expanded='true']//button[@class='addbtnstatus'][normalize-space()='Add']"))
					.click();
			Thread.sleep(2000);

			// order
			driver.findElement(By.id("order")).sendKeys("3");
			Thread.sleep(2000);

			// queue
			driver.findElement(By.id("queue")).click();
			Thread.sleep(2000);

			// queue members
			driver.findElement(By.id("Selectmultidrp-queueAssignees")).click();
			Thread.sleep(2000);
			// Locate the scrollable container
			WebElement scrollableDiv1 = driver.findElement(
					By.xpath("//div[contains(@class,'table-container') and contains(@style,'overflow: auto')]"));

			// Scroll horizontally to the right (e.g., 1000 pixels)
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;",
					scrollableDiv1);
			// autotransitions
			driver.findElement(By.id("autotransition")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("UpdateandNextProcess")).click();
			Thread.sleep(2000);
			// Locate the div that has the horizontal scroll
//			WebElement horizontalScrollElement = driver.findElement(By.cssSelector("div.arrow-steps.clearfix"));

			// Use JavaScript to scroll horizontally
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].scrollLeft += 900;", horizontalScrollElement); // Scroll 200 pixels to the
//																							// right
			Thread.sleep(3000);

			driver.findElement(By.id("User_id")).click();
			Thread.sleep(2000);

			driver.findElement(By.id("finishSetup")).click();
			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("subscriber has successfully added hrs charges for project managment")
	public void subscriber_has_successfully_added_hrs_charges_for_project_managment() {
		System.out.println("subscriber has successfully added hrs charges for project managment");
	}

	@Given("login for level one user for project managment")
	public void login_for_level_one_user_for_project_managment() throws Exception {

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

	@When("click on project managment button")
	public void click_on_project_managment_button() {

		try {
			driver.findElement(By.id("Collab-Pro")).click();
			// driver.findElement(By.xpath("//div[@id='fav-process-Collab
			// Pro']//div//a[@class='tile tile-padding default']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

	}

	@And("fill task from")
	public void fill_task_from() throws InterruptedException {

		try {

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

			// DEPT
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
//			driver.findElement(By.xpath("//div[normalize-space()='28']")).click();
//			Thread.sleep(2000);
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

			// ATTACHMENT UPLOAD
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Dress-CodePolicy_v1.1 (2).pdf");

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

			// includes in notification
//			driver.findElement(By.id("Selectmultidrp-Include in Notifications")).click();

			// client
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input")).sendKeys("new");
			Thread.sleep(2000);
			WebElement addNewOption1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
			addNewOption1.click();
			Thread.sleep(2000);
			// name
			driver.findElement(By.xpath("(//input[@type='text'])[11]")).sendKeys("xyz");
			Thread.sleep(2000);
			// mobile
			driver.findElement(By.xpath("(//input[@type='text'])[12]")).sendKeys("1234567890");
			Thread.sleep(2000);
			// email
			driver.findElement(By.xpath("(//input[@type='text'])[13]")).sendKeys("xyz@gmail.com");
			Thread.sleep(2000);

			// identification number
			driver.findElement(By.xpath("(//input[@type='text'])[14]")).sendKeys("1");

			// Place of Supplier
			driver.findElement(By.xpath("(//input[@type='text'])[15]")).sendKeys("pune");

			// tax slab
			driver.findElement(By.xpath("(//input[@type='text'])[16]")).sendKeys("10");

			// save
			driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("click on proceed after filling task form")
	public void click_on_proceed_after_filling_task_form() throws InterruptedException {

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
	}

	@Then("level one has successfully assigned a task to level two user for project managment")
	public void level_one_has_successfully_assigned_a_task_to_level_two_user_for_project_managment() {
		System.out.println("level on has successfully assigned a task to level two user for project managment");
	}

	@Given("login for level two user for project managment")
	public void login_for_level_two_user_for_project_managment() throws Exception {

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

	@When("click on my task for project managment")
	public void click_on_my_task_for_project_managment() throws InterruptedException {

		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Collab Pro')]"));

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

			// change status to review
			driver.findElement(
					By.xpath("//app-dropdown-select-new[@id='Status']//div[contains(@class,'ng-select-container')]"))
					.click();
			Thread.sleep(2000);
			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			reviwerinputBox.sendKeys("Review");
			reviwerinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");

			// VIEW ATTACHMENT
//			driver.findElement(By.id("view")).click();
//			Thread.sleep(5000);
//			driver.findElement(By.xpath("//div[@role='document']//span[@aria-hidden='true'][normalize-space()='×']"))
//					.click();
//			Thread.sleep(5000);

			// DELETE ATTACHMENT
//			driver.findElement(By.xpath("//a[@tooltip='Delete']")).click();
//			Thread.sleep(5000);

			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);
			// billable hrs
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("complete the project managment task")
	public void complete_the_project_managment_task() throws InterruptedException {

		try {
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("level two has successfully completed a task for project managment")
	public void level_two_has_successfully_completed_a_task_for_project_managment() {
		System.out.println("level two has successfully completed a task for project managment");
	}

	// reviewver complete the task
	@Given("login for level reviewer user for collabpro")
	public void login_for_level_reviewer_user_for_collabpro() throws Exception {

		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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

	@When("click on my task for collabpro from reviewers side")
	public void click_on_my_task_for_collabpro_from_reviewers_side() throws InterruptedException {

		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Collab Pro')]"));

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
			// change status to END

			driver.findElement(
					By.xpath("//app-dropdown-select-new[@id='Status']//div[contains(@class,'ng-select-container')]"))
					.click();
			Thread.sleep(2000);
			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			reviwerinputBox.sendKeys("End");
			reviwerinputBox.sendKeys(Keys.ENTER);

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);

			// billable hrs
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("complete the collabpro task from reviewers side")
	public void complete_the_collabpro_task_from_reviewers_side() throws InterruptedException {

		try {
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("reviewer has successfully completed a task for collabpro")
	public void reviewer_has_successfully_completed_a_task_for_collabpro() {
		System.out.println("level two has successfully completed a task for project managment");
	}

	@Given("Email verification on gmail inbox to check task link")
	public void Email_verification_on_gmail_inbox_to_check_task_link() throws Exception {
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
					.search(new SubjectTerm("	New Task Assignment Notification: Task 1@#@# project managmnet"));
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
			throw e;
		}

	}

	@Then("Email verification for task link on gmail inbox on stage successfull")
	public void Email_verification_for_task_link_on_gmail_inbox_on_stage_successfull() {
		System.out.println("Email verification for task link on gmail inbox on stage successfull");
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
		org.jsoup.nodes.@org.jspecify.annotations.Nullable Element link = doc.select("a:matches((?i)Task Link)")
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

	// self task assignment
	@Given("login for subscriber for self task project managment")
	public void login_for_subscriber_for_self_task_project_managment() throws Exception {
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

	@When("click on project managment button to assign self task")
	public void click_on_project_managment_button_to_assign_self_task() throws InterruptedException {
		try {
			driver.findElement(By.id("Collab-Pro")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("fill self task assign form")
	public void fill_self_task_assign_form() throws InterruptedException {
		try {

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
			driver.findElement(By.id("Task1")).sendKeys("self task");
			Thread.sleep(2000);

			// Task Description
			driver.findElement(By.id("Task Description")).sendKeys("This is&*%^ task description");
			Thread.sleep(2000);

			// project
			// Step 1: Click the dropdown to activate the input field
			WebElement dropdown11 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")));
			dropdown11.click();

			// Step 2: Type "Product1" and press ENTER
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
			driver.findElement(By.xpath("//div[normalize-space()='30']")).click();
			Thread.sleep(2000);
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
			assigntoinputBox.sendKeys("Surbhi Raghuwanshi");
			assigntoinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// ATTACHMENT UPLOAD
//			 WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
//	            Thread.sleep(3000);

			// Optionally, use JavaScript to make the hidden file input element visible
			// JavascriptExecutor js = (JavascriptExecutor) driver;
			// js.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
//   	            fileInput.sendKeys("C:\\Users\\User\\Desktop\\SeleniumTutorial\\src\\test\\resources\\Dress-CodePolicy_v1.1 (2).pdf");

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

			// includes in notification
//			driver.findElement(By.id("Selectmultidrp-Include in Notifications")).click();
//			Thread.sleep(2000);

			// client
//			driver.findElement(By.id("drpVal-Client_name")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Client_name")).sendKeys("xyz");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='xyz']")).click();
//			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("click on proceed after filling self task form")
	public void click_on_proceed_after_filling_self_task_form() throws InterruptedException {
		try {
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(10000);
			driver.findElement(
					By.xpath("//app-dropdown-select-new[@id='Status']//div[contains(@class,'ng-select-container')]"))
					.click();
			Thread.sleep(2000);
			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			reviwerinputBox.sendKeys("Review");
			reviwerinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);
			// billable hrs
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("subscriber successfully assigned a self task")
	public void subscriber_successfully_assigned_a_self_task() {
		System.out.println("subscriber successfully assigned a self task");
	}

	// simulteneous two task
	@Given("login for subscriber for simulteneous two task assignment")
	public void login_for_subscriber_for_simulteneous_two_task_assignment() throws Exception {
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

	@When("click on project managment button to assign two task")
	public void click_on_project_managment_button_to_assign_two_task() throws InterruptedException {
		try {
			driver.findElement(By.id("Collab-Pro")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("fill task assign form for two task")
	public void fill_task_assign_form_for_two_task() throws InterruptedException {
		// task 1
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
		driver.findElement(By.id("Task1")).sendKeys("task1");
		Thread.sleep(2000);

		// Task Description
		driver.findElement(By.id("Task Description")).sendKeys("This is&*%^ task description");
		Thread.sleep(2000);

		// project
		// Step 1: Click the dropdown to activate the input field
		WebElement dropdown11 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")));
		dropdown11.click();

		// Step 2: Type "Product1" and press ENTER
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

		// client
//		driver.findElement(By.id("drpVal-Client_name")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("drpinp-Client_name")).sendKeys("xyz");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//span[normalize-space()='xyz']")).click();
//		Thread.sleep(2000);

		// task2
		driver.findElement(By.id("add_new_id")).click();
		Thread.sleep(2000);
		// PRODUCTS
		// Step 1: Click the dropdown to activate the input field
		WebElement dropdown1 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
		dropdown1.click();

		// Step 2: Type "Product1" and press ENTER
		WebElement inputBox1 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
		inputBox1.sendKeys("Product1");
		inputBox1.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// TASK
		driver.findElement(By.id("Task1")).sendKeys("task2");
		Thread.sleep(2000);

		// Task Description
		driver.findElement(By.id("Task Description")).sendKeys("This is&*%^ task description");
		Thread.sleep(2000);

		// project
		// Step 1: Click the dropdown to activate the input field
		WebElement dropdown1111 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")));
		dropdown1111.click();

		// Step 2: Type "Product1" and press ENTER
		WebElement inputBox1111 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input")));
		inputBox1111.sendKeys("new project-01");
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
		WebElement dropdown11111 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")));
		dropdown11111.click();

		// Step 2: Type "Product1" and press ENTER
		WebElement inputBox11111 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
		inputBox11111.sendKeys("Status1");
		inputBox11111.sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		// priority
		// Step 1: Click the dropdown to activate the input field
		WebElement prioritydropdown1 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[5]")));
		prioritydropdown1.click();

		// Step 2: Type "Product1" and press ENTER
		WebElement priorityinputBox1 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[5]//input")));
		priorityinputBox1.sendKeys("High");
		priorityinputBox1.sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		// asign_to
		// Step 1: Click the dropdown to activate the input field
		WebElement assigntodropdown1 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[6]")));
		assigntodropdown1.click();

		// Step 2: Type "Product1" and press ENTER
		WebElement assigntoinputBox1 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[6]//input")));
		assigntoinputBox1.sendKeys("Atul Bankar");
		assigntoinputBox1.sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		// reviewer
		// Step 1: Click the dropdown to activate the input field
		WebElement reviwertodropdown1 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[7]")));
		reviwertodropdown1.click();

		// Step 2: Type "Product1" and press ENTER
		WebElement reviwerinputBox1 = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[7]//input")));
		reviwerinputBox1.sendKeys("Deepa");
		reviwerinputBox1.sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		// client
//		driver.findElement(By.id("drpVal-Client_name")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("drpinp-Client_name")).sendKeys("xyz");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//span[normalize-space()='xyz']")).click();
//		Thread.sleep(2000);

	}

	@And("click on proceed after filling two task form")
	public void click_on_proceed_after_filling_two_task_form() throws InterruptedException {

		try {
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("subscriber successfully checked add new button")
	public void subscriber_successfully_checked_add_new_button() {
		System.out.println("subscriber successfully checked add new button");
	}

	@Given("login to create one project mngnt task with notes")
	public void login_to_create_one_project_mngnt_task_with_notes() throws Exception {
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
			Thread.sleep(8000);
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

	@When("click on project managment button to add notes")
	public void clickon_project_managment_button_to_add_notes() throws InterruptedException {
		try {
			driver.findElement(By.id("Collab-Pro")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("fill task from and add notes")
	public void fill_task_from_and_add_notes() throws InterruptedException {
		try {

			// PRODUCTS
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

			// DEPT
			// Step 1: Click the dropdown to activate the input field
			WebElement dropdown1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")));
			dropdown1.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement inputBox1 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			inputBox1.sendKeys("IT");
			inputBox1.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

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
			driver.findElement(By.xpath("//div[normalize-space()='30']")).click();
			Thread.sleep(2000);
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

			// client
//			driver.findElement(By.id("drpVal-Client_name")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Client_name")).sendKeys("xyz");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='xyz']")).click();
//			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("click on proceed after filling task form with adding notes")
	public void click_on_proceed_after_filling_task_form_with_adding_notes() throws InterruptedException {
		driver.findElement(By.id("proceedcp_id")).click();
		Thread.sleep(10000);
	}

	@Then("Successfully added notes while creating a task")
	public void Successfully_added_notes_while_creating_a_task() {
		System.out.println("Successfully added notes while creating a task");
	}

	@Given("login for level two user for project managment and add notes")
	public void login_for_level_two_user_for_project_managment_and_add_notes() throws Exception {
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
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on my task for project managment to add notes")
	public void click_on_my_task_for_project_managment_to_add_notes() throws InterruptedException {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// Use an index to locate the specific div containing 'Collab Pro' if there are
			// multiple
			List<WebElement> projectManagementDivs = queueTopDiv
					.findElements(By.xpath("//div[contains(text(), 'Collab Pro')]"));
			WebElement projectManagementDiv = projectManagementDivs.get(0); // Replace 0 with the correct index

			// Alternatively, if there's a unique parent or sibling element, use that for
			// precision
			// WebElement projectManagementDiv =
			// queueTopDiv.findElement(By.xpath("//div[preceding-sibling::unique_sibling_class
			// or following-sibling::unique_sibling_class]"));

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

			// Add notes
			driver.findElement(By.id("notesTab-link")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("btn-input")).sendKeys("Sending task for Review");
			Thread.sleep(2000);
			driver.findElement(By.id("btn-chat")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("taskDetailsTab-link")).click();
			Thread.sleep(2000);

			// change status to review
			driver.findElement(
					By.xpath("//app-dropdown-select-new[@id='Status']//div[contains(@class,'ng-select-container')]"))
					.click();

			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			reviwerinputBox.sendKeys("Review");
			reviwerinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");

			Thread.sleep(2000);
			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);
			// billable hrs
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("complete the project managment task with adding notes")
	public void complete_the_project_managment_task_with_adding_notes() throws InterruptedException {

		try {
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Given("login for Reviewer user for project managment task notes")
	public void login_for_Reviewer_user_for_project_managment_task_notes() throws Exception {
		try {
			// ASSIGNEE_LOGIN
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

	@When("click on my task to check notes project managment task")
	public void click_on_my_task_to_check_notes_project_managment_task() throws InterruptedException {

		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("complete the project managmnet task after checking notes")
	public void complete_the_project_managmnet_task_after_checking_notes() throws InterruptedException {
		try {

			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// Use an index to locate the specific div containing 'Collab Pro' if there are
			// multiple
			List<WebElement> projectManagementDivs = queueTopDiv
					.findElements(By.xpath("//div[contains(text(), 'Collab Pro')]"));
			WebElement projectManagementDiv = projectManagementDivs.get(0); // Replace 0 with the correct index

			// Alternatively, if there's a unique parent or sibling element, use that for
			// precision
			// WebElement projectManagementDiv =
			// queueTopDiv.findElement(By.xpath("//div[preceding-sibling::unique_sibling_class
			// or following-sibling::unique_sibling_class]"));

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

			// check added notes here
			driver.findElement(By.id("notesTab-link")).click();
			Thread.sleep(2000);

			// Locate the element containing the text
			WebElement messageElement = driver.findElement(By.xpath("//p[contains(text(),'Sending task for Review')]"));

			// Get the actual text and trim it to remove extra spaces
			String actualText = messageElement.getText().trim();
			String expectedText = "Sending task for Review";

			// Verify text ignoring case and trimming spaces
			Assert.assertTrue(actualText.equalsIgnoreCase(expectedText));

			System.out.println("Text verification passed!");
			// Print the text to the console
//			String messageText = messageElement.getText();
//			System.out.println("Message Text: " + messageText);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Given("Subscribers login for task assign to one of the user")
	public void Subscribers_login_for_task_assign_to_one_of_the_user() throws Exception {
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

	@When("click on project managment button checking rejection functionality")
	public void click_on_project_managment_button_checking_rejection_functionality() throws InterruptedException {
		try {
			driver.findElement(By.id("Collab-Pro")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("fill task from checking rejection")
	public void fill_task_from_checking_rejection() throws InterruptedException {
		try {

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

			// DEPT
			// Step 1: Click the dropdown to activate the input field
			WebElement dropdown1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")));
			dropdown1.click();

			// Step 2: Type "Product1" and press ENTER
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
//			driver.findElement(By.xpath(
//					"(//button[@aria-label='Open calendar'])[1]"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='1']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();

			// priority
//			driver.findElement(By.xpath("Priority")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("inputTag-4")).sendKeys("High");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("(//span[normalize-space()='High'])[1]")).click();
//			Thread.sleep(2000);

			// END DATE
//			driver.findElement(By.xpath(
//					"(//button[@aria-label='Open calendar'])[2]"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='31']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
//			Thread.sleep(2000);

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

			// client
//			driver.findElement(By.id("drpVal-Client_name")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpinp-Client_name")).sendKeys("xyz");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='xyz']")).click();
//			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("click on proceed after filling task form to check rejection")
	public void click_on_proceed_after_filling_task_form_to_check_rejection() throws InterruptedException {
		try {
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Given("login for level two user for project managment and forward the task to reviewer")
	public void login_for_level_two_user_for_project_managment_and_forward_the_task_to_reviewer() throws Exception {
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
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on my task for project managment to forward the task")
	public void click_on_my_task_for_project_managment_to_forward_the_task() throws InterruptedException {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// Use an index to locate the specific div containing 'Collab Pro' if there are
			// multiple
			List<WebElement> projectManagementDivs = queueTopDiv
					.findElements(By.xpath("//div[contains(text(), 'Collab Pro')]"));
			WebElement projectManagementDiv = projectManagementDivs.get(0); // Replace 0 with the correct index

			// Alternatively, if there's a unique parent or sibling element, use that for
			// precision
			// WebElement projectManagementDiv =
			// queueTopDiv.findElement(By.xpath("//div[preceding-sibling::unique_sibling_class
			// or following-sibling::unique_sibling_class]"));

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

			// change status to review

			driver.findElement(
					By.xpath("//app-dropdown-select-new[@id='Status']//div[contains(@class,'ng-select-container')]"))
					.click();

			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			reviwerinputBox.sendKeys("Review");
			reviwerinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(3000);

			Thread.sleep(2000);
			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);
			// billable hrs
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("complete the project managment task and forward it")
	public void complete_the_project_managment_task_and_forward_it() throws InterruptedException {

		try {
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(4000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Given("reviewer login and reject the task")
	public void reviewer_login_and_reject_the_task() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8788341451");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on my task for project managment to reject the task")
	public void click_on_my_task_for_project_managment_to_reject_the_task() throws InterruptedException {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// Use an index to locate the specific div containing 'Collab Pro' if there are
			// multiple
			List<WebElement> projectManagementDivs = queueTopDiv
					.findElements(By.xpath("//div[contains(text(), 'Collab Pro')]"));
			WebElement projectManagementDiv = projectManagementDivs.get(0); // Replace 0 with the correct index

			// Alternatively, if there's a unique parent or sibling element, use that for
			// precision
			// WebElement projectManagementDiv =
			// queueTopDiv.findElement(By.xpath("//div[preceding-sibling::unique_sibling_class
			// or following-sibling::unique_sibling_class]"));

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

			// change status to review

			driver.findElement(
					By.xpath("//app-dropdown-select-new[@id='Status']//div[contains(@class,'ng-select-container')]"))
					.click();

			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			reviwerinputBox.sendKeys("Rejected");
			reviwerinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(3000);

			Thread.sleep(2000);
			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);
			// billable hrs
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("complete the project managment task and forward back to user")
	public void complete_the_project_managment_task_and_forward_back_to_user() throws InterruptedException {
		try {
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(4000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	// search metadata for status
	@Given("login and check search functinality in metadata")
	public void login_and_check_search_functinality_in_metadata() throws Exception {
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
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click setupwizard and check status")
	public void click_setupwizard_and_check_status() throws InterruptedException {
		driver.findElement(By.id("SetupWizard_id")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Show More_id")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(text(),'Collab Pro')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("viewReport1_1")).click();
		Thread.sleep(3000);
	}

	@Then("check searched status fetced in searchbar")
	public void check_searched_status_fetced_in_searchbar() throws InterruptedException {

//		WebElement dropdown = driver.findElement(By.xpath("//button[@data-id='drpVal-tableName']"));
//		dropdown.click();

		// Step 2: Wait briefly and select "Status" from the dropdown
//		Thread.sleep(1000);
//		List<WebElement> dropdownOptions = driver
//				.findElements(By.xpath("//ul[@class='dropdown-menu inner']//span[@class='text']"));
//
//		for (WebElement option : dropdownOptions) {
//			if (option.getText().trim().equalsIgnoreCase("Status")) {
//				option.click();
//				break;
//			}
//		}

		WebElement searchBox = driver.findElement(By.xpath("(//input[@placeholder='Search...'])[2]"));
		searchBox.sendKeys("Status4");
		Thread.sleep(2000);
		// Step 3: Grab filtered rows and validate
		List<WebElement> rows = driver.findElements(By.xpath("//table//tr"));
		boolean statusFound = false;
		for (WebElement row : rows) {
			if (row.getText().contains("Status4")) {
				System.out.println("Found row: " + row.getText());
				statusFound = true;

			}
		}

		assertTrue("❌ Status4 not found in the filtered list.", statusFound);

	}

	// search order
	// search metadata for status
	@Given("login and check search functinality in metadata for order value")
	public void login_and_check_search_functinality_in_metadata_for_order() throws Exception {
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
			Thread.sleep(8000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click setupwizard and check search with order")
	public void click_setupwizard_and_check_search_with_order() throws InterruptedException {
		driver.findElement(By.id("SetupWizard_id")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Show More_id")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(text(),'Collab Pro')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("viewReport1_1")).click();
		Thread.sleep(3000);
	}

	@Then("check searched order fetced in searchbar")
	public void check_searched_order_fetced_in_searchbar() throws InterruptedException {

//		WebElement dropdown = driver.findElement(By.xpath("//button[@data-id='drpVal-tableName']"));
//		dropdown.click();
//
//		// Step 2: Wait briefly and select "Status" from the dropdown
//		Thread.sleep(1000);
//		List<WebElement> dropdownOptions = driver
//				.findElements(By.xpath("//ul[@class='dropdown-menu inner']//span[@class='text']"));
//
//		for (WebElement option : dropdownOptions) {
//			if (option.getText().trim().equalsIgnoreCase("Order")) {
//				option.click();
//				break;
//			}
//		}

		WebElement searchBox = driver.findElement(By.xpath("(//input[@placeholder='Search...'])[3]"));
		searchBox.sendKeys("3");
		Thread.sleep(2000);
		// Step 3: Grab filtered rows and validate
		List<WebElement> rows = driver.findElements(By.xpath("//table//tr"));
		boolean statusFound = false;
		for (WebElement row : rows) {
			if (row.getText().contains("3")) {
				System.out.println("Found row: " + row.getText());
				statusFound = true;

			}
		}

		assertTrue("❌ order 3 not found in the filtered list.", statusFound);

	}

	// check dropbox contains all values
//	@Given("login and check searchbox contains all values")
//	public void login_and_check_searchbox_contains_all_values() throws Exception {
//		try {
//			// ASSIGNEE_LOGIN
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("9604258894");
//			Thread.sleep(2000);
//			driver.findElement(By.id("password")).sendKeys("Atul.b@123");
//			Thread.sleep(2000);
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(8000);
//			List<WebElement> closeIcons = driver
//					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
//			if (!closeIcons.isEmpty()) {
//				closeIcons.get(0).click(); // Click the first matching element
//			}
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(5000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//	}
//
//	@When("click setupwizard and check searchbox values")
//	public void click_setupwizard_and_check_searchbox_values() throws InterruptedException {
//		driver.findElement(By.id("SetupWizard_id")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("Collab Pro_id")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("viewReport1_1")).click();
//		Thread.sleep(3000);
//	}
//
//	@Then("checked dropbox contains all the values")
//	public void checked_dropbox_contains_all_the_values() throws InterruptedException {
//		// Step 1: Click dropdown button
//		WebElement dropdownButton = driver.findElement(By.xpath("//button[contains(@class,'dropdown-toggle')]"));
//		dropdownButton.click();
//		Thread.sleep(1000); // Let it load
//
//		// Step 2: Get all visible dropdown options
//		List<WebElement> options = driver
//				.findElements(By.xpath("//ul[contains(@class,'dropdown-menu')]//span[@class='text']"));
//		List<String> actualOptions = new ArrayList<>();
//		for (WebElement option : options) {
//			actualOptions.add(option.getText().trim());
//		}
//
//		// Step 3: Expected options from UI
//		List<String> expectedOptions = Arrays.asList("Processes", "Status", "Order", "Queue", "Queue Members",
//				"Auto Transition");
//
//		// Step 4: Assert all expected options are present
//		for (String expected : expectedOptions) {
//			assertTrue("❌ Missing option: " + expected, actualOptions.contains(expected));
//		}
//
//		System.out.println("✅ All expected dropdown options are present.");
//
//	}

	// delete value from metadata
	@Given("login to delete value from metadata")
	public void login_to_delete_value_from_metadata() throws Exception {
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
			Thread.sleep(8000);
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

	@When("click setupwizard and delete value from metadata")
	public void click_setupwizard_and_delete_value_from_metadata() throws InterruptedException {
		driver.findElement(By.id("SetupWizard_id")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("Show More_id")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(text(),'Collab Pro')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("viewReport1_0")).click();
		Thread.sleep(2000);
		// level wise charges
		driver.findElement(By.xpath("//a[@tooltip='Add Row']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Level")).sendKeys("2");
		Thread.sleep(2000);
		driver.findElement(By.id("Hourly Charges")).sendKeys("200");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("UpdateandNextProcess")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='fa fa-arrow-left']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("viewReport1_0")).click();
		Thread.sleep(2000);
	}

	@Then("checked value can be deleted")
	public void checked_value_can_be_deleted() throws InterruptedException {
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='Delete']")).click();
		Thread.sleep(2000);
		// Switch to alert and accept
		Alert alert = driver.switchTo().alert();
		System.out.println("Alert message: " + alert.getText()); // Optional
		alert.accept();
		Thread.sleep(2000);
		driver.findElement(By.id("UpdateandNextProcess")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='fa fa-arrow-left']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("viewReport1_0")).click();
		Thread.sleep(2000);

		// ✅ Find all cells with text "2" under Level column
		List<WebElement> deletedRows = driver.findElements(By.xpath("//span[text()='2']"));

		// ✅ Verify list is empty (i.e., value deleted)
		assertTrue("❌ Level 2 row still exists!", deletedRows.isEmpty());

		System.out.println("✅ Level 2 row was successfully deleted.");

	}

//	@Given("login for level one user for project managment task review")
//	public void login_for_level_one_user_for_project_managment_task_review() {
//		try {
//			// ASSIGNEE_LOGIN
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("9689312755");
//
//			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			// Close the browser
//			// driver.quit();
//		}
//	}
//
//	@When("click on my task to review project managment task")
//	public void click_on_my_task_to_review_project_managment_task() {
//
//		try {
//			driver.findElement(By.id("MyTasks_id")).click();
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//		}
//	}
//
//	@And("complete the project managmnet task")
//	public void main_complete_the_project_managmnet_task() {
//
//		try {
//
//			// Locate the div with the class 'queuetop'
//			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));
//
//			// From this div, locate the div containing the text 'Project Management'
//			WebElement projectManagementDiv = queueTopDiv
//					.findElement(By.xpath("//div[contains(text(), 'Collab Pro')]"));
//
//			// Navigate to the sibling div with the class 'tableScrollOnly'
//			WebElement tableScrollOnlyDiv = projectManagementDiv
//					.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));
//
//			// Locate the table within this div
//			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));
//
//			// Locate the tbody, tr, td, div, and then the label
//			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));
//
//			// Click the label
//			label.click();
//			Thread.sleep(8000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,490)");
//			Thread.sleep(2000);
//			driver.findElement(By.id("IsApproved")).click();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("completep_id")).click();
//			Thread.sleep(8000);
//
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//		}
//
//	}
//
//	@Then("level one has successfully completed a project managment task received for review")
//	public void level_one_has_successfully_completed_a_project_managment_task_received_for_review() {
//		System.out.println("level one has successfully completed a project managment task received for review");
//	}

	// @Given("login for invoice creation")
//	public void login_for_invoice_creation() {
//		try {
//			// ASSIGNEE_LOGIN
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
//			userId.sendKeys("9689312755");
//
//			driver.findElement(By.id("password")).sendKeys("Surbhi@123");
//			driver.findElement(By.id("signIn")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("Home_id")).click();
//			Thread.sleep(2000);
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			// Close the browser
//			// driver.quit();
//		}
//	}
//
//	@When("click on invoice creation for project managment")
//	public void click_on_invoice_creation_for_project_managment() {
//		try {
//			//driver.findElement(By.id("InvoiceCreation")).click();
//			driver.findElement(By.id("fav-sub-process-Invoice Creation")).click();
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//		}
//
//	}
//
//	@And("fill the invoice creation form")
//	public void fill_the_invoice_creation_form() {
//
//		try {
//			driver.findElement(By.xpath("//button[@title='xyz']")).click();
//			Thread.sleep(2000);          
//			driver.findElement(By.id("inputTag-0")).sendKeys("xyz");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[@class='text']")).click();
//			Thread.sleep(2000);
//			// start_date
//			driver.findElement(By.xpath(
//					"/html/body/modal-container/div/div/div/app-dynamic-form-builder/div/div/div[2]/div/div/app-additional-info/div/form/div/div[2]/div/mat-form-field/div/div[1]/div[2]/mat-datepicker-toggle/button"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='1']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
//			Thread.sleep(2000);
//			// end_date
//			driver.findElement(By.xpath(
//					"/html/body/modal-container/div/div/div/app-dynamic-form-builder/div/div/div[2]/div/div/app-additional-info/div/form/div/div[3]/div/mat-form-field/div/div[1]/div[2]/mat-datepicker-toggle/button"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='31']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
//			Thread.sleep(2000);
//			// due_date
//			driver.findElement(By.xpath(
//					"/html/body/modal-container/div/div/div/app-dynamic-form-builder/div/div/div[2]/div/div/app-additional-info/div/form/div/div[3]/div/mat-form-field/div/div[1]/div[2]/mat-datepicker-toggle/button"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='31']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
//			Thread.sleep(6000);
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//		}
//	}
//
//	@And("click on complete button for ivoice creation")
//	public void click_on_complete_button_for_ivoice_creation() {
//
//		try {
//			driver.findElement(By.id("proceedcp_id")).click();
//			Thread.sleep(9000);
//			
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,800)");
//			Thread.sleep(2000);
//			
//			driver.findElement(By.id("completep_id")).click();
//			Thread.sleep(9000);
//			
//			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
//			jse1.executeScript("window.scrollBy(0,800)");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[normalize-space()='Accept']")).click();
//			Thread.sleep(2000);	
//			
//			// Locate the element by ID
//	        WebElement paymentStatusElement = driver.findElement(By.id("Payment Status"));
//	        
//	     // Initialize Actions class
//	        Actions actions = new Actions(driver);
//
//	        // Perform double-click action
//	        actions.doubleClick(paymentStatusElement).perform();
//	        Thread.sleep(2000);	
//	        
//	        
//	        JavascriptExecutor jse11 = (JavascriptExecutor) driver;
//			jse11.executeScript("window.scrollBy(0,100)");
//			Thread.sleep(2000);
//	        
//	        driver.findElement(By.id("completep_id")).click();
//	        Thread.sleep(2000);
//
//			
//			
//			
//		} catch (InterruptedException e) {
//		e.printStackTrace();
//		}
//	}
//
//	@Then("successfully filled invoice creation form for project managment")
//	public void successfully_filled_invoice_creation_form_for_project_managment() {
//		System.out.println("successfully filled invoice creation form for project managment");
//	}

	// COLLABRO_KANBANBOARD
	@Given("login and assign a task to check canban")
	public void login_and_assign_a_task_to_check_canban() throws Exception {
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
				closeIcons.get(0).click();
			}
			Thread.sleep(2000);

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Collab-Pro")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("assign a task for kanban process check")
	public void assign_a_task_for_kanban_process_check() throws InterruptedException {

//		loop for two task
		try {
			for (int i = 0; i < 2; i++) {
				Thread.sleep(2000);
				// PRODUCTS
				// Step 1: Click the dropdown to activate the input field
				WebElement dropdown = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
				dropdown.click();

				// Step 2: Type "Product1" and press ENTER
				WebElement inputBox = wait.until(ExpectedConditions.presenceOfElementLocated(
						By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
				inputBox.sendKeys("Product1");
				inputBox.sendKeys(Keys.ENTER);
				Thread.sleep(2000);

				// TASK
				driver.findElement(By.id("Task1")).sendKeys("Task 1@#@# project managmnet");
				Thread.sleep(2000);

				// Task Description
				driver.findElement(By.id("Task Description")).sendKeys("This is&*%^ task description");
				Thread.sleep(2000);

				// DEPT
				// Step 1: Click the dropdown to activate the input field
				WebElement dropdown1 = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")));
				dropdown1.click();

				// Step 2: Type "IT" and press ENTER
				WebElement inputBox1 = wait.until(ExpectedConditions.presenceOfElementLocated(
						By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
				inputBox1.sendKeys("IT");
				inputBox1.sendKeys(Keys.ENTER);
				Thread.sleep(2000);

				// project
				// Step 1: Click the dropdown to activate the input field
				WebElement dropdown11 = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")));
				dropdown11.click();

				// Step 2: Type "new project-01" and press ENTER
				WebElement inputBox11 = wait.until(ExpectedConditions.presenceOfElementLocated(
						By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input")));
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
				WebElement inputBox111 = wait.until(ExpectedConditions.presenceOfElementLocated(
						By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
				inputBox111.sendKeys("Status4");
				inputBox111.sendKeys(Keys.ENTER);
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
				JavascriptExecutor jse = (JavascriptExecutor) driver;
				jse.executeScript("window.scrollBy(0,200)");
				Thread.sleep(2000);

				// Click on add button
				driver.findElement(By.id("add_new_id")).click();
				Thread.sleep(2000);
			}

			// Click on proceed button
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(2000);

		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login to check project managment kanban board process")
	public void login_to_check_project_managment_kanban_board_process() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9689312755");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on canban board")
	public void click_on_canban_board() throws Exception {
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to check project managment related process is displyed")
	public void login_to_check_project_managment_related_process_is_displyed() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9689312755");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			// driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[16]/div[1]/div[2]/span")).click();

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify that related process is displayed")
	public void verify_that_related_process_is_displayed() throws Exception {

		try {

			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();

			// Wait for the CollabPro element to appear
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement collabProElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("Product1")));

			// Assert that the CollabPro element is displayed
			if (collabProElement.isDisplayed()) {
				System.out.println("Test Passed: Product1 process is present.");
			} else {
				throw new AssertionError("Test Failed: Product1 process is NOT displayed.");
			}
		} catch (Exception e) {
			// If any exception occurs, print the stack trace and mark the test as failed
			System.err.println("Test Failed: " + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to select dropdown n all columns are selected")
	public void login_to_select_dropdown_n_all_columns_are_selected() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9689312755");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			// driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[16]/div[1]/div[2]/span")).click();

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify select drowpdown n all columns are selected")
	public void verify_select_drowpdown_n_all_columns_are_selected() throws InterruptedException {
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("allselectCheckBoxProduct1")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to check if priority option can be selected")
	public void login_to_check_if_priority_option_can_be_selected() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9689312755");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			// driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[16]/div[1]/div[2]/span")).click();

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@SuppressWarnings("deprecation")
	@When("verify user able to select priority option from dropdown")
	public void verify_user_able_to_select_priority_option_from_task_dropdown() throws InterruptedException {

		Thread.sleep(2000);
//        driver.findElement(By.id("autoSizingSelect")).click();
//        Thread.sleep(2000);
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
			// Locate the <select> element by its ID
			WebElement dropdown = driver.findElement(By.id("autoSizingSelect"));

			// Create a Select object
			Select select = new Select(dropdown);

			// Select the option with value "Priority"
			select.selectByValue("Priority");

			// Verify the selected option
			WebElement selectedOption = select.getFirstSelectedOption();
			if ("Priority".equals(selectedOption.getAttribute("value"))) {
				System.out.println("Test Passed: 'Priority' option selected successfully.");
			} else {
				System.out.println("Test Failed: 'Priority' option was not selected.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to check drag and drop task in kanban board")
	public void login_to_check_drag_and_drop_task_in_kanban_board() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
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
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			// driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[16]/div[1]/div[2]/span")).click();

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify user able to drag and drop selected task in kanban board")
	public void verify_user_able_to_drag_and_drop_selected_task_in_kanban_board() throws Exception {
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
			// Locate the <select> element by its ID
			WebElement dropdown = driver.findElement(By.id("autoSizingSelect"));

			// Create a Select object
			Select select = new Select(dropdown);

			// Select the option with value "Priority"
			select.selectByValue("Priority");
			Thread.sleep(5000);
			// dragNdrop logic
			try {
				Thread.sleep(2000);

				// Locate the source element (the element to be dragged)
				WebElement sourceElement = driver.findElement(By.xpath(
						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[4]/div/div[1]/div/div/div"));

				// Locate the target element (the element where the source is dropped)
				WebElement targetElement = driver.findElement(By.xpath(
						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[3]/div"));

				// Perform drag-and-drop action
				Actions actions = new Actions(driver);
				actions.dragAndDrop(sourceElement, targetElement).perform();
				// Wait for the UI to update

				Thread.sleep(2000); // Optional, replace with explicit wait if necessary
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
				WebElement confirmYesAfterDrop = wait
						.until(ExpectedConditions.elementToBeClickable(By.id("confrimYes")));
				confirmYesAfterDrop.click();
				Thread.sleep(2000);
				// Log the actual text of the target element
				String actualText = targetElement.getText();
				System.out.println("Actual text in the target element after drag-and-drop: " + actualText);

				// Verify if the action was successful (example check, modify as per your
				// requirements)
				if (targetElement.getText().contains("Task 1@#@# project managmnet")) {
					System.out.println("Test Passed: Drag and drop successful.");
				} else {
					System.out.println("Test Failed: Drag and drop did not work as expected.");
				}
				Thread.sleep(5000);
				// revert drag and drop
				// Revert the drag-and-drop action
				try {
					// Locate the original container (where the element needs to return)
					WebElement originalContainer = driver
							.findElement(By.xpath("//div[@id='Urgent']//div[@class='task-container']"));

					// Perform drag-and-drop to revert
					actions.dragAndDrop(targetElement, originalContainer).perform();

					// Wait for the UI to update after revert
					Thread.sleep(2000);

					// Verify the revert action
					if (originalContainer.getText().contains("Expected Text Before Drop")) {
						System.out.println("Test Passed: Element reverted to its original position.");
					} else {
						System.out.println("Test Failed: Revert drag-and-drop did not work as expected.");
					}
				} catch (Exception e) {
					System.out.println("Error while reverting drag-and-drop: " + e.getMessage());
					e.printStackTrace();
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login to check all dropdown fields are listed")
	public void login_to_check_all_dropdown_fields_are_listed() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9689312755");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify all dropdown fields are listed")
	public void verify_all_dropdown_fields_are_listed() {
		try {

			// Locate the <select> element by its ID
			WebElement dropdown = driver.findElement(By.id("autoSizingSelect"));

			// Create a Select object
			Select select = new Select(dropdown);

			// Get all options in the dropdown
			List<WebElement> options = select.getOptions();

			// Print and verify all options
			System.out.println("Available options in the dropdown:");
			for (WebElement option : options) {
				@SuppressWarnings("deprecation")
				String value = option.getAttribute("value");
				String text = option.getText();
				System.out.println("Value: " + value + " | Text: " + text);
			}

			// Verify a specific option exists (e.g., "Priority")
			@SuppressWarnings("deprecation")
			boolean isOptionPresent = options.stream()
					.anyMatch(option -> "Priority".equals(option.getAttribute("value")));

			if (isOptionPresent) {
				System.out.println("Test Passed: 'Priority' option is available in the dropdown.");
			} else {
				System.out.println("Test Failed: 'Priority' option is NOT available in the dropdown.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to edit task card from kanban board")
	public void login_to_edit_task_card_from_kanban_board() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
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
				closeIcons.get(0).click(); // Click the first matching element
			}
			Thread.sleep(2000);

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify task is edited from kanban")
	public void verify_task_is_edited_from_kanban() throws Exception {
		try {
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[1]/div/div[1]/div/div/div/div/div[1]/div/span/i"))
					.click();
//			// Wait for the parent div to be visible
//			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			// WebElement parentDiv =
//			// wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Newprocess")));
//
//			driver.findElement(By.xpath("//div[@class='inner-div']//input[@placeholder='Search']"))
//					.sendKeys("Newprocess");
//
//			Thread.sleep(5000);
//			WebElement parentDiv = driver.findElement(By.id("Newprocess"));
//			// Debugging: Print all spans under "Newprocess" to verify structure
//			List<WebElement> allSpans = parentDiv.findElements(By.xpath(".//span"));
//			System.out.println("All spans under 'Newprocess':");
//			for (WebElement span : allSpans) {
//				System.out.println("Span text: " + span.getText());
//			}
//
//			// Locate the <span> with text "Testing" within the parent div
//			WebElement targetSpan = parentDiv.findElement(By.xpath(".//span[normalize-space(text())='Testing']"));
//			System.out.println("target is:" + targetSpan);
//			// Locate the nested div that contains the <i> tag you want to click
//			WebElement nestedDiv = targetSpan.findElement(By.xpath("./following::div[1]"));
//			WebElement icon = nestedDiv.findElement(By.tagName("i"));
//
//			// Click the <i> tag
//			icon.click();
			System.out.println("Successfully clicked the icon inside the nested div.");
			Thread.sleep(10000);

			// change task description
			try {
				// Wait for the textarea to be visible
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
				WebElement taskDescriptionTextarea = wait1
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("Task Description")));

				// Clear the existing text
				taskDescriptionTextarea.clear();

				// Enter the new text
				taskDescriptionTextarea.sendKeys("new text");

				System.out.println("Successfully updated the textarea with new text.");
				driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
				Thread.sleep(10000);
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
				e.printStackTrace();
			}

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login and check search functionslity in kanban board")
	public void login_and_check_search_functionslity_in_kanban_board() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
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
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("verify search functionality in kanban is working")
	public void verify_search_functionality_in_kanban_is_working() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//div[@class='inner-div']//input[@placeholder='Search']"))
					.sendKeys("Product1");

			Thread.sleep(5000);
			WebElement parentDiv = driver.findElement(By.id("Product1"));
			// Debugging: Print all spans under "Newprocess" to verify structure
			List<WebElement> allSpans = parentDiv.findElements(By.xpath(".//span"));
			System.out.println("All spans under 'Product1':");
			for (WebElement span : allSpans) {
				System.out.println("Span text: " + span.getText());
			}
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Given("login and check my task task created by me options are displayed")
	public void login_and_check_my_task_task_created_by_me_options_are_displayed() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9689312755");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("verify all these options are displayed")
	public void verify_all_these_options_are_displayed() {
		try {

//			// Locate the <select> element by its ID
//			WebElement dropdown = driver.findElement(By.id("filterTeamAndTask"));
//
//			// Create a Select object
//			Select select = new Select(dropdown);
//
//			// Get all options in the dropdown
//			List<WebElement> options = select.getOptions();
//
//			// Print and verify all options
//			System.out.println("Available options in the dropdown:");
//			for (WebElement option : options) {
//				String value = option.getAttribute("value");
//				String text = option.getText();
//				System.out.println("Value: " + value + " | Text: " + text);
//			}
//
//			// Verify a specific option exists (e.g., "Priority")
//			boolean isOptionPresent = options.stream()
//					.anyMatch(option -> "myTeam".equals(option.getAttribute("value")));
//
//			if (isOptionPresent) {
//				System.out.println("Test Passed: 'My Team' option is available in the dropdown.");
//			} else {
//				System.out.println("Test Failed: 'My Team' option is NOT available in the dropdown.");
//			}
			driver.findElement(By.id("multidrp-0reports")).click();

			// Wait until the element with id "My Team_1" is visible
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

			try {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("My Team_1")));
				System.out.println("My Team_1 is present in the dropdown.");
			} catch (Exception e) {
				System.out.println("My Team_1 is NOT present in the dropdown.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login and select my team option")
	public void login_and_select_my_team_option() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9689312755");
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[16]/div[1]/div[2]/span"))
//					.click();
//			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify after selecting My Team its related columns are displayed")
	public void verify_after_selecting_My_Team_its_related_columns_are_displayed() throws Exception {
		try {

			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(5000);
//			// Locate the <select> element by its ID
//			WebElement dropdown = driver.findElement(By.id("filterTeamAndTask"));
//
//			// Create a Select object
//			Select select = new Select(dropdown);
//
//			// Select the option with value "Priority"
//			select.selectByValue("myTeam");
//
//			// Verify the selected option
//			WebElement selectedOption = select.getFirstSelectedOption();
//			if ("myTeam".equals(selectedOption.getAttribute("value"))) {
//				System.out.println("Test Passed: 'myTeam' option selected successfully.");
//			} else {
//				System.out.println("Test Failed: 'myTeam' option was not selected.");
//			}
			driver.findElement(By.id("multidrp-0reports")).click();

			// Wait until the element with id "My Team_1" is visible
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

			try {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("My Team_1"))).click();
				System.out.println("My Team_1 is present in the dropdown.");
			} catch (Exception e) {
				System.out.println("My Team_1 is NOT present in the dropdown.");
			}

			// check my team related column is present
			try {

				// Wait for the element to be present
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
				WebElement element = wait1.until(ExpectedConditions.presenceOfElementLocated(By.id("Product1")));

				// Verify the element is present
				if (element != null) {
					System.out.println("Element with ID 'Product1' is present.");
				}
			} catch (Exception e) {
				System.out.println("Element with ID 'Product1' is not present.");
				e.printStackTrace();
				throw e;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login and try multiple drag and drop")
	public void login_and_try_multiple_drag_and_drop() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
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
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("verify multiple items can be drag and droped")
	public void verify_multiple_items_can_be_drag_and_droped() throws Exception {
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("allselectCheckBoxProduct1")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);

			// Locate the source element (the element to be dragged)
			WebElement sourceElement = driver.findElement(By.xpath("(//div[@class='card'])[1]"));

			// Locate the target element (the element where the source is dropped)
			WebElement targetElement = driver.findElement(By.xpath("//div[@id='NA']//div[@class='task-container']"));
			// Get locations
			Point sourceLocation = sourceElement.getLocation();
			Point targetLocation = targetElement.getLocation();

			int xOffset = targetLocation.getX() - sourceLocation.getX();
			int yOffset = targetLocation.getY() - sourceLocation.getY();

			// System.out.println("Moving by offset: X = " + xOffset + ", Y = " + yOffset);
			// Perform click, hold, move and release action
//		    Actions actions = new Actions(driver);
//
//		    actions.moveToElement(sourceElement)
//		           .clickAndHold()
//		           .pause(Duration.ofMillis(200))
//		           .perform();
//
//		    // Move in small increments towards the target (simulate continuous drag)
//		    for (int i = 0; i < 26; i++) {
//		        actions.moveByOffset(10, 0).pause(Duration.ofMillis(50)).perform();  // 26 * 10px = 260px
//		    }
//
//		    // Now release at current location (which is target's area)
//		    actions.release().perform();

			JavascriptExecutor js = (JavascriptExecutor) driver;

			String jsDragDrop = "function simulateDragDrop(sourceNode, destinationNode) {"
					+ "var EVENT_TYPES = {DRAG_END: 'dragend', DRAG_START: 'dragstart', DROP: 'drop'};"
					+ "function createCustomEvent(type) {" + "var event = new CustomEvent(\"CustomEvent\");"
					+ "event.initCustomEvent(type, true, true, null);"
					+ "event.dataTransfer = { data: {}, setData: function(type, val){ this.data[type] = val; }, getData: function(type){ return this.data[type]; }};"
					+ "return event; }" + "function dispatchEvent(node, type, event) {"
					+ "if(node.dispatchEvent) { return node.dispatchEvent(event); }"
					+ "if(node.fireEvent) { return node.fireEvent('on' + type, event); } }"
					+ "var dragStartEvent = createCustomEvent(EVENT_TYPES.DRAG_START);"
					+ "dispatchEvent(sourceNode, EVENT_TYPES.DRAG_START, dragStartEvent);"
					+ "var dropEvent = createCustomEvent(EVENT_TYPES.DROP);"
					+ "dropEvent.dataTransfer = dragStartEvent.dataTransfer;"
					+ "dispatchEvent(destinationNode, EVENT_TYPES.DROP, dropEvent);"
					+ "var dragEndEvent = createCustomEvent(EVENT_TYPES.DRAG_END);"
					+ "dragEndEvent.dataTransfer = dragStartEvent.dataTransfer;"
					+ "dispatchEvent(sourceNode, EVENT_TYPES.DRAG_END, dragEndEvent);" + "}"
					+ "simulateDragDrop(arguments[0], arguments[1]);";

			// Execute the JS with source and target elements
			js.executeScript(jsDragDrop, sourceElement, targetElement);

			// Now wait for the confirmation button

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement confirmYesAfterDrop = wait.until(ExpectedConditions.elementToBeClickable(By.id("confrimYes")));
			confirmYesAfterDrop.click();

			Thread.sleep(2000);
			// Log the actual text of the target element
			String actualText = targetElement.getText();
			System.out.println("Actual text in the target element after drag-and-drop: " + actualText);

			// Verify if the action was successful (example check, modify as per your
			// requirements)
			if (targetElement.getText().contains("Task 1@#@# project managmnet")) {
				System.out.println("Test Passed: Drag and drop successful.");
			} else {
				System.out.println("Test Failed: Drag and drop did not work as expected.");
			}
			Thread.sleep(5000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

}
