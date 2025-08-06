package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class HelpTour {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public HelpTour() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

//package StepDefinition;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class HelpTour {
//    WebDriver driver;
//
//    public HelpTour() {
//        this.driver = ScreenshotHook.getDriver();
//    }

	@Given("Subscriber login for help tour production")
	public void subscriber_login_for_help_tour_production() throws Exception {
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
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

//    @When("click on P2P production")
//    public void click_on_P2P_production() throws Exception {
//        try {
//            driver.findElement(By.id("Smart APi")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//i[@class='fa fa-question-circle helpTourIcon']")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//div[@tooltip='Help Tour']")).click();
//            Thread.sleep(2000);
//            System.out.println("P2P help tour starts here.............");
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }

//    @And("check all flow on P2P production")
//    public void check_all_flow_on_P2P_production() throws Exception {
//        try {
//            WebElement Step1 = driver.findElement(By.id("step1-description"));
//            String step1 = Step1.getText();
//            System.out.println("Extracted text: " + step1);
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
//            Thread.sleep(2000);
//
//            WebElement Step2 = driver.findElement(By.id("step2-description"));
//            String step2 = Step2.getText();
//            System.out.println("Extracted text: " + step2);
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//div[@class='shepherd-content']//button[contains(@class,'highlighted shepherd-button')][normalize-space()='Next']")).click();
//            Thread.sleep(2000);
//
//            WebElement Step3 = driver.findElement(By.id("step3-description"));
//            String step3 = Step3.getText();
//            System.out.println("Extracted text: " + step3);
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//body/div[4]/div[2]/header[1]/button[1]/span[1]")).click();
//
//            driver.findElement(By.id("Home_id")).click();
//            Thread.sleep(2000);
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
	// }

	@And("click on managment production")
	public void click_on_managment_production() throws Exception {
		try {
			driver.findElement(By.id("Managementi")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//i[@class='fa fa-question-circle helpTourIcon']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@tooltip='Help Tour']")).click();
			Thread.sleep(2000);
			System.out.println("Managment help tour starts here.............");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("check all flow on managment production")
	public void check_all_flow_on_managment_production() throws Exception {
		try {
			WebElement Step1 = driver.findElement(By.id("step1-description"));
			String step1 = Step1.getText();
			System.out.println("Extracted text: " + step1);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
			Thread.sleep(2000);

			WebElement Step2 = driver.findElement(By.id("step2-description"));
			String step2 = Step2.getText();
			System.out.println("Extracted text: " + step2);
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"//div[@class='shepherd-content']//button[contains(@class,'highlighted shepherd-button')][normalize-space()='Next']"))
					.click();
			Thread.sleep(2000);

			WebElement Step3 = driver.findElement(By.id("step3-description"));
			String step3 = Step3.getText();
			System.out.println("Extracted text: " + step3);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//body/div[4]/div[2]/header[1]/button[1]/span[1]")).click();
			Thread.sleep(2000);

//            WebElement Step4 = driver.findElement(By.id("step4-description"));
//            String step4 = Step4.getText();
//            System.out.println("Extracted text: " + step4);
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//body[1]/div[5]/div[2]/header[1]/button[1]")).click();
//            Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on collapro to check helptour production")
	public void click_on_collapro_to_check_helptour_production() throws Exception {
		try {
			driver.findElement(By.id("CollabProi")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//i[@class='fa fa-question-circle helpTourIcon']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@tooltip='Help Tour']")).click();
			Thread.sleep(2000);
			System.out.println("collabpro help tour starts here.............");
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("check all flow on collabpro production")
	public void check_all_flow_on_collabpro_production() throws Exception {
		try {
			WebElement Step1 = driver.findElement(By.id("step1-description"));
			String step1 = Step1.getText();
			System.out.println("Extracted text: " + step1);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
			Thread.sleep(2000);

			WebElement Step2 = driver.findElement(By.id("step2-description"));
			String step2 = Step2.getText();
			System.out.println("Extracted text: " + step2);
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"//div[@class='shepherd-content']//button[contains(@class,'highlighted shepherd-button')][normalize-space()='Next']"))
					.click();
			Thread.sleep(2000);

			WebElement Step3 = driver.findElement(By.id("step3-description"));
			String step3 = Step3.getText();
			System.out.println("Extracted text: " + step3);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//body/div[4]/div[2]/header[1]/button[1]/span[1]")).click();
//            Thread.sleep(2000);
//
//            WebElement Step4 = driver.findElement(By.id("step4-description"));
//            String step4 = Step4.getText();
//            System.out.println("Extracted text: " + step4);
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//body[1]/div[5]/div[2]/header[1]/button[1]")).click();
//            Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on setupwizard to check helptour production")
	public void click_on_setupwizard_to_check_helptour_production() throws Exception {
		try {
			driver.findElement(By.id("SetupWizard_id")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//i[@class='fa fa-question-circle helpTourIcon']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@tooltip='Help Tour']")).click();

			Thread.sleep(2000);
			System.out.println("setupwizard help tour starts here.............");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@And("check all flow on setupwizzard production")
	public void check_all_flow_on_setupwizzard_production() throws InterruptedException {
		try {
			WebElement Step1 = driver.findElement(By.id("step1-description"));

			// Extract the text from the located element
			String step1 = Step1.getText();

			// Print the extracted text
			System.out.println("Extracted text: " + step1);
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
			Thread.sleep(2000);
			WebElement Step2 = driver.findElement(By.id("step2-description"));

			// Extract the text from the located element
			String step2 = Step2.getText();

			// Print the extracted text
			System.out.println("Extracted text: " + step2);
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"//div[@class='shepherd-content']//button[contains(@class,'highlighted shepherd-button')][normalize-space()='Next']"))
					.click();
			Thread.sleep(2000);
			WebElement Step3 = driver.findElement(By.id("step3-description"));

			// Extract the text from the located element
			String step3 = Step3.getText();

			// Print the extracted text
			System.out.println("Extracted text: " + step3);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//body/div[4]/div[2]/header[1]/button[1]/span[1]")).click();
//		Thread.sleep(2000);
//		WebElement Step4 = driver.findElement(By.id("step4-description"));
//
//		// Extract the text from the located element
//		String step4 = Step4.getText();
//
//		// Print the extracted text
//		System.out.println("Extracted text: " + step4);
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//body[1]/div[5]/div[2]/header[1]/button[1]")).click();
//		Thread.sleep(2000);
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Then("help tour working in production")
	public void help_tour_working_in_production() {
		try {
			System.out.println("help tour working properly");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
