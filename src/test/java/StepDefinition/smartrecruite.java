package StepDefinition;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class smartrecruite {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;
	Actions actions;

	public smartrecruite() {
		this.driver = ScreenshotHook.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.jse = (JavascriptExecutor) driver;
		this.actions = new Actions(driver);

	}

	@Given("Hiring manager login to create job request")
	public void Hiring_manager_login_to_create_job_request() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("7760953326");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click(); // Click the first matching element
			}

			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("click on job posting")
	public void click_on_job_posting() throws Exception {
		try {
			driver.findElement(By.id("JobPosting")).click();
			Thread.sleep(10000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("fill job title no of opening")
	public void fill_job_title_no_of_opening() throws Exception {
		try {
			driver.findElement(By.id("drpVal-Job_Title")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("drpinp-Job_Title")).sendKeys("Project Management Intern");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[@class='mat-option-text']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("Number of Openings1")).sendKeys("2");
			Thread.sleep(2000);
			driver.findElement(By.id("completep_id")).click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("Upload JD")
	public void Upload_JD() throws Exception {
		try {
			try {
				Thread.sleep(4000);
				WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
				Thread.sleep(2000);

				// Optionally, use JavaScript to make the hidden file input element visible
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].style.display='block';", fileInput);

				// Set the file path directly to the file input element
				fileInput.sendKeys(
						"C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Program Manager(Project Manager) - Intern - AIQoD.pdf");

				Thread.sleep(4000);

				driver.findElement(By.id("uploadDocument")).click();
				Thread.sleep(10000);

			} catch (Exception e) {
				e.printStackTrace();
				throw e; // Ensure the exception causes the test to fail
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@And("select mandatory skills")
	public void select_mandatory_skills() {
		try {

			// Now wait until the "complete" button is visible and clickable
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
			// Wait until the element is visible and clickable
			WebElement completeButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("completep_id")));

			// Now click the element
			completeButton.click();

			System.out.println("Clicked on complete button successfully!");
		} catch (Exception e) {
			System.out.println("Element not found or clickable within the given time.");
		}

	}

	@Given("login for hr to upload resume")
	public void login_for_hr_to_upload_resume() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("5555555559");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}

			Thread.sleep(3000);
			driver.findElement(By.id("UploadCV")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("drpVal-Job_Title")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("drpinp-Job_Title")).sendKeys("Project");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[@class='mat-option-text']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("proceedcp_id")).click();
			Thread.sleep(10000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("upload resumes")
	public void upload_resumes() throws Exception {

//		try {
//			Thread.sleep(4000);
//			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
//			Thread.sleep(2000);
//
//			// Optionally, use JavaScript to make the hidden file input element visible
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].style.display='block';", fileInput);
//
//			// Set the file path directly to the file input element
//			fileInput.sendKeys(
//					"C:\\Users\\User\\Desktop\\prodzip\\Aiqodautomationdemo2\\src\\test\\resources\\vaibhav_umate_cv - Vaibhav Umate.pdf");
//
//			Thread.sleep(4000);
//
//			driver.findElement(By.id("uploadDocument")).click();
//			Thread.sleep(20000);
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e; // Ensure the exception causes the test to fail
//		}
//
		// multiple file upload
		try {
			Thread.sleep(4000);
			WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
			Thread.sleep(2000);

			// Optionally, make file input visible if hidden
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.display='block';", fileInput);

			// Multiple file paths separated by \n
			String filesToUpload = "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\vaibhav_umate_cv - Vaibhav Umate.pdf\n"
					+ "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Vaishnavi Patil(Data Analyst) - Vaishnavi Patil.pdf\n"
					+ "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\test\\resources\\Vasudev Resum. (1) (1) - Vasudev Ingle.pdf";

			fileInput.sendKeys(filesToUpload);

			Thread.sleep(10000);
			driver.findElement(By.id("uploadDocument")).click();
			Thread.sleep(60000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	// smart recruite from hr
	@Given("login for hr to start smart recruite")
	public void login_for_hr_to_start_smart_recruite() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("5555555559");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}

			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("accept reject resume")
	public void accept_reject_resume() throws Exception {
		driver.findElement(By.id("S_R_P")).click();
		Thread.sleep(10000);
		driver.findElement(By.id("drpVal-Job_Title")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("drpinp-Job_Title")).sendKeys("Project");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='mat-option-text']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Top Resume Count1")).sendKeys("2");
		Thread.sleep(2000);
		driver.findElement(By.id("proceedcp_id")).click();
		Thread.sleep(10000);

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
//
//		// Wait for first "Accept" button and click
//		WebElement firstAcceptButton = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("(//button[@class='accept'][normalize-space()='Accept'])[1]")
//		));
//		firstAcceptButton.click();
//
//		// Wait for 2 seconds
//		Thread.sleep(2000);
//
//		// Wait for second "Accept" button and click
//		WebElement secondAcceptButton = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("(//button[@class='accept'][normalize-space()='Accept'])[2]")
//		));
//		secondAcceptButton.click();

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(5)); // Max wait 5 mins
//
//		try {
//		    // Wait for first "Accept" button and click
//		    WebElement firstAcceptButton = wait.until(ExpectedConditions.elementToBeClickable(
//		        By.xpath("(//button[@class='accept'][normalize-space()='Accept'])[1]")
//		    ));
//		    firstAcceptButton.click();
//
//		    // Scroll slowly down before waiting for the second button
//		    JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		    // Smooth scroll in small increments
//		    for (int i = 0; i <= 300; i += 10) {
//		        js.executeScript("window.scrollBy(0,10);");
//		        Thread.sleep(50); // small pause for smooth effect
//		    }
//
//		    // Wait for second "Accept" button and click
//		    WebElement secondAcceptButton = wait.until(ExpectedConditions.elementToBeClickable(
//		        By.xpath("(//button[@class='accept'][normalize-space()='Accept'])[2]")
//		    ));
//		    secondAcceptButton.click();
//
//		} catch (Exception e) {
//		    e.printStackTrace();
//		}

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(15)); // up to 5 min wait
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions(driver);

		try {
			// Wait for and click first "Accept" button
			WebElement firstAcceptButton = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//button[@class='accept'][normalize-space()='Accept'])[1]")));

			// Scroll into view centered
			js.executeScript("arguments[0].scrollIntoView({block: 'center'});", firstAcceptButton);

			// Hover on button
			actions.moveToElement(firstAcceptButton).pause(Duration.ofMillis(600)).perform();

			// Wait until clickable
			wait.until(ExpectedConditions.elementToBeClickable(firstAcceptButton));

			// Click via JS to avoid hover issue
			js.executeScript("arguments[0].click();", firstAcceptButton);

			// Smooth scroll down before next click
			for (int i = 0; i <= 300; i += 10) {
				js.executeScript("window.scrollBy(0,10);");
				Thread.sleep(50); // Small smooth pause
			}

			// Wait for and click second "Accept" button
			WebElement secondAcceptButton = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("(//button[@class='accept'][normalize-space()='Accept'])[2]")));

			// Scroll into view centered
			js.executeScript("arguments[0].scrollIntoView({block: 'center'});", secondAcceptButton);

			// Hover on button
			actions.moveToElement(secondAcceptButton).pause(Duration.ofMillis(600)).perform();

			// Wait until clickable
			wait.until(ExpectedConditions.elementToBeClickable(secondAcceptButton));

			// Click via JS to avoid hover interference
			js.executeScript("arguments[0].click();", secondAcceptButton);

			// save button
			// Wait a moment before Save button — small smooth scroll
			for (int i = 0; i <= 200; i += 10) {
				js.executeScript("window.scrollBy(0,10);");
				Thread.sleep(50);
			}

			// Now click the Save button
			WebElement saveButton = wait
					.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[normalize-space()='Save']")));
			js.executeScript("arguments[0].scrollIntoView({block: 'center'});", saveButton);
			actions.moveToElement(saveButton).pause(Duration.ofMillis(500)).perform();
			wait.until(ExpectedConditions.elementToBeClickable(saveButton));
			js.executeScript("arguments[0].click();", saveButton);

			System.out.println("Accept buttons and Save button clicked successfully.");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Given("first round interviewer login successfully")
	public void first_round_interviewer_login_successfully() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9841133623");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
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

	@When("open assigned interview task from Queued Tasks")
	public void open_assigned_interview_task_from_Queued_Tasks() throws InterruptedException {
		driver.findElement(By.id("MyTasks_id")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[normalize-space()='Queued Tasks']")).click();
		Thread.sleep(2000);

		boolean taskFound = false;

		while (!taskFound) {
			// Click the refresh button
			driver.findElement(By.xpath("(//button[@class='btn btn-primary take'])[2]")).click();
			Thread.sleep(1500);

			List<WebElement> taskTitles = driver.findElements(
					By.xpath("(//div[@class='title'][normalize-space()='Project Management Intern/First Round'])[1]"));

			for (WebElement task : taskTitles) {
				String taskName = task.getText();
				System.out.println("Found Task: " + taskName);

				if (taskName.equalsIgnoreCase("Project Management Intern/First Round")) {
					// Click the task using JavaScript to avoid any overlay/staleness
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", task);
					System.out.println("✅ Clicked on: " + taskName);

					// Now wait for something unique in right panel
					wait.until(ExpectedConditions.visibilityOfElementLocated(
							By.xpath("(//div[contains(text(),'Project Management Intern')])[3]")));

					// Immediately set taskFound = true to break the while loop
					taskFound = true;
					break;
				}
			}

			// Exit while loop if found (as safeguard)
			if (taskFound) {
				break;
			}
		}

		System.out.println("🎉 Task selection completed.");
	}

	@And("assign selected interview task to yourself")
	public void assign_selected_interview_task_to_yourself() throws InterruptedException {
		// Find total count of tasks to select first (helps control the loop)
		int totalCheckboxes = driver.findElements(By.xpath(
				"//table[@class='table table-design']//tbody//tr[td[3][contains(normalize-space(),'Project Mana')]]//input[@type='checkbox']"))
				.size();

		System.out.println("✅ Total Project Management Intern tasks: " + totalCheckboxes);

		for (int i = 1; i <= totalCheckboxes; i++) {
			try {
				WebElement checkbox = driver.findElement(By.xpath(
						"(//table[@class='table table-design']//tbody//tr[td[3][contains(normalize-space(),'Project Mana')]]//input[@type='checkbox'])["
								+ i + "]"));
				if (!checkbox.isSelected()) {
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
					System.out.println("✅ Clicked checkbox #" + i);
					Thread.sleep(500); // allow for any UI update
				}
			} catch (StaleElementReferenceException e) {
				System.out.println("⚠️ StaleElementReferenceException for checkbox #" + i + " — retrying");
				i--;
			}
		}

		System.out.println("🎉 All relevant Project Management Intern task checkboxes selected successfully.");
		WebElement assignToMeButton = driver.findElement(By.xpath("(//button[contains(text(),'Assign to me')])[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", assignToMeButton);
		System.out.println("✅ Clicked 'Assign to me' button successfully.");

	}

	@Given("first round first candidate interviewer login successfully")
	public void first_round_first_candidate_interviewer_login_successfully() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("9841133623");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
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

	@When("open assigned interview task from my task")
	public void open_assigned_interview_task_from_my_task() throws InterruptedException {
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Smart Recruit')]"));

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

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

	}

	@And("take interview for each candidate")
	public void take_interview_for_each_candidate() throws InterruptedException {

		driver.findElement(By.id("drpVal-Interview_Status")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("drpinp-Interview_Status")).sendKeys("selected");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='mat-option-text'][normalize-space()='selected'])[1]")).click();
		Thread.sleep(1000);
		// round name
		driver.findElement(By.id("drpVal-Round_Name0")).click();
		Thread.sleep(1500);
		driver.findElement(By.id("drpinp-Round_Name0")).sendKeys("First Round");
		Thread.sleep(1500);
		driver.findElement(By.xpath("//span[@class='mat-option-text']")).click();
		Thread.sleep(1500);
		driver.findElement(By.xpath("//input[@id='RoundScore']")).sendKeys("4");
		Thread.sleep(1500);
		driver.findElement(By.xpath("//input[@id='Comments']")).sendKeys("selected");
		Thread.sleep(1500);
		driver.findElement(By.id("completep_id")).click();
		Thread.sleep(1500);

	}

	@And("take interview for second candidate")
	public void take_interview_for_second_candidate() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.id("Home_id")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.id("MyTasks_id")).click();
			Thread.sleep(10000);
			// Locate the div with the class 'queuetop'
			WebElement queueTopDiv = driver.findElement(By.xpath("//div[@class='queuetop']"));

			// From this div, locate the div containing the text 'Project Management'
			WebElement projectManagementDiv = queueTopDiv
					.findElement(By.xpath("//div[contains(text(), 'Smart Recruit')]"));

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

		} catch (InterruptedException e) {

			e.printStackTrace();
			throw e;
		}

		driver.findElement(By.id("drpVal-Interview_Status")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("drpinp-Interview_Status")).sendKeys("rejected");
		Thread.sleep(2000);
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.ENTER).perform(); // Press Enter globally
		Thread.sleep(2000);
		// round name
		driver.findElement(By.id("drpVal-Round_Name0")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("drpinp-Round_Name0")).sendKeys("First Round");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='mat-option-text']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='RoundScore']")).sendKeys("4");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='Comments']")).sendKeys("rejected");
		Thread.sleep(2000);
		driver.findElement(By.id("completep_id")).click();
		Thread.sleep(2000);

	}

	@Given("second round interviewer login successfully")
	public void second_round_interviewer_login_successfully() throws Exception {
		try {

			driver.get("https://product.aiqod.com/");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userId")));
			userId.sendKeys("8637625561");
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

	@When("open assigned interview task from queued task for second round")
	public void open_assigned() throws InterruptedException {
		driver.findElement(By.id("MyTasks_id")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[normalize-space()='Queued Tasks']")).click();
		Thread.sleep(2000);

		boolean taskFound = false;

		while (!taskFound) {
			// Click the refresh button
			driver.findElement(By.xpath("(//button[@class='btn btn-primary take'])[2]")).click();
			Thread.sleep(2000);

			List<WebElement> taskTitles = driver.findElements(
					By.xpath("(//div[@class='title'][normalize-space()='Project Management Intern/Second Round'])[1]"));

			for (WebElement task : taskTitles) {
				String taskName = task.getText();
				System.out.println("Found Task: " + taskName);

				if (taskName.equalsIgnoreCase("Project Management Intern/Second Round")) {
					// Click the task using JavaScript to avoid any overlay/staleness
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", task);
					System.out.println("✅ Clicked on: " + taskName);

					// Now wait for something unique in right panel
					wait.until(ExpectedConditions.visibilityOfElementLocated(
							By.xpath("(//div[contains(text(),'Project Management Intern')])[3]")));

					// Immediately set taskFound = true to break the while loop
					taskFound = true;
					break;
				}
			}

			// Exit while loop if found (as safeguard)
			if (taskFound) {
				break;
			}
		}

		System.out.println("🎉 Task selection completed.");

	}

	@And("take interview for the condidate for second round")
	public void take_interview_for_the_condidate_for_second_round() throws InterruptedException {
		// Find total count of tasks to select first (helps control the loop)
		int totalCheckboxes = driver.findElements(By.xpath(
				"//table[@class='table table-design']//tbody//tr[td[3][contains(normalize-space(),'Project Mana')]]//input[@type='checkbox']"))
				.size();

		System.out.println("✅ Total Project Management Intern tasks: " + totalCheckboxes);

		for (int i = 1; i <= totalCheckboxes; i++) {
			try {
				WebElement checkbox = driver.findElement(By.xpath(
						"(//table[@class='table table-design']//tbody//tr[td[3][contains(normalize-space(),'Project Mana')]]//input[@type='checkbox'])["
								+ i + "]"));
				if (!checkbox.isSelected()) {
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
					System.out.println("✅ Clicked checkbox #" + i);
					Thread.sleep(500); // allow for any UI update
				}
			} catch (StaleElementReferenceException e) {
				System.out.println("⚠️ StaleElementReferenceException for checkbox #" + i + " — retrying");
				i--;
			}
		}

		System.out.println("🎉 All relevant Project Management Intern task checkboxes selected successfully.");
		WebElement assignToMeButton = driver.findElement(By.xpath("(//button[contains(text(),'Assign to me')])[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", assignToMeButton);
		System.out.println("✅ Clicked 'Assign to me' button successfully.");

	}

	@And("complte the interview")
	public void complte_the_interview() throws InterruptedException {
		Thread.sleep(5000);
		jse.executeScript("window.scrollBy(0,300)");
		Thread.sleep(3000);
		driver.findElement(By.id("addNewRow")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("drpVal-Round_Name1")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("drpinp-Round_Name1")).sendKeys("Second");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='mat-option-text']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("RoundScore")).sendKeys("5");
		Thread.sleep(2000);
		driver.findElement(By.id("completep_id")).click();
		Thread.sleep(2000);

	}

	@Given("final round interviewer login successfully")
	public void final_round_interviewer_login_successfully() throws Exception {
		try {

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

	@When("open assigned interview task from queued task for final round")
	public void open_assigned_interview_task_from_queued_task_for_final_round() throws InterruptedException {
		driver.findElement(By.id("MyTasks_id")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[normalize-space()='Queued Tasks']")).click();
		Thread.sleep(2000);

		boolean taskFound = false;

		while (!taskFound) {
			// Click the refresh button
			driver.findElement(By.xpath("(//button[@class='btn btn-primary take'])[2]")).click();
			Thread.sleep(2000);

			List<WebElement> taskTitles = driver.findElements(
					By.xpath("(//div[@class='title'][normalize-space()='Project Management Intern/Final Round'])[1]"));

			for (WebElement task : taskTitles) {
				String taskName = task.getText();
				System.out.println("Found Task: " + taskName);

				if (taskName.equalsIgnoreCase("Project Management Intern/Final Round")) {
					// Click the task using JavaScript to avoid any overlay/staleness
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", task);
					System.out.println("✅ Clicked on: " + taskName);

					// Now wait for something unique in right panel
					wait.until(ExpectedConditions.visibilityOfElementLocated(
							By.xpath("(//div[contains(text(),'Project Management Intern')])[3]")));

					// Immediately set taskFound = true to break the while loop
					taskFound = true;
					break;
				}
			}

			// Exit while loop if found (as safeguard)
			if (taskFound) {
				break;
			}
		}

		System.out.println("🎉 Task selection completed.");

	}

	@And("take interview for the condidate for final round")
	public void take_interview_for_the_condidate_for_final_round() throws InterruptedException {
		// Find total count of tasks to select first (helps control the loop)
		int totalCheckboxes = driver.findElements(By.xpath(
				"//table[@class='table table-design']//tbody//tr[td[3][contains(normalize-space(),'Project Mana')]]//input[@type='checkbox']"))
				.size();

		System.out.println("✅ Total Project Management Intern tasks: " + totalCheckboxes);

		for (int i = 1; i <= totalCheckboxes; i++) {
			try {
				WebElement checkbox = driver.findElement(By.xpath(
						"(//table[@class='table table-design']//tbody//tr[td[3][contains(normalize-space(),'Project Mana')]]//input[@type='checkbox'])["
								+ i + "]"));
				if (!checkbox.isSelected()) {
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
					System.out.println("✅ Clicked checkbox #" + i);
					Thread.sleep(500); // allow for any UI update
				}
			} catch (StaleElementReferenceException e) {
				System.out.println("⚠️ StaleElementReferenceException for checkbox #" + i + " — retrying");
				i--;
			}
		}

		System.out.println("🎉 All relevant Project Management Intern task checkboxes selected successfully.");
		WebElement assignToMeButton = driver.findElement(By.xpath("(//button[contains(text(),'Assign to me')])[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", assignToMeButton);
		System.out.println("✅ Clicked 'Assign to me' button successfully.");

	}

	@And("complte the final interview round")
	public void complte_the_final_interview_round() throws InterruptedException {
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0,300)");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//i[@class='fa fa-plus'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("drpVal-Round_Name2")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("drpinp-Round_Name2")).sendKeys("Final");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='mat-option-text']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("RoundScore")).sendKeys("5");
		Thread.sleep(2000);
		driver.findElement(By.id("completep_id")).click();
		Thread.sleep(2000);

	}

	// hr final selection
	@Given("HR login to finalize candidates selection")
	public void HR_login_to_finalize_candidates_selection() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("5555555559");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}
			
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	@When("Candidate traker click")
	public void Candidate_traker_click() throws InterruptedException {
		// Step 1: Slow Scroll Outer Window (No Rewind)
		for (int i = 0; i <= 500; i += 50) {
			((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 50);");
			Thread.sleep(200); // Slow, human-like
		}

		// Step 2: Identify the inner scrollable container
		WebElement innerScrollDiv = driver.findElement(By.xpath("//div[@class='features-scroll']")); // Change this
																										// based on your
																										// app

		// Step 3: Slow Scroll the inner div manually
		for (int i = 0; i <= 300; i += 50) {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop += 50;", innerScrollDiv);
			Thread.sleep(200); // Smooth scroll
		}

		// Step 4: Wait for the List View icon to become clickable
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement target = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@title='List View'])[10]")));

		// Step 5: Click WITHOUT scrollIntoView (avoids auto repositioning)
		target.click();
		Thread.sleep(10000);

	}

	@And("open task to finalize candidate")
	public void open_task_to_finalize_candidate() throws InterruptedException {
		driver.findElement(By.xpath("(//span[@class='shapes title'])[1]")).click();
		Thread.sleep(5000);

	}

	@Then("successfully selection done from HR side")
	public void successfully_selection_done_from_HR_side() throws InterruptedException {
		driver.findElement(By.id("completep_id")).click();
		Thread.sleep(5000);
		
	}
	
	
	//candidate name check in dashboard
	@Given("HR login and check selected candidate in report dashboard")
	public void HR_login_and_check_selected_candidate_in_report_dashboard() throws Exception {
		try {
			driver.get("https://product.aiqod.com/");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.id("userId")).sendKeys("5555555559");
			Thread.sleep(2000);
			driver.findElement(By.id("password")).sendKeys("Deepadeepa@123");
			Thread.sleep(2000);
			driver.findElement(By.id("signIn")).click();
			Thread.sleep(2000);
			List<WebElement> closeIcons = driver
					.findElements(By.xpath("//img[@src='../../../../assets/img/quotesclose.png']"));
			if (!closeIcons.isEmpty()) {
				closeIcons.get(0).click();
			}
			
			driver.findElement(By.id("Home_id")).click();
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	
	@When("click smart recruite dashboard")
	public void click_smart_recruite_dashboard() throws InterruptedException {
		driver.findElement(By.id("Smart Recruiti")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='fa fa-refresh fa-lg refreshTime']")).click();
		Thread.sleep(2000);
	}
	
	
	@And("verify selected candidate name present in report dashboard")
	public void verify_selected_candidate_name_present_in_report_dashboard() {
		try {
		
			Thread.sleep(2000);
			driver.findElement(By.xpath(
					"(//i[@class='icon fa fa-refresh font-size'])[1]"))
					.click();

			Thread.sleep(5000);

			// verify data
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// table element
			WebElement table = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
					"(//table)[1]")));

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
					.anyMatch(td -> td.getText().contains("Vaibhav Umate"));

			Assert.assertTrue("Data verification FAILED! Expected data not found in the table.", isDataPresent);

		} catch (InterruptedException e) {

			e.printStackTrace();
		}

	}
	
	@Then("successfully verified selected candidate name present in report dashboard")
	public void successfully_verified_selected_candidate_name_present_in_report_dashboard() {}
	
	
	
	
	
	
	
	
	
	
	
	

}
