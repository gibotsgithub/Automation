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

public class existChatgenieFileAuto {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public existChatgenieFileAuto() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login for chatgenie file upload")
	public void login_for_chatgenie_file_upload() throws Exception {
		try {
			// DEEPA_LOGIN
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9841133623");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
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

	@When("click on file upload chatgenie")
	public void click_on_file_upload_chatgenie() {
		try {
			driver.findElement(By.id("fav-sub-process-Chat Upload")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("select cat and subcat for file upload chatgenie")
	public void select_cat_and_subcat_for_file_upload_chatgenie() throws InterruptedException {
		try {
			// categary_dropdown
			Thread.sleep(2000);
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
				Thread.sleep(1000);
			} catch (Exception e) {
				// Option not found, click on "Add" or similar fallback button
				WebElement addNewOption = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), 'Add')]")));
				addNewOption.click();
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
			Thread.sleep(1000);
			try {
				// Try to select existing subcategory
				WebElement subCatOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//div[@role='option']//span[contains(text(), 'subCat')]")));
				subCatOption.click();
				Thread.sleep(1000);
			} catch (Exception e1) {
				// If the project does not exist, add a new one
				wait.until(ExpectedConditions.elementToBeClickable(
						By.xpath("//button[@class='mat-focus-indicator addbtn addbtncs mat-button mat-button-base']")))
						.click();
				Thread.sleep(1000);

			}
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(8000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on choose file for chatgenie")
	public void click_on_choose_file_for_chatgenie() throws Exception {
		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, use JavaScript to make the hidden file input element visible
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Set the file path directly to the file input element
			fileInput.sendKeys(
					"C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\invoiceSeventeen.pdf");

			Thread.sleep(4000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Ensure the exception causes the test to fail
		}

	}

	@And("click on upload button in chatgenie")
	public void click_on_upload_button_in_chatgenie() throws Exception {
//		try {
//			Thread.sleep(2000);
//			driver.findElement(By.id("uploadDocument")).click();
//			Thread.sleep(10000);
//			// Check if the "No" button in the popup is present
//	        try {
//	            WebElement noButton = driver.findElement(By.xpath("//button[normalize-space()='No']"));
//	            if (noButton.isDisplayed()) {
//	                noButton.click();
//	                System.out.println("Popup encountered and clicked on 'No' button.");
//	            }
//	        } catch (NoSuchElementException e) {
//	            System.out.println("Popup was not displayed; proceeding with the rest of the test.");
//	        }
//	        Thread.sleep(5000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			 throw e; // Ensure the exception causes the test to fail
//		}

		// updated code
		try {
			// Click the upload button
			driver.findElement(By.id("uploadDocument")).click();

			// Wait for a few seconds (or use WebDriverWait for dynamic waits)
			Thread.sleep(2000);

			// Check if the "No" button exists
			if (!driver.findElements(By.xpath("//button[normalize-space()='No']")).isEmpty()) {
				WebElement noButton = driver.findElement(By.xpath("//button[normalize-space()='No']"));
				noButton.click();
				System.out.println("Popup encountered and clicked on 'No' button.");
			} else {
				System.out.println("Popup not displayed; proceeding with the rest of the test.");
			}

			// Proceed with the rest of the test
			Thread.sleep(2000); // Replace with further test steps as needed
			System.out.println("Upload button clicked successfully.");
		} catch (Exception e) {
			e.printStackTrace();
			throw e; // Fail the test only for unexpected exceptions
		}

	}

	@Then("successfully uploaded chatgenie file")
	public void successfully_uploaded_chatgenie_file() throws InterruptedException {
		System.out.println("successfully uploaded chatgenie file");
		Thread.sleep(60000);
	}

	@Given("login of approver to approve file upload task")
	public void login_of_approver_to_approve_file_upload_task() throws Exception {
		try {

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
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click my task to approver chatgenie file upload")
	public void click_my_task_to_approver_chatgenie_file_upload() throws Exception {
		try {
			driver.findElement(By.xpath("//div[@id='fav-process-Chat Genie']//i[@class='fa fa-list']")).click();
			// driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("select approve dropdown")
	public void select_approve_dropdown() throws Exception {
		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Chat FAQ'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Chat Upload')]"));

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
//			Thread.sleep(2000);
//			driver.findElement(By.id("drpVal-Action")).click();
//			Thread.sleep(2000); // button[@title='Revise']
//			driver.findElement(By.id("drpinp-Action")).sendKeys("Approved");
//			Thread.sleep(2000);
//			Actions actions = new Actions(driver);
//			actions.sendKeys(Keys.ENTER).perform();
//			// driver.findElement(By.xpath("//span[@class='text'][normalize-space()='Approved']")).click();
//			Thread.sleep(2000); // span[normalize-space()='Approved']

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on complete to approve file upload task for chatgenie")
	public void click_on_complete_to_approve_file_upload_task_for_chatgenie() throws InterruptedException {

		try {
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to view uploaded file present in dms")
	public void login_to_view_uploaded_file_present_in_dms() throws Exception {
		try {
			Thread.sleep(120000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("9841133623");

			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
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

	@When("click on dms button to view pdf file")
	public void click_on_dms_button_to_view_pdf_file() {
		try {
			driver.findElement(By.xpath("//div[@title='Documents']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Chat-Genie")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("click on view eys button to view file")
	public void click_on_view_eys_button_to_view_file() throws InterruptedException {
		try {
			driver.findElement(By.id("view0")).click();
			Thread.sleep(10000);
			driver.findElement(By.xpath("//div[@class='modal-header']//button[@aria-label='Close']")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("delete0")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

}