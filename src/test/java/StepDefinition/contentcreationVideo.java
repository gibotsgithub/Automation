package StepDefinition;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class contentcreationVideo {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public contentcreationVideo() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	@Given("login for content creation-video")
	public void login_for_content_creation_video() throws InterruptedException {
		try {
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
			Thread.sleep(1000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("Click on content creation-video")
	public void click_on_smart_sales() throws InterruptedException {
		try {
			Thread.sleep(2000);
			driver.findElement(By.id("VideoGeneration")).click();
		} catch (InterruptedException e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("fill the form for content creation video")
	public void fill_the_form_for_lead_managment() throws InterruptedException {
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

			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[2]")).click();
			Thread.sleep(2000);
			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement searchInput1 = wait1.until(ExpectedConditions
					.elementToBeClickable(By.xpath("(//div[contains(@class,'ng-select-container')])[2]//input")));
			searchInput1.sendKeys("Food");
			Thread.sleep(1000);
			searchInput1.sendKeys(Keys.ENTER);
//			
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input")).sendKeys("BIRTH");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[3]//input"))
					.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			driver.findElement(By.id("Post Topic5")).sendKeys("Extra info for Festival");
			Thread.sleep(2000);
			jse.executeScript("window.scrollBy(0,800)");

			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[8]")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[8]//input"))
					.sendKeys("Industry");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@role='option']//span[normalize-space(text())='Industry']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[9]")).click();
			Thread.sleep(2000);
			WebElement input = driver.findElement(By.xpath("(//div[contains(@class,'ng-select-container')])[9]//input"));
			input.sendKeys("Generate");
			Thread.sleep(2000);
			input.sendKeys(Keys.ENTER);
			Thread.sleep(15000);

			
			jse.executeScript("window.scrollBy(0,300)");
			Thread.sleep(15000);

			// time in sec
			driver.findElement(By.id("Time in Seconds28")).sendKeys("10");
			Thread.sleep(2000);

			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(20000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Then("successfully completed content creation video")
	public void successfully_created_lead_managment_task() throws InterruptedException {
		System.out.println("successfully completed content creation video");
		Thread.sleep(60000);
	}

	// my task video check
	@Given("login for content creation-video to check my task")
	public void login_for_content_creation_video_to_check_my_task() throws Exception {
		try {
			Thread.sleep(60000);
			// Open the URL
			driver.get("https://product.aiqod.com/");

			// Add an explicit wait for the page to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

			// Continue with further steps, e.g., interacting with elements on the page
			driver.manage().window().maximize();

			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("7760953326");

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
//			Thread.sleep(3000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0,800)");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

//	@When("Click on my task for video creation")
//	public void Click_on_my_task_for_video_creation() throws Exception {
//		try {
//			//driver.findElement(By.id("MyTasks_id")).click();
//			driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[13]/div[1]/div[2]/p[1]/span")).click();
//			Thread.sleep(2000);
//			// Locate the div with the class 'queuetop'
//			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));
//
//			// From this div, locate the div containing the text 'Project Management'
//			WebElement projectManagementDiv = queueTopDiv
//					.findElement(By.xpath("//div[contains(text(), 'Video Generation')]"));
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
//			// Wait for the video element to be present
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//			WebElement videoElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("video")));
//
//			// Verify if the video element is displayed
//			if (videoElement.isDisplayed()) {
//			    System.out.println("Video element is created and displayed on the page.");
//
//			    // Get the video source URL
//			    JavascriptExecutor js = (JavascriptExecutor) driver;
//			    String videoSrc = (String) js.executeScript("return arguments[0].currentSrc;", videoElement);
//			    
//			    if (videoSrc == null || videoSrc.isEmpty()) {
//			        System.out.println("Video source is missing. Video might not be generated correctly.");
//			    } else {
//			        System.out.println("Video source URL: " + videoSrc);
//			    }
//
//			    // Check video duration (ensuring it's not just an empty element)
//			    long videoDuration = (long) js.executeScript("return arguments[0].duration;", videoElement);
//			    
//			    if (videoDuration > 0) {
//			        System.out.println("Video is playable. Duration: " + videoDuration + " seconds.");
//			    } else {
//			        System.out.println("Video duration is 0. Video might not be generated properly.");
//			    }
//
//			} else {
//			    System.out.println("Video element is not displayed.");
//			}
//
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//	}
	@When("Click on my task for video creation")
	public void Click_on_my_task_for_video_creation() throws Exception {
		try {
			System.out.println("⏳ Clicking on 'My Task' for video creation...");

			// Click on the My Tasks element
			// driver.findElement(By.xpath("/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[3]/div/div/div/div[1]/div/app-project-studio/div[2]/div/div[13]/div[1]/div[2]/p[1]/span")).click();
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);

			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Video Generation'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Video Generation')]"));

			// Navigate to the sibling div with the class 'tableScrollOnly'
			WebElement tableScrollOnlyDiv = projectManagementDiv
					.findElement(By.xpath("./following::div[@class='tableScrollOnly'][1]"));

			// Locate the table within this div
			WebElement table = tableScrollOnlyDiv.findElement(By.tagName("table"));

			// Locate the tbody, tr, td, div, and then the label
			WebElement label = table.findElement(By.xpath(".//tbody/tr/td/div/label"));

			// Click the label
			System.out.println("⏳ Clicking on label...");
			label.click();
			Thread.sleep(8000);
			System.out.println("✅ Label clicked successfully.");

			// Wait for the video element to be present
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			WebElement videoElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("video")));

			if (videoElement.isDisplayed()) {
				System.out.println("✅ Video element is created and displayed on the page.");

				// Get the video source URL using JavaScriptExecutor
				JavascriptExecutor js = (JavascriptExecutor) driver;
				String videoSrc = (String) js.executeScript("return arguments[0].currentSrc;", videoElement);

				if (videoSrc == null || videoSrc.isEmpty()) {
					System.out.println("⚠️ Video source is missing. Video might not be generated correctly.");
				} else {
					System.out.println("✅ Video source URL: " + videoSrc);
				}

				// Check video duration to ensure it's playable
				Double durationDouble = (Double) js.executeScript("return arguments[0].duration;", videoElement);
				long videoDuration = durationDouble.longValue(); // Convert Double to long safely

				if (videoDuration > 0) {
					System.out.println("✅ Video is playable. Duration: " + videoDuration + " seconds.");
				} else {
					System.out.println("⚠️ Video duration is 0. Video might not be generated properly.");
				}

			} else {
				System.out.println("❌ Video element is not displayed.");
			}

		} catch (NoSuchElementException e) {
			System.out.println("❌ NoSuchElementException: Missing element - " + e.getMessage());
			throw e;
		} catch (InterruptedException e) {
			System.out.println("❌ InterruptedException: Thread sleep interrupted - " + e.getMessage());
			Thread.currentThread().interrupt(); // Restore the interrupted status
			throw e;
		} catch (ClassCastException e) {
			System.out.println("❌ ClassCastException: Ensure JavaScript returns a numeric value - " + e.getMessage());
			throw e;
		} catch (Exception e) {
			System.out.println("❌ Unexpected error in Click_on_my_task_for_video_creation: " + e.getMessage());
			throw e;
		}
	}

}
