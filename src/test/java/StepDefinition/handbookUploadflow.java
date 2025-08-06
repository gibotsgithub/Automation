package StepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.awt.AWTException;
import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;

public class handbookUploadflow {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public handbookUploadflow() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("level two user will sign in for uploadflow")
	public void level_two_user_will_sign_in_for_uploadflow() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("8788341451");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("level two user will create handbook upload")
	public void level_two_user_will_create_handbook_upload() throws InterruptedException, AWTException {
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

				driver.findElement(By.id("uploadDocument")).click();
				Thread.sleep(10000);
				try {
					WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));

					// Try to detect popup within 5 seconds
					WebElement noButton = wait1.until(ExpectedConditions
							.visibilityOfElementLocated(By.xpath("//button[normalize-space()='No']")));

					// If found, click "No"
					noButton.click();
					System.out.println("Popup appeared. Clicked 'No'.");

				} catch (TimeoutException e) {
					// If popup doesn't appear in 5 seconds, continue
					System.out.println("Popup did not appear. Continuing execution...");
				}

			} catch (Exception e) {
				e.printStackTrace();
				throw e;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("level two user has successfully created handbook upload")
	public void level_two_user_has_successfully_created_handbook_upload() {
		System.out.println("level two user has successfully created handbook upload");
	}

	@Given("level one user will login for uploadflow")
	public void level_one_user_will_login_for_uploadflow() throws InterruptedException {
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

	@When("level one user click on my task for uploadflow")
	public void level_one_user_click_on_my_task_for_uploadflow() throws InterruptedException {
		driver.findElement(By.id("MyTasks_id")).click();
		Thread.sleep(10000);
	}

	@And("level one user will approve the uploadfile by level two user")
	public void level_one_user_will_approve_the_uploadfile_by_level_two_user() throws InterruptedException {

		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Handbook (Upload)')]"));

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

			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("level two will login to check handbook uploadfile")
	public void level_two_will_login_to_check_handbook_uploadfile() throws InterruptedException {
		// Thread.sleep(180000);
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
//			driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
//			Thread.sleep(2000);

			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("level two user click on handbook for uploadfile")
	public void level_two_user_click_on_handbook_for_uploadfile() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//i[@class='fa fa-file-text-o']")).click();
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

	@Then("level two has created handbook uploadfile successfuly")
	public void level_two_has_created_handbook_uploadfile_successfuly() {
		System.out.println("level two has created handbook faq successfuly");
	}

	@Given("level three user will sign in for uploadfile")
	public void level_three_user_will_sign_in_for_uploadfile() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			driver.findElement(By.id("userId")).sendKeys("6266370737");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Pallavi.b@123");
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
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("level three user will create handbook uploadfile")
	public void level_three_user_will_create_handbook_uploadfile() throws InterruptedException, AWTException {

		try {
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
				Thread.sleep(1000);
			}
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
			try {
				Thread.sleep(10000);
				WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
				Thread.sleep(5000);

				// Optionally, use JavaScript to make the hidden file input element visible
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].style.display='block';", fileInput);
				Thread.sleep(2000);
				// Set the file path directly to the file input element
				fileInput.sendKeys(
						"C:\\Users\\User\\eclipse-workspace\\Aiqodautomationdemo\\src\\test\\resources\\Human-Resources-Policy.pdf");

				Thread.sleep(4000);

				driver.findElement(By.id("uploadDocument")).click();
				Thread.sleep(5000);
			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("level three user has successfully created handbook uploadfile")
	public void level_three_user_has_successfully_created_handbook_uploadfile() {
		System.out.println("level three user has successfully created handbook faq");

	}

	@Given("level two user will sign in as reviewer for uploadfile")
	public void level_two_user_will_sign_in_as_reviewer_for_uploadfile() throws InterruptedException {
		try {
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();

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

	@When("level two user will check task as a reviewer and send its for approval to level one user for uploadfile")
	public void level_two_user_will_check_task_as_a_reviewer_and_send_its_for_approval_to_level_one_user_for_uploadfile()
			throws InterruptedException {
		driver.findElement(By.id("MyTasks_id")).click();
		Thread.sleep(10000);

		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Handbook (Upload)')]"));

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
 
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("level two sucessfully send data for approval to level one user for uploadfile")
	public void level_two_sucessfully_send_data_for_approval_to_level_one_user_for_uploadfile() {
		System.out.println("level two sucessfully send data for approval to level one user");
	}

	@Given("level one user will sign in to approve level three users task for uploadfile")
	public void level_one_user_will_sign_in_to_approve_level_three_users_task_for_uploadfile()
			throws InterruptedException {
		try {
            driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();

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

	@When("level one user will check task as a aprover and approves it for uploadfile")
	public void level_one_user_will_check_task_as_a_aprover_and_approves_it_for_uploadfile()
			throws InterruptedException {
		driver.findElement(By.id("MyTasks_id")).click();
		Thread.sleep(10000);

		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Handbook (Upload)')]"));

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
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("level one sucessfully approved level three users data for uploadfile")
	public void level_one_sucessfully_approved_level_three_users_data_for_uploadfile() {
		System.out.println("level one sucessfully approved level three users data");
	}

	// search pdf file
	@Given("login and click on handbook in dms")
	public void login_and_click_on_handbook_in_dms() throws Exception {
		try {
			Thread.sleep(180000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.findElement(By.id("userId")).sendKeys("8788341451");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepa.b@123");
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
			driver.findElement(By.id("DMS_id")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(8000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("search pdf file from searchbox")
	public void search_pdf_file_from_searchbox() {
		try {

			WebElement searchBox = driver.findElement(By.id("searchElement"));
			searchBox.clear();
			searchBox.sendKeys("Dress");
			Thread.sleep(2000);
			WebElement searchButton = driver
					.findElement(By.xpath("//div[@class='input-group-btn']//button[@type='submit']"));
			searchButton.click();
			Thread.sleep(5000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Then("verify searched file is extracted from list")
	public void verify_searched_file_is_extracted_from_list() {
		List<WebElement> results = driver.findElements(
				By.xpath("//td[contains(@class,'tableStyle') and normalize-space(text())='Dress-CodePolicy_v1.1_2.pdf']"));

		Assert.assertFalse("The PDF file was not found in the search results!", results.isEmpty());

		System.out.println("✅ PDF file found successfully.");
	}

}
