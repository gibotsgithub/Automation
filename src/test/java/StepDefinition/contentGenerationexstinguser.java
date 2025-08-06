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

public class contentGenerationexstinguser {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public contentGenerationexstinguser() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("level two login for content generation")
	public void level_two_login_for_content_generation() throws Exception {
		try {
			// driver.switchTo().newWindow(WindowType.TAB);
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
			// driver.findElement(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']")).click();
			// Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Click on content generation")
	public void Click_on_content_generation() {

		try {
			driver.findElement(By.id("ContentGeneration")).click();
			Thread.sleep(10000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@And("fill up the content generation form")
	public void fill_up_the_content_generation_form() throws Exception {
		try {
			// categary_dropdown
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Adjust timeout as needed
			WebElement button = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]")));
			button.click();

			Thread.sleep(2000);
//			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement searchInput = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[1]//input")));
			searchInput.sendKeys("cat");
			Thread.sleep(2000);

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

			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")).click();
			Thread.sleep(2000);
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement searchInput1 = wait1.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			searchInput1.sendKeys("Diwali Campaign");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Diwali Campaign']")).click();
			Thread.sleep(2000);
//			try {
//				WebElement projectOption = wait1.until(ExpectedConditions
//						.visibilityOfElementLocated(By.xpath("//span[@class='text'][normalize-space()='subCat']")));
//				projectOption.click();
//				Thread.sleep(1000);
//			} catch (Exception e1) {
//				// If the project does not exist, add a new one
//				wait1.until(ExpectedConditions.elementToBeClickable(By.xpath(
//						"//button[@class='mat-focus-indicator addbtn addbtncs mat-button mat-button-base']")))
//						.click();
//				Thread.sleep(1000);
//			}
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input"))
					.sendKeys("BIRTHDAY WISH");
			Thread.sleep(2000);
			// Simulate pressing the Enter key independently using Actions class
			Actions actions = new Actions(driver);
			actions.sendKeys(Keys.ENTER).perform(); // Press Enter globally
			Thread.sleep(10000);
			driver.findElement(By.id("Post Topic5")).sendKeys("Extra info for Festival");
			Thread.sleep(2000);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,300)");
			Thread.sleep(3000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[5]")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[5]//input"))
					.sendKeys("Industry");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@role='option']//span[normalize-space(text())='Industry']")).click();
			Thread.sleep(2000);
			// Click the dropdown to activate it
			WebElement dropdown = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[6]")));
			dropdown.click();
			Thread.sleep(2000);
		
			// Select "WhatsApp"
			WebElement whatsappOption = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//span[normalize-space()='WhatsApp']")));
			whatsappOption.click();
			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);
			
			js.executeScript("window.scrollBy(0,600)");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[6]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[6]//input")).sendKeys("Ready");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Ready']")).click();
			Thread.sleep(15000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);
			JavascriptExecutor js11 = (JavascriptExecutor) driver;
			js11.executeScript("window.scrollBy(0,400)");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[7]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[7]//input")).sendKeys("Ready");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[normalize-space()='Ready']")).click();
			Thread.sleep(15000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);
//			 JavascriptExecutor js111 = (JavascriptExecutor) driver;
//			js111.executeScript("window.scrollBy(0,200)");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@title='Not Ready']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.id("inputTag-5")).sendKeys("Ready");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[normalize-space()='Ready']")).click();
//			Thread.sleep(10000);
//			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully created content generation")
	public void successfully_created_content_generation() {
		System.out.println("successfully created content generation");
	}

	@Given("level one login for content generation task approval")
	public void level_one_login_for_content_generation_task_approval() throws Exception {
		try {
			// driver.switchTo().newWindow(WindowType.TAB);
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
//		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
//		Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Click on my task for content generation")
	public void Click_on_my_task_for_content_generation() throws Exception {
		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,900)");
			Thread.sleep(2000);
//			driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[15]/div[1]/div[2]/p/span")).click();
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(8000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("Approve and proceed the content generation task")
	public void Approve_and_proceed_the_content_generation_task() throws Exception {
		try {
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Content Generation')]"));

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
			jse.executeScript("window.scrollBy(0,500)");
			Thread.sleep(2000);
//			driver.findElement(By.id("Approve")).click();
//			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@Then("successfully approved content generation task")
	public void successfully_approved_content_generation_task() {
		System.out.println("successfully approved content generation task");
	}

}