package StepDefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class managmentReport {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;

	public managmentReport() {

		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
	}

	
	@Given("login and download  managment report")
	public void login_and_download_report() throws Exception {
		try {
			// ASSIGNEE_LOGIN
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

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("download the  managment report report")
	public void download_the_report() {
		try {
			driver.findElement(By.id("Managementi")).click();
			driver.findElement(
					By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"(//i[@class='icon fa fa-refresh font-size'])[4]"))
					.click();
			Thread.sleep(5000);
			driver.findElement(By.xpath(
					"(//i[@class='icon fa fa-download fa-1x font-size'])[4]"))
					.click();
			Thread.sleep(3000);
			driver.findElement(By.id("getStatus")).click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	@Given("login and check Pending Tasks Report Details-MyTeam data details")
	public void login_and_check_Pending_Tasks_Report_DetailsMyTeam_data_details() throws Exception {
		try {
			// ASSIGNEE_LOGIN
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

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@When("verify the data details")
	public void verify_the_data_details() {
		try {
			driver.findElement(By.id("Managementi")).click();
			driver.findElement(
					By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']"))
					.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[2]/div/div/div/app-reports-dashboard/div/div[2]/div/div/div[1]/div[2]/div/div[2]/a/i"))
					.click();

			Thread.sleep(5000);

			// verify data
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// table element
			WebElement table = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
					"/html/body/app-root/ui-view/app-root/ui-view/app-web-main-layout/ui-view/app-taxpayer-dashboard/div/div/div[2]/div[2]/div/div/div/app-reports-dashboard/div/div[2]/div/div/div[2]/div[2]/table-chart/div/table")));

			// all table rows
			List<WebElement> rows = table.findElements(By.tagName("tr"));

			for (int i = 0; i < rows.size(); i++) {
				List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));

				System.out.print("Row " + (i + 1) + ": ");
				for (WebElement col : cols) {
					System.out.print(col.getText() + " | ");
				}
				System.out.println();
			}

			// Verification Check if specific data exists
			boolean isDataPresent = rows.stream().flatMap(row -> row.findElements(By.tagName("td")).stream())
					.anyMatch(td -> td.getText().contains("test@gmail.cm"));

			Assert.assertTrue("Data verification FAILED! Expected data not found in the table.", isDataPresent);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	}
