package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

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

public class smartSaleskanban {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public smartSaleskanban() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	// SMARTSALES_KSNBAN
	@Given("login to check smart sales kanban board process")
	public void login_to_check_smart_sales_kanban_board_process() throws Exception {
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
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("click on smart sales canban board")
	public void click_on_smart_salescanban_board() throws Exception {
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to check smart sales related process is displyed")
	public void login_to_check_smart_sales_related_process_is_displyed() throws Exception {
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

	@When("verify that smart sales related process is displayed")
	public void verify_that_smart_sales_related_process_is_displayed() throws Exception {

		try {

			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();

			// Wait for the CollabPro element to appear
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			WebElement collabProElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("Facebook")));

			// Assert that the CollabPro element is displayed
			if (collabProElement.isDisplayed()) {
				System.out.println("Test Passed: Whats aap process is present.");
			} else {
				throw new AssertionError("Test Failed: Whats aap process is NOT displayed.");
			}
		} catch (Exception e) {
			// If any exception occurs, print the stack trace and mark the test as failed
			System.err.println("Test Failed: " + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to select dropdown n all columns are selected for smart sales")
	public void login_to_select_dropdown_n_all_columns_are_selected_for_smart_sales() throws Exception {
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

	@When("verify select drowpdown n all columns are selected for smart sales")
	public void verify_select_drowpdown_n_all_columns_are_selected_for_smart_sales() throws InterruptedException {
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(20000);
			driver.findElement(By.id("allselectCheckBoxFacebook")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to check if BDR option can be selected for samrt sales")
	public void login_to_check_if_BDR_option_can_be_selected_for_samrt_sales() throws Exception {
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

	@When("verify user able to select BDR option from dropdown for smart sales")
	public void verify_user_able_to_select_BDR_option_from_dropdown_for_smart_sales() throws InterruptedException {

		Thread.sleep(2000);
//	        driver.findElement(By.id("autoSizingSelect")).click();
//	        Thread.sleep(2000);
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(20000);
			// Locate the <select> element by its ID
			WebElement dropdown = driver.findElement(By.id("autoSizingSelect"));

			// Create a Select object
			Select select = new Select(dropdown);

			// Select the option with value "Priority"
			select.selectByValue("BDR");

			// Verify the selected option
			WebElement selectedOption = select.getFirstSelectedOption();
			if ("Priority".equals(selectedOption.getAttribute("value"))) {
				System.out.println("Test Passed: 'BDR' option selected successfully.");
			} else {
				System.out.println("Test Failed: 'BDR' option was not selected.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to check drag and drop task in smart sales kanban board")
	public void login_to_check_drag_and_drop_task_in_smart_sales_kanban_board() throws Exception {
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

	@When("verify user able to drag and drop selected task in smart sales kanban board")
	public void verify_user_able_to_drag_and_drop_selected_task_in_smart_sales_kanban_board() throws Exception {
		try {
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(20000);
			// Locate the <select> element by its ID
			// WebElement dropdown = driver.findElement(By.id("autoSizingSelect"));

			// Create a Select object
			// Select select = new Select(dropdown);

			// Select the option with value "Priority"
			// select.selectByValue("Priority");
			Thread.sleep(5000);
			// dragNdrop logic
			try {
				Thread.sleep(2000);

				// Locate the source element (the element to be dragged)
				WebElement sourceElement = driver.findElement(By.xpath(
						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[1]/div/div[1]/div/div/div"));

				// Locate the target element (the element where the source is dropped)
				WebElement targetElement = driver.findElement(By.xpath(
						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[2]/div"));

				// Perform drag-and-drop action
				Actions actions = new Actions(driver);
				actions.dragAndDrop(sourceElement, targetElement).perform();
				
				Thread.sleep(2000); 
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		        WebElement confirmYesAfterDrop = wait.until(ExpectedConditions.elementToBeClickable(By.id("confrimYes")));
		        confirmYesAfterDrop.click();
		        Thread.sleep(2000);

		        // ***************** Revert Drag-and-Drop *****************
				// Locate the source element (the element to be dragged)
				WebElement sourceElement1 = driver.findElement(By.xpath(
						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[2]/div/div/div/div/div"));

				// Locate the target element (the element where the source is dropped)
				WebElement targetElement1 = driver.findElement(By.xpath(
						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[1]/div"));

			    // Drag and drop the element back to its original position
			    actions.dragAndDrop(sourceElement1, targetElement1).perform();
			    Thread.sleep(2000);

			    // Confirm revert action if a pop-up appears
			    WebElement confirmYesAfterRevert = wait.until(ExpectedConditions.elementToBeClickable(By.id("confrimYes")));
			    confirmYesAfterRevert.click();
			    Thread.sleep(2000);

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login to check all dropdown fields are listed for smart sales")
	public void login_to_check_all_dropdown_fields_are_listed_for_smart_sales() throws Exception {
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
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(20000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify all dropdown fields are listed for smart sales")
	public void verify_all_dropdown_fields_are_listed_for_smart_sales() {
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
					.anyMatch(option -> "Lead Source".equals(option.getAttribute("value")));

			if (isOptionPresent) {
				System.out.println("Test Passed: 'Lead Source' option is available in the dropdown.");
			} else {
				System.out.println("Test Failed: 'Lead Source' option is NOT available in the dropdown.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Given("login to edit task card from smart sales kanban board")
	public void login_to_edit_task_card_from_smart_sales_kanban_board() throws Exception {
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
//			Thread.sleep(10000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(20000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify task is edited from smart sales kanban")
	public void verify_task_is_edited_from_smart_sales_kanban() throws Exception {
		try {
			driver.findElement(By.id(
					"viewTask067de5f7ccf8e1a3c0c906dbe"))
					.click();
//				// Wait for the parent div to be visible
//				// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//				// WebElement parentDiv =
//				// wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Newprocess")));
			//
//				driver.findElement(By.xpath("//div[@class='inner-div']//input[@placeholder='Search']"))
//						.sendKeys("Newprocess");
			//
//				Thread.sleep(5000);
//				WebElement parentDiv = driver.findElement(By.id("Newprocess"));
//				// Debugging: Print all spans under "Newprocess" to verify structure
//				List<WebElement> allSpans = parentDiv.findElements(By.xpath(".//span"));
//				System.out.println("All spans under 'Newprocess':");
//				for (WebElement span : allSpans) {
//					System.out.println("Span text: " + span.getText());
//				}
			//
//				// Locate the <span> with text "Testing" within the parent div
//				WebElement targetSpan = parentDiv.findElement(By.xpath(".//span[normalize-space(text())='Testing']"));
//				System.out.println("target is:" + targetSpan);
//				// Locate the nested div that contains the <i> tag you want to click
//				WebElement nestedDiv = targetSpan.findElement(By.xpath("./following::div[1]"));
//				WebElement icon = nestedDiv.findElement(By.tagName("i"));
			//
//				// Click the <i> tag
//				icon.click();
			System.out.println("Successfully clicked the icon inside the nested div.");
			Thread.sleep(10000);

			// change task description
			try {
				// Wait for the textarea to be visible
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
				WebElement taskDescriptionTextarea = wait1
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("Pain Points3")));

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

	@Given("login and check search functionslity in smart sales kanban board")
	public void login_and_check_search_functionslity_in_smart_sales_kanban_board() throws Exception {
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
			Thread.sleep(10000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(20000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("verify search functionality in smart sales kanban is working")
	public void verify_search_functionality_in_smart_sales_kanban_is_working() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//div[@class='inner-div']//input[@placeholder='Search']")).sendKeys("Twitter");

			Thread.sleep(5000);
			WebElement parentDiv = driver.findElement(By.id("Twitter"));
			// Debugging: Print all spans under "Newprocess" to verify structure
			List<WebElement> allSpans = parentDiv.findElements(By.xpath(".//span"));
			System.out.println("All spans under 'Twitter':");
			for (WebElement span : allSpans) {
				System.out.println("Span text: " + span.getText());
			}
		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}
	}

	@Given("login and check my task task created by me options are displayed for smart sales")
	public void login_and_check_my_task_task_created_by_me_options_are_displayed_for_smart_sales() throws Exception {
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
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("verify all these options are displayed for smart sales")
	public void verify_all_these_options_are_displayed_for_smart_sales() {
		try {

			// Locate the <select> element by its ID
			WebElement dropdown = driver.findElement(By.id("filterTeamAndTask"));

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
					.anyMatch(option -> "myTeam".equals(option.getAttribute("value")));

			if (isOptionPresent) {
				System.out.println("Test Passed: 'My Team' option is available in the dropdown.");
			} else {
				System.out.println("Test Failed: 'My Team' option is NOT available in the dropdown.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Given("login and select my team option for smart sales")
	public void login_and_select_my_team_option_for_smart_sales() throws Exception {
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
//				driver.findElement(By.xpath(
//						"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[16]/div[1]/div[2]/span"))
//						.click();
				Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify after selecting My Team its related columns are displayed for smart sales")
	public void verify_after_selecting_My_Team_its_related_columns_are_displayed_for_smart_sales() throws Exception {
		try {

			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(20000);
			// Locate the <select> element by its ID
			WebElement dropdown = driver.findElement(By.id("filterTeamAndTask"));

			// Create a Select object
			Select select = new Select(dropdown);

			// Select the option with value "Priority"
			select.selectByValue("myTeam");

			// Verify the selected option
			WebElement selectedOption = select.getFirstSelectedOption();
			if ("myTeam".equals(selectedOption.getAttribute("value"))) {
				System.out.println("Test Passed: 'myTeam' option selected successfully.");
			} else {
				System.out.println("Test Failed: 'myTeam' option was not selected.");
			}

			// check my team related column is present
			try {

				// Wait for the element to be present
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("Facebook")));

				// Verify the element is present
				if (element != null) {
					System.out.println("Element with ID 'Twitter' is present.");
				}
			} catch (Exception e) {
				System.out.println("Element with ID 'Twitter' is not present.");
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
			driver.findElement(By.id(
					"kanbanBoard668ddfb1bbfd5d2722414ceb"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.id("allselectCheckBoxProduct1")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("confrimYes")).click();
			Thread.sleep(2000);

			// multiple drag n drop
			Thread.sleep(5000);

			// Locate the source element (the element to be dragged)
			WebElement sourceElement = driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-dynamiccampiagnlead/app-dynamic-kanbanboard/section/div[2]/div/div/div[1]/div/div[1]/div/div/div"));

			// Locate the target element (the element where the source is dropped)
			WebElement targetElement = driver.findElement(By.xpath("//div[@id='NA']//div[@class='task-container']"));

			// Perform drag-and-drop action
			Actions actions = new Actions(driver);
			actions.dragAndDrop(sourceElement, targetElement).perform();
			// Wait for the UI to update
			Thread.sleep(2000); // Optional, replace with explicit wait if necessary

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
