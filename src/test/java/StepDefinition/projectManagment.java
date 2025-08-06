package StepDefinition;

import static org.junit.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.junit.Assert;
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

	@Given("login for level one user for project managment")
	public void login_for_level_one_user_for_project_managment() throws Exception {

		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");
			Thread.sleep(1000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(1000);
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

	@When("click on project managment button")
	public void click_on_project_managment_button() throws InterruptedException {

		try {
			driver.findElement(By.id("Collab-Pro")).click();

			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("fill task from")
	public void fill_task_from() throws InterruptedException {

		try {
			// PRODUCTS
			WebElement dropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
			dropdown.click();
			WebElement inputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			inputBox.sendKeys("AGILE");
			inputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// TASK
			driver.findElement(By.id("Task1")).sendKeys("Task 1@#@# project managmnet");
			Thread.sleep(2000);

			// TASK DESCRIPTION
			driver.findElement(By.id("Task Description")).sendKeys("This is&*%^ task description");
			Thread.sleep(2000);

			// DEPT
			WebElement dropdown1 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")));
			dropdown1.click();
			WebElement inputBox1 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			inputBox1.sendKeys("Testing");
			inputBox1.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// project
			WebElement prodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")));
			prodropdown.click();

			// Step 2: Type "IT" and press ENTER
			WebElement proinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input")));
			proinputBox.sendKeys("New");
			proinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// STATUS
			WebElement dropdown111 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")));
			dropdown111.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement inputBox111 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			inputBox111.sendKeys("Development");
			inputBox111.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// assign to
			WebElement assigntodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[6]")));
			assigntodropdown.click();
			WebElement assigntoinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[6]//input")));
			assigntoinputBox.sendKeys("Nithiya Priya");
			assigntoinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// reviewer
			WebElement reviwertodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[7]")));
			reviwertodropdown.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement reviwerinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[7]//input")));
			reviwerinputBox.sendKeys("Thenmozi");
			reviwerinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// client
			WebElement clienttodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")));
			clienttodropdown.click();
			WebElement clientinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input")));
			clientinputBox.sendKeys("Neo");
			clientinputBox.sendKeys(Keys.ENTER);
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
			Thread.sleep(8000);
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
			userId.sendKeys("9841133623");
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(1000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(3000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}
			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(5000);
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

			// change reviewer level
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
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("level two has successfully completed a task for project managment")
	public void level_two_has_successfully_completed_a_task_for_project_managment() {
		System.out.println("level two has successfully completed a task for project managment");
	}

	@Given("login for level Reviewer user for project managment task review")
	public void login_for_level_Reviewer_user_for_project_managment_task_review() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8637625561");
			Thread.sleep(1000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(1000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(5000);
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

	@When("click on my task to review project managment task")
	public void click_on_my_task_to_review_project_managment_task() throws InterruptedException {

		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("complete the project managmnet task")
	public void main_complete_the_project_managmnet_task() throws InterruptedException {

		try {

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
			jse.executeScript("window.scrollBy(0,490)");
			Thread.sleep(2000);

			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);

			// billable hrs
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);

			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(8000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Then("Reviewer level has successfully completed a project managment task received for review")
	public void Reviewer_level_has_successfully_completed_a_project_managment_task_received_for_review() {
		System.out.println("level one has successfully completed a project managment task received for review");
	}

	// TASK TO YOURSELF
	@Given("login for self task project managment")
	public void login_for_self_task_project_managment() throws Exception {

		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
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

	@When("click on project managment button for self task")
	public void click_on_project_managment_button_for_self_task() throws InterruptedException {

		try {
			driver.findElement(By.id("Collab-Pro")).click();

			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("fill task from for self task")
	public void fill_task_from_for_self_task() throws InterruptedException {

		try {
			// PRODUCTS
			WebElement dropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
			dropdown.click();
			WebElement inputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			inputBox.sendKeys("AGILE");
			inputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// TASK
			driver.findElement(By.id("Task1")).sendKeys("Task to yourself");
			Thread.sleep(2000);

			// TASK DECRIPTION
			driver.findElement(By.id("Task Description")).sendKeys("This is&*%^ task description");
			Thread.sleep(2000);

			// STATUS
			WebElement dropdown111 = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[4]")));
			dropdown111.click();

			// Step 2: Type "Product1" and press ENTER
			WebElement inputBox111 = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[4]//input")));
			inputBox111.sendKeys("Development");
			inputBox111.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// client
			WebElement clienttodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")));
			clienttodropdown.click();
			WebElement clientinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input")));
			clientinputBox.sendKeys("Neo");
			clientinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			// assign to
			WebElement assigntodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[6]")));
			assigntodropdown.click();
			WebElement assigntoinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[6]//input")));
			assigntoinputBox.sendKeys("Deepa");
			assigntoinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("click on proceed after filling task form for self task")
	public void click_on_proceed_after_filling_task_form_for_self_task() throws InterruptedException {

		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,200)");
			Thread.sleep(2000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("successfully assigned a task to yourself for project managment")
	public void successfully_assigned_a_task_to_yourself_for_project_managment() {
		System.out.println("level on has successfully assigned a task to level two user for project managment");
	}

	// COMPLTE SELF ASSIGNED TASK
	@Given("login user for project managment self task completion")
	public void login_user_for_project_managment_self_task_completion() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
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
//			Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on my task to complete project managment self task")
	public void click_on_my_task_to_complete_project_managment_self_task() throws InterruptedException {

		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,800)");
			Thread.sleep(2000);
//			driver.findElement(By.xpath(
//					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[17]/div[1]/div[2]/p[1]/span"))
//					.click();
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(8000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("complete the project managmnet self task")
	public void complete_the_project_managmnet_self_task() throws InterruptedException {

		try {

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
			jse.executeScript("window.scrollBy(0,490)");
			Thread.sleep(2000);
			driver.findElement(By.id("Time Hrs0")).sendKeys("3");
			Thread.sleep(2000);
			driver.findElement(By.id("Billable Hrs1")).sendKeys("4");
			Thread.sleep(2000);

			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully completed a project managment self task received")
	public void successfully_completed_a_project_managment_self_task_received() {
		System.out.println("level one has successfully completed a project managment task received for review");
	}

	@Given("login for invoice creation")
	public void login_for_invoice_creation() throws Exception {
		try {
			// ASSIGNEE_LOGIN
			driver.get("https://product.aiqod.com/");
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
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on invoice creation for project managment")
	public void click_on_invoice_creation_for_project_managment() throws InterruptedException {
		try {
			// driver.findElement(By.id("InvoiceCreation")).click();
			driver.findElement(By.id("fav-sub-process-Invoice Creation")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("fill the invoice creation form")
	public void fill_the_invoice_creation_form() throws InterruptedException {

		try {
			WebElement prodropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
			prodropdown.click();

			// Step 2: Type "IT" and press ENTER
			WebElement proinputBox = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			proinputBox.sendKeys("Neo");
			proinputBox.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
		
			// start_date
			driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[1]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);
		
			// end_date
			driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
			Thread.sleep(2000);
	
			// due_date
//			driver.findElement(By.xpath(
//					"/html/body/modal-container/div/div/div/app-dynamic-form-builder/div/div/div[2]/div/div/app-additional-info/div/form/div/div[3]/div/mat-form-field/div/div[1]/div[2]/mat-datepicker-toggle/button"))
//					.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[normalize-space()='30']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
//			Thread.sleep(6000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("click on complete button for ivoice creation")
	public void click_on_complete_button_for_ivoice_creation() throws InterruptedException {

		try {
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(9000);

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,800)");
			Thread.sleep(2000);

			driver.findElement(By.id("Discount (in %)12")).sendKeys("10");
			Thread.sleep(2000);
			// Click on the body element to close the dropdown
			WebElement body = driver.findElement(By.tagName("body"));
			body.click(); // Click on the body to simulate click outside
			Thread.sleep(3000);

			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(9000);

			JavascriptExecutor jse1 = (JavascriptExecutor) driver;
			jse1.executeScript("window.scrollBy(0,800)");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Accept']")).click();
			Thread.sleep(2000);

			// Locate the element by ID
			WebElement paymentStatusElement = driver.findElement(By.id("Payment Status"));

			// Initialize Actions class
			Actions actions = new Actions(driver);

			// Perform double-click action
			actions.doubleClick(paymentStatusElement).perform();
			Thread.sleep(2000);

			JavascriptExecutor jse11 = (JavascriptExecutor) driver;
			jse11.executeScript("window.scrollBy(0,100)");
			Thread.sleep(2000);

			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("successfully filled invoice creation form for project managment")
	public void successfully_filled_invoice_creation_form_for_project_managment() {
		System.out.println("successfully filled invoice creation form for project managment");
	}

	// KANBAN_COLLABPRO
	@Given("login to check project managment kanban board process")
	public void login_to_check_project_managment_kanban_board_process() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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

	@When("click on canban board")
	public void click_on_canban_board() throws Exception {
		try {
			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
			// Wait for the CollabPro element to appear
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement collabProElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("CollabPro")));

			// Assert that the CollabPro element is displayed
			if (collabProElement.isDisplayed()) {
				System.out.println("Test Passed: CollabPro process is present.");
			} else {
				throw new AssertionError("Test Failed: CollabPro process is NOT displayed.");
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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("allselectCheckBoxCollabPro")).click();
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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
			// driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[16]/div[1]/div[2]/span")).click();

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify user able to select priority option from dropdown")
	public void verify_user_able_to_select_priority_option_from_task_dropdown() throws InterruptedException {

		Thread.sleep(2000);
//        driver.findElement(By.id("autoSizingSelect")).click();
//        Thread.sleep(2000);
		try {
			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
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
			String selectedValue = selectedOption.getAttribute("value");

			// Assertion: If the selection is incorrect, the test will fail
			Assert.assertEquals("Priority", selectedValue);

			System.out.println("Test Passed: 'Priority' option selected successfully.");
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Test Failed due to Exception: " + e.getMessage()); // Fail the test if an exception occurs
			throw e; // Rethrow exception if needed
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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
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

				// Verify if the element is moved back
//		        if (targetElement.getText().contains("Task to yourself")) {
//		            System.out.println("Test Passed: Dragged successfully.");
//		        } else {
//		            System.err.println("Test Failed: Revert action did not work.");
//		            throw new AssertionError("Revert action failed. The element did not dragged successfully.");
//		        }

				// ***************** Revert Drag-and-Drop *****************
				// Locate the source element (the element to be dragged)
				WebElement sourceElement1 = driver.findElement(By.xpath(
						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[3]/div/div[1]/div/div/div"));

				// Locate the target element (the element where the source is dropped)
				WebElement targetElement1 = driver.findElement(By.xpath(
						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[4]/div"));

				// Drag and drop the element back to its original position
				actions.dragAndDrop(sourceElement1, targetElement1).perform();
				Thread.sleep(2000);

				// Confirm revert action if a pop-up appears
				WebElement confirmYesAfterRevert = wait
						.until(ExpectedConditions.elementToBeClickable(By.id("confrimYes")));
				confirmYesAfterRevert.click();
				Thread.sleep(2000);

				// Verify if the element is moved back
//			    if (targetElement1.getText().contains("Task to yourself")) {
//			        System.out.println("Test Passed: Reverted successfully.");
//			    } else {
//			        System.err.println("Test Failed: Revert action did not work.");
//			        throw new AssertionError("Revert action failed. The element did not move back to the original position.");
//			    }

			} catch (Exception e) {
				e.printStackTrace();
			}
			// 2nd try
//			try {
//			    Thread.sleep(2000);
//
//			    // Locate the source element (the draggable task element)
//			    WebElement sourceElement = driver.findElement(By.xpath(
//			            "/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[4]/div/div[1]/div/div/div"));
//
//			    // Fetch the dynamic text of the task before dragging
//			    String taskTextBeforeDrag = sourceElement.findElement(By.xpath(".//span")).getText();
//			    System.out.println("Task Text Before Drag: " + taskTextBeforeDrag);
//
//			    // Locate the target element where task needs to be dropped
//			    WebElement targetElement = driver.findElement(By.xpath(
//			            "/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[3]/div"));
//
//			    // Perform Drag-and-Drop Action
//			    Actions actions = new Actions(driver);
//			    actions.dragAndDrop(sourceElement, targetElement).perform();
//			    Thread.sleep(2000);
//
//			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//			    WebElement confirmYesAfterDrop = wait.until(ExpectedConditions.elementToBeClickable(By.id("confrimYes")));
//			    confirmYesAfterDrop.click();
//			    Thread.sleep(2000);
//
//			    // Verify if the task is dropped successfully
//			    if (targetElement.getText().contains(taskTextBeforeDrag)) {
//			        System.out.println("Test Passed: Drag and Drop Successful.");
//			    } else {
//			        System.err.println("Test Failed: Task not found in target.");
//			        throw new AssertionError("Drag and Drop Action Failed");
//			    }
//
//			 // ***************** Revert Drag-and-Drop *****************
//
//			    // Locate the task that was dragged (now in new position)
//			    WebElement sourceElement1 = driver.findElement(By.xpath(
//			            "/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[3]/div/div/div/div/div/div/div[1]/p"));
//
//			    // Locate the original position for revert
//			    WebElement targetElement1 = driver.findElement(By.xpath(
//			            "/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[4]/div"));
//
//			    // Perform drag-and-drop to revert the action
//			    actions.dragAndDrop(sourceElement1, targetElement1).perform();
//			    Thread.sleep(2000);
//
//			    // Confirm revert action if a pop-up appears
//			    WebElement confirmYesAfterRevert = wait.until(ExpectedConditions.elementToBeClickable(By.id("confrimYes")));
//			    confirmYesAfterRevert.click();
//			    Thread.sleep(2000);
//
//			    // Locate the task after revert
//			    WebElement revertedTask = driver.findElement(By.xpath(
//			            "/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[4]/div/div[1]/div/div/div//span"));
//			    String taskTextAfterRevert = revertedTask.getText();
//			    System.out.println("Task Text After Revert: " + taskTextAfterRevert);
//
//			    // Verify if the element is moved back correctly
//			    if (taskTextAfterRevert.equals(taskTextBeforeDrag)) {
//			        System.out.println("Test Passed: Task Reverted Successfully.");
//			    } else {
//			        System.err.println("Test Failed: Task Not Reverted.");
//			        throw new AssertionError("Revert Action Failed");
//			    }
//
//			} catch (Exception e) {
//			    e.printStackTrace();
//			}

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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
			Thread.sleep(2000);
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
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
				String value = option.getAttribute("value");
				String text = option.getText();
				System.out.println("Value: " + value + " | Text: " + text);
			}

			// Verify a specific option exists (e.g., "Priority")
			boolean isOptionPresent = options.stream()
					.anyMatch(option -> "Priority".equals(option.getAttribute("value")));

			assertTrue("test failed", isOptionPresent);
			System.out.println("test passed");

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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify task is edited from kanban")
	public void verify_task_is_edited_from_kanban() throws Exception {
		try {

			// Wait for the parent div to be visible
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// WebElement parentDiv =
			// wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Newprocess")));

			driver.findElement(By.xpath("//div[@class='inner-div']//input[@placeholder='Search']"))
					.sendKeys("Newprocess");

			Thread.sleep(5000);
			WebElement parentDiv = driver.findElement(By.id("Newprocess"));
			// Debugging: Print all spans under "Newprocess" to verify structure
			List<WebElement> allSpans = parentDiv.findElements(By.xpath(".//span"));
			System.out.println("All spans under 'Newprocess':");
			for (WebElement span : allSpans) {
				System.out.println("Span text: " + span.getText());
			}

			// Locate the <span> with text "Testing" within the parent div
			WebElement targetSpan = parentDiv.findElement(By.xpath(".//span[normalize-space(text())='Testing']"));
			System.out.println("target is:" + targetSpan);
			// Locate the nested div that contains the <i> tag you want to click
			WebElement nestedDiv = targetSpan.findElement(By.xpath("./following::div[1]"));
			WebElement icon = nestedDiv.findElement(By.tagName("i"));

			// Click the <i> tag
			icon.click();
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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("verify search functionality in kanban is working")
	public void verify_search_functionality_in_kanban_is_working() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//div[@class='inner-div']//input[@placeholder='Search']"))
					.sendKeys("Newprocess");

			Thread.sleep(5000);
			WebElement parentDiv = driver.findElement(By.id("Newprocess"));
			// Debugging: Print all spans under "Newprocess" to verify structure
			List<WebElement> allSpans = parentDiv.findElements(By.xpath(".//span"));
			System.out.println("All spans under 'Newprocess':");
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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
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
//			WebElement dropdown = driver.findElement(By.id("multidrp-0reports"));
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
			// Click the dropdown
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
			driver.findElement(By.id("userId")).sendKeys("7760953326");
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
//			JavascriptExecutor jse = (JavascriptExecutor) driver;
//			jse.executeScript("window.scrollBy(0,900)");
			Thread.sleep(2000);
			driver.findElement(By.id("kanbanBoard666f9b0d087288bc5b91e4ef")).click();
			Thread.sleep(2000);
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
			// Click the dropdown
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
				WebElement element = wait1.until(ExpectedConditions.presenceOfElementLocated(By.id("CollabPro")));

				// Verify the element is present
				if (element != null) {
					System.out.println("Element with ID 'CollabPro' is present.");
				}
			} catch (Exception e) {
				System.out.println("Element with ID 'CollabPro' is not present.");
				e.printStackTrace();
				throw e;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// Report_download
//	@Given("download reports production")
//	public void download_reports_production() throws InterruptedException {
//		// Report_Test_merging
////							driver.switchTo().newWindow(WindowType.TAB);
////						     Thread.sleep(2000);
//		try {
//			// Open the URL
//			driver.get("https://product.aiqod.com/");
//
//			// Add an explicit wait for the page to load
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//			// Continue with further steps, e.g., interacting with elements on the page
//			// Example: WebElement element = driver.findElement(By.id("elementId"));
//			// element.click();
//			driver.manage().window().maximize();
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//		Thread.sleep(2000);
//		//
////						   //ASSIGNEE_LOGIN
//		driver.findElement(By.id("userId")).sendKeys("7760953326");
//		Thread.sleep(2000);
//		driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
//		Thread.sleep(2000);
//		driver.findElement(By.id("signIn")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//		Thread.sleep(3000);
//
//		// JavascriptExecutor jse=(JavascriptExecutor) driver;
//		// jse.executeScript("window.scrollBy(0,300)");
//
//		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
//		Thread.sleep(2000);
//
//		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
//		Thread.sleep(2000);
//
//		driver.findElement(By.id("CollabProi")).click();
//		Thread.sleep(2000);
//
//		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("Pt-MCollabProcounter")).click();
//		Thread.sleep(2000);
//
//		driver.findElement(By.xpath("//i[@class='icon fa fa-download fa-1x']")).click();
//		Thread.sleep(2000);
//
//		driver.findElement(By.id("getStatus")).click();
//		Thread.sleep(2000);
//
//		driver.findElement(By.xpath("//button[contains(text(),'×')]")).click();
//		Thread.sleep(2000);
//
//		driver.findElement(By.xpath("//a[@id='down-rep0']//i[@class='icon fa fa-download fa-1x font-size']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("getStatus")).click();
//
//	}

}
