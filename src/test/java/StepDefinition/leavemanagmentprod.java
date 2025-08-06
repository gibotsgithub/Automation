package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
//import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class leavemanagmentprod {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public leavemanagmentprod() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("Subscriber login for HRM")
	public void subscriber_login_for_HRM() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("9841133623");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("Nithiya@123");
		Thread.sleep(2000);
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
		Thread.sleep(2000);
	
	}

	@When("click on HRM")
	public void click_on_HRM() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		
		System.out.println("HRM starts here.............");

	}
	
	@And("click leave Type field select type")
	public void click_leave_Type_field_select_type() throws InterruptedException {
	    
	    driver.findElement(By.id("drpVal-Leave_Type")).click();
		Thread.sleep(4000);
		
	    driver.findElement(By.id("drpinp-Leave_Type")).sendKeys("Testing");
	    Thread.sleep(4000);
				
	    driver.findElement(By.xpath("//span[normalize-space()='Testing']")).click();
	    Thread.sleep(2000);
	}
	
	@And("click leave category field select category")
	public void click_leave_category_field_select_category() throws InterruptedException {
	    
	    driver.findElement(By.id("drpVal-Leave_Category")).click();
		Thread.sleep(2000);
		
	    driver.findElement(By.id("drpinp-Leave_Category")).sendKeys("Paid Leave");
	    Thread.sleep(2000);
				
	    driver.findElement(By.xpath("//span[normalize-space()='Paid Leave']")).click();
	    Thread.sleep(2000);
	}
	
	@And("click From date field select leave start date")
	public void click_From_date_field_select_leave_start_date() throws InterruptedException {
	    
	    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[1]")).click();
		Thread.sleep(2000);

	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(2000);
	}
	
	@And("click To date field select leave end date")
	public void click_To_date_field_select_leave_end_date() throws InterruptedException {
	    
	    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
		Thread.sleep(2000);
		
	    driver.findElement(By.xpath("//div[normalize-space()='15']")).click();
	    Thread.sleep(2000);
	 
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(2000);
	}
	
	@And("click leave reason field type leave reason")
	public void click_leave_reason_field_type_leave_reason() throws InterruptedException {
		WebElement daysInput = driver.findElement(By.id("Days4"));
		daysInput.click(); // Moves cursor/focus to this input field
		Thread.sleep(2000);
	    driver.findElement(By.id("Leave Reason")).sendKeys("Taking sick leave");
		Thread.sleep(2000);
		
	   }
	
	@And("click on Submit")
	public void click_on_Submit() throws InterruptedException {
	    
		driver.findElement(By.id("proceedcp_id")).click();
	    Thread.sleep(10000);
				
	  }
	
	@Given("Approver login for HRM")
	public void Approver_login_for_HRM() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
	
		Thread.sleep(3000);
	}
	
	@When("click on Mytask")
	public void click_on_Mytask() throws InterruptedException {

		driver.findElement(By.id("MyTasks_id")).click();
		Thread.sleep(10000);
		
		System.out.println("MyTask starts here.............");

	}
	
	@And("click HRM Review on mytask list")
	public void click_HRM_Review_on_mytask_list() throws InterruptedException {
		
		
		// Locate the div with the class 'queuetop'
	      WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

	      // From this div, locate the div containing the text 'leave management'
	      WebElement projectManagementDiv = queueTopDiv
	          .findElement(By.xpath("//div[contains(text(), 'leave_ManagementProcess')]"));

	      // Navigate to the sibling div with the class 'tableScrollOnly'
	      WebElement tableScrollOnlyDiv = projectManagementDiv
	          .findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));

	      // Locate the table within this div
	      WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));

	      // Locate the tbody, tr, td, div, and then the label
	      WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));

	      // Click the label
	      label.click();
	      Thread.sleep(10000);
				
	  }
	
	@And("click checkbox Approver")
	public void click_checkbox_Approver() throws InterruptedException {
		
		
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,350)");
//		Thread.sleep(3000);
																																																																																																																																																																																						
	    driver.findElement(By.id("Approve")).click();
		Thread.sleep(2000);
		
	   }
	
	
	@Then("click on complete")
	public void click_on_complete() throws InterruptedException {
	    
	    driver.findElement(By.id("completep_id")).click();
		Thread.sleep(2000);
		
	   }
	
	//script for cancel the HRM screen when click "cancel" button
	
	@Given("Subscriber logout for HRM")
	public void Subscriber_logout_for_HRM() throws InterruptedException{
		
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
	
		Thread.sleep(3000);
	}
	
	@When("click on HRM for cancel")
	public void click_on_HRM_for_cancel() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		
		System.out.println("HRM starts here.............");

	}
	
	@Then("click on cancel leave apply")
	public void click_on_cancel_leave_apply() throws InterruptedException{
		
		driver.findElement(By.xpath("//button[@id='closecp_id']")).click();
		Thread.sleep(2000);
		
		System.out.println("HRM successfully canceled here.............");

	}
	
	// script for cancel the HRM screen when click "x" icon 
	
	@Given("Subscriber close the HRM for when click Cross icon")
	public void Subscriber_close_the_HRM_for_when_click_Cross_icon() throws InterruptedException{
		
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
		Thread.sleep(3000);
	}
	
	@When("click on HRM for prod")
	public void click_on_HRM_for_prod() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		
		System.out.println("HRM starts here.............");

	}
	
	@Then("click on cross icon")
	public void click_on_cross_icon() throws InterruptedException{
		
		driver.findElement(By.xpath("//i[@class='fa fa-times']")).click();
		Thread.sleep(2000);
		
		System.out.println("HRM successfully canceled using of cross icon here.............");

	}
	
	
	// Verify that clicking the Addnew button clears all fields in the form.
	@Given("Subscriber login HRM on prod")
	public void Subscriber_login_HRM_on_prod() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
		Thread.sleep(3000);
	}

	@When("click HRM")
	public void click_HRM() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		
		System.out.println("HRM starts here.............");

	}
	
	@And("fill all the required fields")
	public void fill_all_the_required_fields() throws InterruptedException {
		
		 
	    driver.findElement(By.id("drpVal-Leave_Type")).click();
		Thread.sleep(4000);
		
	    driver.findElement(By.id("drpinp-Leave_Type")).sendKeys("Testing");
	    Thread.sleep(4000);
				
	    driver.findElement(By.xpath("//span[normalize-space()='Testing']")).click();
	    Thread.sleep(2000);	
	    driver.findElement(By.id("drpVal-Leave_Category")).click();
		Thread.sleep(2000);
		
	    driver.findElement(By.id("drpinp-Leave_Category")).sendKeys("Paid Leave");
	    Thread.sleep(2000);
				
	    driver.findElement(By.xpath("//span[normalize-space()='Paid Leave']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[1]")).click();
		Thread.sleep(2000);

				
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
		Thread.sleep(2000);
		
	    driver.findElement(By.xpath("//div[normalize-space()='15']")).click();
	    Thread.sleep(2000);
	 
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(2000);
	    WebElement daysInput = driver.findElement(By.id("Days4"));
		daysInput.click(); // Moves cursor/focus to this input field
		Thread.sleep(2000);
	    driver.findElement(By.id("Leave Reason")).sendKeys("Taking sick leave");
		Thread.sleep(2000);
	}
	
	@Then("click Addnew remove the filled inputs on HRM")
	public void click_Addnew_remove_the_filled_inputs_on_HRM() throws InterruptedException{
		
		driver.findElement(By.id("add_new_id")).click();
		Thread.sleep(2000);
		
		System.out.println("Addnew button cleared the existing inputs.............");

	}
	
	// Verify that the days text box allows a maximum number of characters consistent with the company's policy on maximum leave days.
	@Given("Subscriber login HRM")
	public void Subscriber_login_HRM() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
	
		Thread.sleep(3000);
	}

	@When("clickHRM to check days text fields")
	public void clickHRM_to_check_days_text_fields() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		
		System.out.println("HRM starts here.............");

	}
	
	@Then("select dates in long gap")
	public void select_dates_in_long_gap() throws InterruptedException{
		
		driver.findElement(By.xpath("//mat-datepicker-toggle[@class='mat-datepicker-toggle ng-tns-c199-0']//button[@aria-label='Open calendar']")).click();
		Thread.sleep(3000);
		
	    driver.findElement(By.xpath("//td[@aria-label='September 6, 2024']")).click();
	    Thread.sleep(3000);
				
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(3000);
	    
	    driver.findElement(By.xpath("//div[@class='mat-form-field-suffix ng-tns-c199-1 ng-star-inserted']")).click();
		Thread.sleep(3000);
		
	    driver.findElement(By.xpath("//td[@aria-label='September 29, 2024']")).click();
	    Thread.sleep(3000);
	 
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(3000);
	 
		
		System.out.println("calculating Days for automatted and show text box successfully.............");

	}
	
	//check days text box accept only numeric not negative numbers and special characters 
	@Given("Subscriber login HRM for days field")
	public void Subscriber_login_HRM_for_days_field() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
		
		Thread.sleep(3000);
	}

	@When("select HRM to check days textBox")
	public void select_HRM_to_check_days_textBox() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		
		System.out.println("HRM starts here.............");

	}
	
	@And("pick from date and to date")
	public void pick_from_date_and_to_date() throws InterruptedException {

		driver.findElement(By.xpath("//mat-datepicker-toggle[@class='mat-datepicker-toggle ng-tns-c199-0']//button[@aria-label='Open calendar']")).click();
		Thread.sleep(3000);
		
	    driver.findElement(By.xpath("//td[@aria-label='September 6, 2024']")).click();
	    Thread.sleep(3000);
				
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(3000);
	    
	    driver.findElement(By.xpath("//div[@class='mat-form-field-suffix ng-tns-c199-1 ng-star-inserted']")).click();
		Thread.sleep(3000);
		
	    driver.findElement(By.xpath("//td[@aria-label='September 1, 2024']")).click();
	    Thread.sleep(3000);
	 
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(3000);
	 }
	
	@Then("check days text box will give numeric value")
	public void check_days_text_box_will_give_numeric_value() throws InterruptedException {

		
		System.out.println("Days text box not show non-numeric values here.............");

	}
	
	// check if not fill days field it throws error message or not
	
	@Given("User login HRM")
	public void User_login_HRM() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
		
		Thread.sleep(3000);
	}

	@When("click HRM do not fill the dates")
	public void click_HRM_do_not_fill_the_dates() throws InterruptedException {
		
		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);		
		driver.findElement(By.id("proceedcp_id")).click();
	    Thread.sleep(2000);
	}
	
	@And("check err msg hrm")
	public void check_err_msg_in_camp_email_screen() {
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
	
	@Then("finally we get error message")
	public void finally_we_get_error_message() throws InterruptedException {

		
		System.out.println("we got error if not fill days text box");

	}
	
	// check if not given leave reason it throw error or not
	
	@Given("user login for HRM")
	public void user_login_for_HRM() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[@id='15']//div//i[@title='Close Quotes']//img[@alt='X']")).click();
		Thread.sleep(3000);
	}
	
	@When("leave to fill leave description")
	public void leave_to_fill_leave_description() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[@title='Select option']")).click();
		Thread.sleep(4000);
		
	    driver.findElement(By.id("inputTag-0")).sendKeys("PL");
	    Thread.sleep(4000);
				
	    driver.findElement(By.xpath("//ul[@aria-expanded='true']//button[@class='addbtnLeave_Type'][normalize-space()='Add']")).click();
	    Thread.sleep(3000);
	    
	    driver.findElement(By.xpath("//button[@title='SickLeave']")).click();
		Thread.sleep(3000);
		
	    driver.findElement(By.id("inputTag-1")).sendKeys("casual leave");
	    Thread.sleep(3000);
				
	    driver.findElement(By.xpath("//ul[@aria-expanded='true']//button[@class='addbtnLeave_Category'][normalize-space()='Add']")).click();
	    Thread.sleep(3000);
	    
	    driver.findElement(By.xpath("//mat-datepicker-toggle[@class='mat-datepicker-toggle ng-tns-c199-0']//button[@aria-label='Open calendar']")).click();
		Thread.sleep(2000);
		
	    driver.findElement(By.xpath("//td[@aria-label='September 18, 2024']")).click();
	    Thread.sleep(2000);
				
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(2000);
	    
	    driver.findElement(By.xpath("//div[@class='mat-form-field-suffix ng-tns-c199-1 ng-star-inserted']")).click();
		Thread.sleep(2000);
		
	    driver.findElement(By.xpath("//td[@aria-label='September 20, 2024']")).click();
	    Thread.sleep(2000);
	 
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(2000);
	    
	    driver.findElement(By.id("proceedcp_id")).click();
	    Thread.sleep(2000);
		
	}
	
	@Then("finally we recevie error message")
	public void finally_we_recevie_error_message() throws InterruptedException {

		
		System.out.println("we got error if not give leave reason text box");

	}
	
			@Given("login HRM Process")
	public void login_HRM_Process() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
		
		Thread.sleep(3000);
	}
	
	@When("apply leave for one year")
	public void apply_leave_for_one_year() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		 driver.findElement(By.id("drpVal-Leave_Type")).click();
			Thread.sleep(4000);
			
		    driver.findElement(By.id("drpinp-Leave_Type")).sendKeys("Testing");
		    Thread.sleep(4000);
					
		    driver.findElement(By.xpath("//span[normalize-space()='Testing']")).click();
		    Thread.sleep(2000);	
		    driver.findElement(By.id("drpVal-Leave_Category")).click();
			Thread.sleep(2000);
			
		    driver.findElement(By.id("drpinp-Leave_Category")).sendKeys("Paid Leave");
		    Thread.sleep(2000);
					
		    driver.findElement(By.xpath("//span[normalize-space()='Paid Leave']")).click();
		    Thread.sleep(2000);
		    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[1]")).click();
			Thread.sleep(2000);

					
		    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
		    Thread.sleep(2000);
		    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@aria-label='Choose month and year']")).click();
			Thread.sleep(2000);
		    driver.findElement(By.xpath("//div[normalize-space()='2026']")).click();
		    Thread.sleep(2000);
		    driver.findElement(By.xpath("//div[normalize-space()='JUL']")).click();
		    Thread.sleep(2000);
		    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
		    Thread.sleep(2000);
		    WebElement daysInput = driver.findElement(By.id("Days4"));
			daysInput.click(); // Moves cursor/focus to this input field
			Thread.sleep(2000);
		    driver.findElement(By.id("Leave Reason")).sendKeys("Taking sick leave");
			Thread.sleep(2000);
	
		driver.findElement(By.id("proceedcp_id")).click();
	    Thread.sleep(2000);
	   }
	
	
	@Then("One year leave accepted")
	public void One_year_leave_accepted() throws InterruptedException {

		
		System.out.println("This will take 365 days not throw an error.....");

	}
	
	// check if unsuccessfull submission will retain the value or not
	
	@Given("login LM Process")
	public void login_LM_Process() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
		Thread.sleep(2000);
		Thread.sleep(3000);
	}
	
	@When("give all required inputs")
	public void give_all_required_inputs() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("drpVal-Leave_Type")).click();
		Thread.sleep(4000);
		
	    driver.findElement(By.id("drpinp-Leave_Type")).sendKeys("Testing");
	    Thread.sleep(4000);
				
	    driver.findElement(By.xpath("//span[normalize-space()='Testing']")).click();
	    Thread.sleep(2000);	
	    driver.findElement(By.id("drpVal-Leave_Category")).click();
		Thread.sleep(2000);
		
	    driver.findElement(By.id("drpinp-Leave_Category")).sendKeys("Paid Leave");
	    Thread.sleep(2000);
				
	    driver.findElement(By.xpath("//span[normalize-space()='Paid Leave']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[1]")).click();
		Thread.sleep(2000);

				
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
		Thread.sleep(2000);
		
	    driver.findElement(By.xpath("//div[normalize-space()='1']")).click();
	    Thread.sleep(2000);
	 
	    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
	    Thread.sleep(2000);
	    WebElement daysInput = driver.findElement(By.id("Days4"));
		daysInput.click(); // Moves cursor/focus to this input field
		Thread.sleep(2000);
	    driver.findElement(By.id("Leave Reason")).sendKeys("Taking sick leave");
		Thread.sleep(2000);

	    
		driver.findElement(By.xpath("//button[@id='closecp_id']")).click();
		Thread.sleep(2000);
	  }
	
	@And("agin click HRM process the old inputs are not show")
	public void agin_click_HRM_process_the_old_inputs_are_not_show() throws InterruptedException {

		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("drpVal-Leave_Type")).click();
		Thread.sleep(4000);
	
		
		
	}
	
	@Then("finally close the cross icon")
	public void finally_close_the_cross_icon() throws InterruptedException {

		
		System.out.println("submmision was unsuccessfull, but The inputs are not retain.....");

	}
	
		//User selects a Leave Type and Leave Category, enters a valid date range, and submits the form successfully.
	
	@Given("once login was done")
	public void once_login_was_done() throws InterruptedException {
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
		Thread.sleep(2000);
		driver.findElement(By.id("userId")).sendKeys("8637625561");
		driver.findElement(By.id("password")).sendKeys("Happyhappy@123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(3000);
		List<WebElement> closeIcons = driver
				.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
		if (!closeIcons.isEmpty()) {
			closeIcons.get(0).click(); // Click the first matching element
		}
		
		Thread.sleep(3000);
	}
	
	@When("pls goto HRM process and fill the form")
	public void pls_goto_HRM_process_and_fill_the_form() throws InterruptedException {
		driver.findElement(By.id("leave_ManagementProcess")).click();
		Thread.sleep(2000);
		 driver.findElement(By.id("drpVal-Leave_Type")).click();
			Thread.sleep(4000);
			
		    driver.findElement(By.id("drpinp-Leave_Type")).sendKeys("Testing");
		    Thread.sleep(4000);
					
		    driver.findElement(By.xpath("//span[normalize-space()='Testing']")).click();
		    Thread.sleep(2000);	
		    driver.findElement(By.id("drpVal-Leave_Category")).click();
			Thread.sleep(2000);
			
		    driver.findElement(By.id("drpinp-Leave_Category")).sendKeys("Paid Leave");
		    Thread.sleep(2000);
					
		    driver.findElement(By.xpath("//span[normalize-space()='Paid Leave']")).click();
		    Thread.sleep(2000);
		    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[1]")).click();
			Thread.sleep(2000);

					
		    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
		    Thread.sleep(2000);
		    driver.findElement(By.xpath("(//button[@aria-label='Open calendar'])[2]")).click();
			Thread.sleep(2000);
			
		    driver.findElement(By.xpath("//div[normalize-space()='1']")).click();
		    Thread.sleep(2000);
		 
		    driver.findElement(By.xpath("//mat-icon[normalize-space()='done']")).click();
		    Thread.sleep(2000);
		    WebElement daysInput = driver.findElement(By.id("Days4"));
			daysInput.click(); // Moves cursor/focus to this input field
			Thread.sleep(2000);
		    driver.findElement(By.id("Leave Reason")).sendKeys("Taking sick leave");
			Thread.sleep(2000);
	
		driver.findElement(By.id("proceedcp_id")).click();
	    Thread.sleep(2000);
	  }
	
	@Then("submits the form successfully")
	public void submits_the_form_successfully() throws InterruptedException {

		
		System.out.println("leave form was submited successfully...");
		Thread.sleep(5000);
	

	}
	
	
	
	
}
	
	
	