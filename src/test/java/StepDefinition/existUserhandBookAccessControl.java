package StepDefinition;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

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

public class existUserhandBookAccessControl {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public existUserhandBookAccessControl() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("Subscriber login and upload handbook pdf file")
	public void Subscriber_login_and_upload_handbook_pdf_file() throws Exception {

		try {
			// Subscriber_LOGIN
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
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("upload file for access control")
	public void upload_file_for_access_control() throws Exception {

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
				Thread.sleep(1000);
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
						"C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Policies-and-Procedures-Manual.pdf");

				Thread.sleep(4000);

			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("Subscriber will give access to one user")
	public void Subscriber_will_give_access_to_one_user() throws InterruptedException {

		try {

			driver.findElement(By.xpath("//button[@title='Access Control']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Filter Search']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-0")).sendKeys("Thenmozhi L");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Thenmozhi L']")).click();
			Thread.sleep(2000);
			// Array to store XPath expressions for each checkbox
			String[] checkboxXpaths = { "(//input[@id='subActive'])[1]", // Edit checkbox
					"(//input[@id='subActive'])[2]", // View checkbox
					"(//input[@id='subActive'])[3]" // Delete checkbox
			};

			// Loop through each XPath expression
			for (String xpath : checkboxXpaths) {
				// Locate the checkbox using the current XPath
				WebElement checkbox = driver.findElement(By.xpath(xpath));

				// Select the checkbox if it's not already selected
				if (!checkbox.isSelected()) {
					checkbox.click();
				}

				// Pause for 2 seconds
				Thread.sleep(2000);
			}

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@tooltip='Add Permission']")).click();
			Thread.sleep(2000);

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("Click on save access control")
	public void Click_on_save_access_control() throws InterruptedException {

		try {
			driver.findElement(By.xpath("//button[normalize-space()='Save Access Control']")).click();
			Thread.sleep(3000);

			driver.findElement(By.xpath("//span[normalize-space()='Upload']")).click();
			Thread.sleep(7000);
			// Check if the "No" button in the popup is present
			try {
				WebElement noButton = driver.findElement(By.xpath("//button[normalize-space()='No']"));
				if (noButton.isDisplayed()) {
					noButton.click();
					System.out.println("Popup encountered and clicked on 'No' button.");
				}
			} catch (NoSuchElementException e) {
				System.out.println("Popup was not displayed; proceeding with the rest of the test.");
			}
			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("Subcriber has successfully uploaded file and gave access to one user")
	public void Subcriber_has_successfully_uploaded_file_and_gave_access_to_one_user() {
		System.out.println("Subcriber has successfully uploaded file and gave access to one user");
	}

	@Given("user login and click on dms to check access got")
	public void user_login_and_click_on_dms_to_check_access_got() throws Exception {
		try {
			// driver.switchTo().newWindow(WindowType.TAB);
			Thread.sleep(180000);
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
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("click on dms and view the file")
	public void click_on_dms_and_view_the_file() throws InterruptedException {

		try {
			driver.findElement(By.id("DMS_id")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("searchElement")).sendKeys("Policies-and-Procedures-Manual");
			Thread.sleep(5000);
			driver.findElement(By.xpath("//div[@class='input-group-btn']//button[@type='submit']")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("view0")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("user successfully got the access")
	public void user_successfully_got_the_access() {
		System.out.println("user successfully got the access");
	}

	@Given("Subscriber login to give access to another user from dms")
	public void Subscriber_login_to_give_access_to_another_user_from_dms() throws InterruptedException {
		try {
			// Thread.sleep(180000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@When("Subscriber clicked on dms to give access to another user")
	public void Subscriber_clicked_on_dms_to_give_access_to_another_user() throws InterruptedException {

		try {
			driver.findElement(By.id("DMS_id")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("Subscriber clicked on ownership button")
	public void Subscriber_clicked_on_ownership_button() throws InterruptedException {

		try {
			driver.findElement(By.id("Ownership0")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("Subscriber will give access to another user")
	public void Subscriber_will_give_access_to_another_user() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Filter Search']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-0")).sendKeys("Nithiya Priya");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Nithiya Priya']")).click();
			Thread.sleep(2000);
			// Array to store XPath expressions for each checkbox
			String[] checkboxXpaths = { "(//input[@id='subActive'])[1]", // Edit checkbox
					"(//input[@id='subActive'])[2]", // View checkbox
					"(//input[@id='subActive'])[3]" // Delete checkbox
			};

			// Loop through each XPath expression
			for (String xpath : checkboxXpaths) {
				// Locate the checkbox using the current XPath
				WebElement checkbox = driver.findElement(By.xpath(xpath));

				// Select the checkbox if it's not already selected
				if (!checkbox.isSelected()) {
					checkbox.click();
				}

				// Pause for 2 seconds
				Thread.sleep(2000);
			}

			driver.findElement(By.xpath("//button[@tooltip='Add Permission']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Save Access Control']")).click();
			Thread.sleep(3000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Then("Subsciber has successfully given access to another user from DMS")
	public void Subsciber_has_successfully_given_access_to_another_user_from_DMS() {
		System.out.println("Subsciber has successfully given access to another user from DMS");
	}

	// Another user check if he got access
	@Given("Another user login to check if he got access")
	public void Another_user_login_to_check_if_he_got_access() throws Exception {
		try {
			// driver.switchTo().newWindow(WindowType.TAB);
			// Thread.sleep(10000);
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

	@When("Another user click on dms and view the file")
	public void Another_user_click_on_dms_and_view_the_file() throws InterruptedException {

		try {
			driver.findElement(By.id("DMS_id")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("handbook")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("view0")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("Another user successfully got the access")
	public void Another_user_successfully_got_the_access() {
		System.out.println("user successfully got the access");
	}

	// give access to all users
	@Given("Subscriber login to give access to all users")
	public void Subscriber_login_to_give_access_to_all_users() throws Exception {
		try {
			// ASSIGNEE_LOGIN
//			Thread.sleep(20000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Subscriber will try to upload a file and give access to all users")
	public void Subscriber_will_try_to_upload_a_file_and_give_access_to_all_users() throws Exception {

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
						"C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\finalwatertwo.pdf");

				Thread.sleep(4000);

			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on access controll icon")
	public void click_on_access_controll_icon() throws InterruptedException {

		try {
			driver.findElement(By.xpath("//button[@title='Access Control']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("select all users")
	public void select_all_users() throws InterruptedException {

		try {
			driver.findElement(By.xpath("//button[@title='Filter Search']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("inputTag-0")).sendKeys("All Users");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='All Users']")).click();
			Thread.sleep(2000);
			// Array to store XPath expressions for each checkbox
			String[] checkboxXpaths = { "(//input[@id='subActive'])[1]", // Edit checkbox
					"(//input[@id='subActive'])[2]", // View checkbox
					"(//input[@id='subActive'])[3]" // Delete checkbox
			};

			// Loop through each XPath expression
			for (String xpath : checkboxXpaths) {
				// Locate the checkbox using the current XPath
				WebElement checkbox = driver.findElement(By.xpath(xpath));

				// Select the checkbox if it's not already selected
				if (!checkbox.isSelected()) {
					checkbox.click();
				}

				// Pause for 2 seconds
				Thread.sleep(2000);
			}

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@tooltip='Add Permission']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Save Access Control']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Upload']")).click();
			Thread.sleep(8000);
			// Check if the "No" button in the popup is present
			try {
				WebElement noButton = driver.findElement(By.xpath("//button[normalize-space()='No']"));
				if (noButton.isDisplayed()) {
					noButton.click();
					System.out.println("Popup encountered and clicked on 'No' button.");
				}
			} catch (NoSuchElementException e) {
				System.out.println("Popup was not displayed; proceeding with the rest of the test.");
			}
			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Then("Subsciber has successfully given access to all user")
	public void Subsciber_has_successfully_given_access_to_all_user() {
		System.out.println("Subsciber has successfully given access to all user");
	}

	@Given("Subscriber login to give access based on single dept")
	public void Subscriber_login_to_give_access_based_on_single_dept() throws Exception {
		try {
			// ASSIGNEE_LOGIN
//			Thread.sleep(20000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Subscriber will try to upload a file and give access based on single dept")
	public void Subscriber_will_try_to_upload_a_file_and_give_access_based_on_single_dept() throws Exception {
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
						"C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\wildlifeTwo.pdf");

				Thread.sleep(5000);

//					driver.findElement(By.id("uploadDocument")).click();
//					Thread.sleep(2000);
			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("click on access controll icon to give access for single dept")
	public void click_on_access_controll_icon_to_give_access_for_single_dept() throws InterruptedException {
		try {
			Thread.sleep(5000);
			driver.findElement(By.xpath("//button[@title='Access Control']")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@And("select single dept")
	public void select_single_dept() throws InterruptedException {
		try {
			driver.findElement(By.id("departmentAccess")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Select data']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@aria-label='Search']")).sendKeys("Hr");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[@class='text']")).click();
			Thread.sleep(2000);
			WebElement outsideElement = driver.findElement(By.xpath("//body")); // You can target the body or any
																				// element outside the dropdown
			outsideElement.click(); // Click outside the dropdown
			Thread.sleep(2000);
			// Array to store XPath expressions for each checkbox
			String[] checkboxXpaths = { "(//input[@id='subActive'])[1]", // Edit checkbox
					"(//input[@id='subActive'])[2]", // View checkbox
					"(//input[@id='subActive'])[3]" // Delete checkbox
			};

			// Loop through each XPath expression
			for (String xpath : checkboxXpaths) {
				// Locate the checkbox using the current XPath
				WebElement checkbox = driver.findElement(By.xpath(xpath));

				// Select the checkbox if it's not already selected
				if (!checkbox.isSelected()) {
					checkbox.click();
				}

				// Pause for 2 seconds
				Thread.sleep(2000);
			}
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@tooltip='Add Permission']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Save Access Control']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Upload']")).click();
			Thread.sleep(2000);
			// Check if the "No" button in the popup is present
			try {
				WebElement noButton = driver.findElement(By.xpath("//button[normalize-space()='No']"));
				if (noButton.isDisplayed()) {
					noButton.click();
					System.out.println("Popup encountered and clicked on 'No' button.");
				}
			} catch (NoSuchElementException e) {
				System.out.println("Popup was not displayed; proceeding with the rest of the test.");
			}
			Thread.sleep(5000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@Then("Subsciber has successfully given access to single dept")
	public void Subsciber_has_successfully_given_access_to_single_dept() {
		System.out.println("Subsciber has successfully given access to single dept");
	}

	@Given("Subscriber login to give by default access")
	public void Subscriber_login_to_give_by_default_access() throws Exception {
		try {
//			Thread.sleep(20000);
			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
			driver.findElement(By.id("fav-sub-process-Handbook (Upload)")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("upload file to give by default access")
	public void upload_file_to_give_by_default_access() throws Exception {
		try {
			// categary_dropdown
			Thread.sleep(1000);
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
				Thread.sleep(1000);
			}

			// subcat_dropdown
			Thread.sleep(1000);
			WebElement subCatDropdown = driver.findElement(By.xpath("//*[@id='SubCategory']/ng-select/div/div/div[2]"));
			subCatDropdown.click();
			Thread.sleep(1000);
//						WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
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
						"C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\waterBasedfinal.pdf");

				Thread.sleep(4000);

				driver.findElement(By.xpath("//button[@title='Access Control']")).click();
				Thread.sleep(2000);

				driver.findElement(By.xpath("//input[@value='Role']")).click();
				Thread.sleep(2000);
				driver.findElement(By.id("Selectmultidrp-FilterType")).click();
				Thread.sleep(2000);
				// Array to store XPath expressions for each checkbox
				String[] checkboxXpaths = { "(//input[@id='subActive'])[1]", // Edit checkbox
						"(//input[@id='subActive'])[2]", // View checkbox
						"(//input[@id='subActive'])[3]" // Delete checkbox
				};

				// Loop through each XPath expression
				for (String xpath : checkboxXpaths) {
					// Locate the checkbox using the current XPath
					WebElement checkbox = driver.findElement(By.xpath(xpath));

					// Select the checkbox if it's not already selected
					if (!checkbox.isSelected()) {
						checkbox.click();
					}

					// Pause for 2 seconds
					Thread.sleep(2000);
				}
				Thread.sleep(2000);
				// set default
				driver.findElement(By.id("setDefaultAccess")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[normalize-space()='Save Access Control']")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//span[normalize-space()='Upload']")).click();
				Thread.sleep(2000);
				// Check if the "No" button in the popup is present
				try {
					WebElement noButton = driver.findElement(By.xpath("//button[normalize-space()='No']"));
					if (noButton.isDisplayed()) {
						noButton.click();
						System.out.println("Popup encountered and clicked on 'No' button.");
					}
				} catch (NoSuchElementException e) {
					System.out.println("Popup was not displayed; proceeding with the rest of the test.");
				}
				Thread.sleep(5000);

				// driver.findElement(By.xpath("//button[@tooltip='Add Permission']")).click();
				// Thread.sleep(2000);

			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("Subscriber can give by default access")
	public void Subscriber_can_give_by_default_access() {
		System.out.println("Subscriber can give by default access");
	}

	// Last scenarios for deleting upload files
//	@Given("Subscriber login to give by deleteing the file")
//	public void Subscriber_login_to_give_by_deleteing_the_file() throws Exception {
//		try {
//			// driver.switchTo().newWindow(WindowType.TAB);
//			Thread.sleep(180000);
//			driver.get("https://product.aiqod.com/");
//			driver.manage().window().maximize();
//			Thread.sleep(2000);
//
//			driver.findElement(By.id("userId")).sendKeys("7760953326");
//			Thread.sleep(2000);
//			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
//			Thread.sleep(2000);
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
//
//	}
//
//	@When("subscriber click the dms and view file inside of handbook")
//	public void subscriber_click_the_dms_and_view_file_inside_of_handbook() throws InterruptedException {
//
//		try {
//			Thread.sleep(2000);
//			driver.findElement(By.id("DMS_id")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("handbook")).click();
//			Thread.sleep(2000);
//			
//			//first file
//			driver.findElement(By.id("view0")).click();
//			Thread.sleep(4000);
//			driver.findElement(By.xpath("//div[@class='modal-header']//span[@aria-hidden='true'][normalize-space()='×']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("delete0")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@id='confrimYes']")).click();
//			Thread.sleep(3000);
//			
//			// second file
//			driver.findElement(By.id("view0")).click();
//			Thread.sleep(4000);
//			driver.findElement(By.xpath("//div[@class='modal-header']//span[@aria-hidden='true'][normalize-space()='×']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("delete0")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@id='confrimYes']")).click();
//			Thread.sleep(3000);
//			
//			//third file
//			driver.findElement(By.id("view0")).click();
//			Thread.sleep(4000);
//			driver.findElement(By.xpath("//div[@class='modal-header']//span[@aria-hidden='true'][normalize-space()='×']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("delete0")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@id='confrimYes']")).click();
//			Thread.sleep(3000);
//			
//			
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//			throw e;
//		}
//	}
//
//	@Then("start deleting above uploaded files")
//	public void start_deleting_above_uploaded_files() {
//		System.out.println("user successfully got the access");
//	}

}
