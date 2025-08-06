//package StepDefinition;
//
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.*;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.When;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//
//public class tvsgroundTruth {
//    WebDriver driver;
//    WebDriverWait wait;
//    JavascriptExecutor jse;
//
//    public tvsgroundTruth() {
//        this.driver = ScreenshotHook.getDriver();
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//        this.jse = (JavascriptExecutor) driver;
//    }
//
//    @Given("user opens ChatGenie page2")
//    public void openChatGenie2() {
//        try {
//            driver.get("https://demoaiqod.great-site.net/?i=2");
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//            driver.manage().window().maximize();
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @When("click on make a wish icon to check link2")
//    public void clickOnMakeAWish2() throws InterruptedException {
//        try {
//            driver.findElement(By.id("chattoggle")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.id("name")).sendKeys("xyz");
//            Thread.sleep(2000);
//            driver.findElement(By.id("mobile")).sendKeys("8788341451");
//            Thread.sleep(2000);
//            driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//*[@id=\"myId\"]/ul[3]/li/div[2]/ul/li/button")).click();
//            Thread.sleep(3000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @And("process all queries from Excel2")
//    public void processAllQueriesFromExcel2() throws Exception {
//        try {
//            String filePath = "C:\\Users\\User\\Desktop\\prodzip\\Aiqodautomationdemo2\\src\\TVS Ground Truth.xlsx";
//            String sheetName = "English";
//
//            List<String[]> queryData = readExcelData(filePath, sheetName);
//
//            if (queryData.isEmpty()) {
//                System.err.println("❌ No data found in Excel.");
//                return;
//            }
//
//            WebElement chatInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                    By.xpath("//input[@id='btn-input-smart-chat']")));
//
//            for (String[] row : queryData) {
//                String userInput = row[0];   // Column B: User Query
//                String variantOption = row[1]; // Column D: Variant Option
//
//                System.out.println("🚗 Processing: " + userInput);
//
//                // Step 1: Enter user query
//                sendMessage(chatInput, userInput);
//                waitForChatResponse();
//
//                // Step 2: Pick the correct variant from response
//                selectVariantOption(variantOption);
//                waitForChatResponse();
//
//             
//                    sendMessage(chatInput, "2");
//                   
//
//               //  Step 4: Select "I want to select another product" before next query
//                clickSelectOtherProduct();
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @Then("close the browser2")
//    public void closeBrowser2() {
//      //  driver.quit();
//      //  System.out.println("✅ Browser closed.");
//    }
//
//    // Click on the variant option provided in Excel
//    private void selectVariantOption(String variant) throws InterruptedException {
//        try {
//            WebElement variantButton = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//button[normalize-space()='" + variant + "']")));
//            variantButton.click();
//            System.out.println("✅ Selected Variant: " + variant);
//            Thread.sleep(2000);
//        } catch (Exception e) {
//            System.err.println("⚠️ Variant option '" + variant + "' not found.");
//        }
//    }
//
//    
//
//    // Click "Select Other Product" before moving to the next item
//    private void clickSelectOtherProduct() throws InterruptedException {
//        try {
//            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//p[@class='chatBox']")));
//            button.click();
//            Thread.sleep(1000);
//            driver.findElement(By.xpath("//button[@class='options-btn allowed']")).click();
//            Thread.sleep(1000);
//            System.out.println("✅ Clicked on 'Select Other Product'.");
//        } catch (Exception e) {
//            System.err.println("⚠️ 'Select Other Product' button not found.");
//        }
//    }
//
//    // Send a message in the chat input field
//    private void sendMessage(WebElement chatInput, String message) throws InterruptedException {
//        chatInput.sendKeys(message);
//        chatInput.sendKeys(Keys.ENTER);
//        Thread.sleep(2000); // Wait for response
//    }
//
//    // Wait for ChatGenie to respond
//    private void waitForChatResponse() throws InterruptedException {
//        Thread.sleep(20000); // Adjust timing based on response speed
//    }
//
//    // Read query and expected variant from Excel
//    public static List<String[]> readExcelData(String filePath, String sheetName) throws IOException {
//        List<String[]> data = new ArrayList<>();
//        FileInputStream file = new FileInputStream(new File(filePath));
//        Workbook workbook = new XSSFWorkbook(file);
//        Sheet sheet = workbook.getSheet(sheetName);
//
//        for (Row row : sheet) {
//            if (row.getRowNum() == 0) continue; // Skip header row
//
//            Cell queryCell = row.getCell(1);  // Column B: User Query
//            Cell variantCell = row.getCell(3); // Column D: Expected Variant Option
//
//            if (queryCell != null && queryCell.getCellType() == CellType.STRING &&
//                variantCell != null && variantCell.getCellType() == CellType.STRING) {
//                data.add(new String[]{queryCell.getStringCellValue(), variantCell.getStringCellValue()});
//            }
//        }
//        workbook.close();
//        return data;
//    }
//}



//2nd try
//package StepDefinition;
//
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.*;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.When;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//
//public class tvsgroundTruth {
//    WebDriver driver;
//    WebDriverWait wait;
//    JavascriptExecutor jse;
//
//    public tvsgroundTruth() {
//        this.driver = ScreenshotHook.getDriver();
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//        this.jse = (JavascriptExecutor) driver;
//    }
//
//    @Given("user opens ChatGenie page2")
//    public void openChatGenie2() {
//        try {
//            driver.get("https://demoaiqod.great-site.net/?i=2");
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//            driver.manage().window().maximize();
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @When("click on make a wish icon to check link2")
//    public void clickOnMakeAWish2() throws InterruptedException {
//        try {
//            driver.findElement(By.id("chattoggle")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.id("name")).sendKeys("xyz");
//            Thread.sleep(2000);
//            driver.findElement(By.id("mobile")).sendKeys("8788341451");
//            Thread.sleep(2000);
//            driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//*[@id=\"myId\"]/ul[3]/li/div[2]/ul/li/button")).click();
//            Thread.sleep(3000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @And("process all queries from Excel2")
//    public void processAllQueriesFromExcel2() throws Exception {
//        try {
//            String filePath = "C:\\Users\\User\\Desktop\\prodzip\\Aiqodautomationdemo2\\src\\TVS Ground Truth.xlsx";
//            String sheetName = "English";
//
//            List<String[]> queryData = readExcelData(filePath, sheetName);
//
//            if (queryData.isEmpty()) {
//                System.err.println("❌ No data found in Excel.");
//                return;
//            }
//
//            WebElement chatInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                    By.xpath("//input[@id='btn-input-smart-chat']")));
//
//            for (String[] row : queryData) {
//                String userInput = row[0];    // Column B: User Query
//                String variantOption = row[1]; // Column D: Variant Option
//                String questionInput = row[2]; // Column F: Question Column
//
//                System.out.println("🚗 Processing: " + userInput);
//
//                // Step 1: Enter user query
//                sendMessage(chatInput, userInput);
//                waitForChatResponse();
//
//                // Step 2: Select variant or use Question column if no variant is found
//                if (!variantOption.trim().isEmpty()) {
//                    selectVariantOption(variantOption);
//                } else {
//                    System.out.println("⚠️ No variant option found. Using Question column input.");
//                    sendMessage(chatInput, questionInput);
//                }
//                waitForChatResponse();
//
//                // Step 3: Continue with process
//                sendMessage(chatInput, "2");
//
//                // Step 4: Click "Select Other Product" before the next query
//                clickSelectOtherProduct();
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @Then("close the browser2")
//    public void closeBrowser2() {
//        driver.quit();
//        System.out.println("✅ Browser closed.");
//    }
//
//    // Click on the variant option provided in Excel
//    private void selectVariantOption(String variant) throws InterruptedException {
//        try {
//            WebElement variantButton = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//button[normalize-space()='" + variant + "']")));
//            variantButton.click();
//            System.out.println("✅ Selected Variant: " + variant);
//            Thread.sleep(2000);
//        } catch (Exception e) {
//            System.err.println("⚠️ Variant option '" + variant + "' not found.");
//        }
//    }
//
//    // Click "Select Other Product" before moving to the next item
//    private void clickSelectOtherProduct() throws InterruptedException {
//        try {
//            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//p[@class='chatBox']")));
//            button.click();
//            Thread.sleep(1000);
//            driver.findElement(By.xpath("//button[@class='options-btn allowed']")).click();
//            Thread.sleep(1000);
//            System.out.println("✅ Clicked on 'Select Other Product'.");
//        } catch (Exception e) {
//            System.err.println("⚠️ 'Select Other Product' button not found.");
//        }
//    }
//
//    // Send a message in the chat input field
//    private void sendMessage(WebElement chatInput, String message) throws InterruptedException {
//        chatInput.sendKeys(message);
//        chatInput.sendKeys(Keys.ENTER);
//        Thread.sleep(2000); // Wait for response
//    }
//
//    // Wait for ChatGenie to respond
//    private void waitForChatResponse() throws InterruptedException {
//        Thread.sleep(20000); // Adjust timing based on response speed
//    }
//
//    // Read query, expected variant, and question from Excel
//    public static List<String[]> readExcelData(String filePath, String sheetName) throws IOException {
//        List<String[]> data = new ArrayList<>();
//        FileInputStream file = new FileInputStream(new File(filePath));
//        Workbook workbook = new XSSFWorkbook(file);
//        Sheet sheet = workbook.getSheet(sheetName);
//
//        for (Row row : sheet) {
//            if (row.getRowNum() == 0) continue; // Skip header row
//
//            Cell queryCell = row.getCell(1);  // Column B: User Query
//            Cell variantCell = row.getCell(3); // Column D: Expected Variant Option
//            Cell questionCell = row.getCell(5); // Column F: Question Column
//
//            if (queryCell != null && queryCell.getCellType() == CellType.STRING) {
//                String query = queryCell.getStringCellValue();
//                String variant = (variantCell != null && variantCell.getCellType() == CellType.STRING) 
//                                ? variantCell.getStringCellValue() 
//                                : "";
//                String question = (questionCell != null && questionCell.getCellType() == CellType.STRING) 
//                                ? questionCell.getStringCellValue() 
//                                : "";
//
//                data.add(new String[]{query, variant, question});
//            }
//        }
//        workbook.close();
//        return data;
//    }
//}



//3rd try
//package StepDefinition;
//
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.*;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.When;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//
//public class tvsgroundTruthtamil {
//    WebDriver driver;
//    WebDriverWait wait;
//    JavascriptExecutor jse;
//
//    public tvsgroundTruthtamil() {
//        this.driver = ScreenshotHook.getDriver();
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//        this.jse = (JavascriptExecutor) driver;
//    }
//
//    @Given("user opens ChatGenie page3")
//    public void openChatGenie3() {
//        try {
//            driver.get("https://demoaiqod.great-site.net/?i=2");
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//            driver.manage().window().maximize();
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @When("click on make a wish icon to check link3")
//    public void clickOnMakeAWish3() throws InterruptedException {
//        try {
//            driver.findElement(By.id("chattoggle")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.id("name")).sendKeys("xyz");
//            Thread.sleep(2000);
//            driver.findElement(By.id("mobile")).sendKeys("8788341451");
//            Thread.sleep(2000);
//            driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.xpath("//span[normalize-space()='<']")).click();
//            Thread.sleep(2000);
//            //change language
//            // Wait until dropdown is present and visible
//          //  WebDriverWait wait = new WebDriverWait(driver, 10);
//            WebElement languageDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//select[contains(@class, 'language-option')]")
//            ));
//
//            // Create a Select object
//            Select select = new Select(languageDropdown);
//
//            // Select Tamil by visible text
//            select.selectByVisibleText("Tamil");
//
//            System.out.println("✅ Tamil language selected successfully.");
//            driver.findElement(By.xpath("//*[@id=\"myId\"]/ul[3]/li/div[2]/ul/li/button")).click();
//            Thread.sleep(3000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @And("process all queries from Excel3")
//    public void processAllQueriesFromExcel3() throws Exception {
//        try {
//            String filePath = "C:\\Users\\User\\Desktop\\prodzip\\Aiqodautomationdemo2\\src\\TVS Ground Truth.xlsx";
//            String sheetName = "Tamil";
//
//            List<String[]> queryData = readExcelData(filePath, sheetName);
//
//            if (queryData.isEmpty()) {
//                System.err.println("❌ No data found in Excel.");
//                return;
//            }
//
//            WebElement chatInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                    By.xpath("//input[@id='btn-input-smart-chat']")));
//
//            for (String[] row : queryData) {
//                String userInput = row[0];    // Column B: User Query
//                String variantOption = row[1]; // Column E: Variant Option
//                String fallbackQuestion = row[2]; // Column D: Question if variant not found
//
//                System.out.println("🚗 Processing: " + userInput);
//
//                // Step 1: Enter user query
//                sendMessage(chatInput, userInput);
//                waitForChatResponse();
//
//                // Step 2: Pick the correct variant from response
//                if (!selectVariantOption(variantOption)) {
//                    // If no variant found, use the question from Column D
//                    System.out.println("Variant option '" + variantOption + "' not found. Using fallback question.");
//                    sendMessage(chatInput, fallbackQuestion);
//                    waitForChatResponse();
//                }
//
//                // Step 3: Confirm the selection
//                sendMessage(chatInput, "1");
//
//                // Step 4: Select "I want to select another product" before next query
//                clickSelectOtherProduct();
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
//    }
//
//    @Then("close the browser3")
//    public void closeBrowser3() {
//    //    driver.quit();
//    //    System.out.println("✅ Browser closed.");
//    }
//
//    // Click on the variant option provided in Excel
//    private boolean selectVariantOption(String variant) throws InterruptedException {
//        try {
//            WebElement variantButton = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//button[normalize-space()='" + variant + "']")));
//            variantButton.click();
//            System.out.println("✅ Selected Variant: " + variant);
//            Thread.sleep(2000);
//            return true;
//        } catch (Exception e) {
//            System.err.println("⚠️ Variant option '" + variant + "' not found.");
//            return false;
//        }
//    }
//
//    // Click "Select Other Product" before moving to the next item
//    private void clickSelectOtherProduct() throws InterruptedException {
//        try {
//            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//p[@class='chatBox']")));
//            button.click();
//            Thread.sleep(1000);
//            driver.findElement(By.xpath("//button[@class='options-btn allowed']")).click();
//            Thread.sleep(1000);
//            System.out.println("✅ Clicked on 'Select Other Product'.");
//        } catch (Exception e) {
//            System.err.println("⚠️ 'Select Other Product' button not found.");
//        }
//    }
//
//    // Send a message in the chat input field
//    private void sendMessage(WebElement chatInput, String message) throws InterruptedException {
//        chatInput.sendKeys(message);
//        chatInput.sendKeys(Keys.ENTER);
//        Thread.sleep(2000); // Wait for response
//    }
//
//    // Wait for ChatGenie to respond
//    private void waitForChatResponse() throws InterruptedException {
//        Thread.sleep(20000); // Adjust timing based on response speed
//    }
//
//    // Read query, expected variant, and fallback question from Excel
//    public static List<String[]> readExcelData(String filePath, String sheetName) throws IOException {
//        List<String[]> data = new ArrayList<>();
//        FileInputStream file = new FileInputStream(new File(filePath));
//        Workbook workbook = new XSSFWorkbook(file);
//        Sheet sheet = workbook.getSheet(sheetName);
//
//        for (Row row : sheet) {
//            if (row.getRowNum() == 0) continue; // Skip header row
//
//            Cell queryCell = row.getCell(1);   // Column B: User Query
//            Cell questionCell = row.getCell(3); // Column D: Question (fallback)
//            Cell variantCell = row.getCell(4);  // Column E: Expected Variant Option
//
//            if (queryCell != null && queryCell.getCellType() == CellType.STRING) {
//                String query = queryCell.getStringCellValue();
//                String question = (questionCell != null && questionCell.getCellType() == CellType.STRING)
//                        ? questionCell.getStringCellValue()
//                        : "";
//                String variant = (variantCell != null && variantCell.getCellType() == CellType.STRING)
//                        ? variantCell.getStringCellValue()
//                        : "";
//
//                data.add(new String[]{query, variant, question});
//            }
//        }
//        workbook.close();
//        return data;
//    }
//}







//4th try for tamil
package StepDefinition;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class tvsgroundtruthTamil {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor jse;

    public tvsgroundtruthTamil() {
        this.driver = ScreenshotHook.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.jse = (JavascriptExecutor) driver;
    }

    @Given("user opens ChatGenie page3")
    public void openChatGenie3() {
        try {
            driver.get("https://demoaiqod.great-site.net/?i=2");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
            driver.manage().window().maximize();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @When("click on make a wish icon to start chat3")
    public void clickOnMakeAWish3() throws InterruptedException {
        try {
            driver.findElement(By.id("chattoggle")).click();
            Thread.sleep(2000);
            driver.findElement(By.id("name")).sendKeys("xyz");
            Thread.sleep(2000);
            driver.findElement(By.id("mobile")).sendKeys("8788341451");
            Thread.sleep(2000);
            driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
            Thread.sleep(2000);
            driver.findElement(By.xpath("//button[normalize-space()='Start Chat']")).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("//span[normalize-space()='<']")).click();
          Thread.sleep(2000);
          //change language
          // Wait until dropdown is present and visible
        //  WebDriverWait wait = new WebDriverWait(driver, 10);
          WebElement languageDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
              By.xpath("//select[contains(@class, 'language-option')]")
          ));

          // Create a Select object
          Select select = new Select(languageDropdown);

          // Select Tamil by visible text
          select.selectByVisibleText("Tamil");

          System.out.println("✅ Tamil language selected successfully.");
            driver.findElement(By.xpath("//*[@id=\"myId\"]/ul[3]/li/div[2]/ul/li/button")).click();
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
            throw e;
        }
    }

    @And("process all queries from Tamil sheet3")
    public void processAllQueriesFromTamil3() throws Exception {
        try {
            String filePath = "C:\\Users\\User\\eclipse-workspace\\existingUser\\src\\TVS Ground Truth.xlsx";
            String sheetName = "Tamil";  // ✅ Updated sheet name

            List<String[]> queryData = readExcelData(filePath, sheetName);

            if (queryData.isEmpty()) {
                System.err.println("❌ No data found in Excel.");
                return;
            }

            WebElement chatInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@id='btn-input-smart-chat']")));

            for (String[] row : queryData) {
                String userInput = row[0];     // Column A: Tamil Query
                String expectedAnswer = row[1]; // Column B: Expected Answer (if needed)
                String fallbackQuestion = row[2]; // Column C: Question (fallback)
                String variantOption = row[3]; // Column D: Variant Option (if applicable)

                System.out.println("🚀 Processing: " + userInput);

                // Step 1: Enter user query
                sendMessage(chatInput, userInput);
                waitForChatResponse();

                // Step 2: Pick the correct variant from response
                if (!selectVariantOption(variantOption)) {
                    // If no variant found, use the question from Column C
                    System.out.println("⚠️ Variant option '" + variantOption + "' not found. Using fallback question.");
                    sendMessage(chatInput, fallbackQuestion);
                    waitForChatResponse();
                }

                // Step 3: Confirm the selection
                sendMessage(chatInput, "2");

                // Step 4: Select "I want to select another product" before next query
                clickSelectOtherProduct();
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Then("close the browser3")
    public void closeBrowser3() {
        driver.quit();
        System.out.println("✅ Browser closed.");
    }

    // Click on the variant option provided in Excel
    private boolean selectVariantOption(String variant) throws InterruptedException {
        try {
            WebElement variantButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='" + variant + "']")));
            variantButton.click();
            System.out.println("✅ Selected Variant: " + variant);
            Thread.sleep(2000);
            return true;
        } catch (Exception e) {
            System.err.println("⚠️ Variant option '" + variant + "' not found.");
            return false;
        }
    }

    // Click "Select Other Product" before moving to the next item
    private void clickSelectOtherProduct() throws InterruptedException {
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//p[@class='chatBox']")));
            button.click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//button[@class='options-btn allowed']")).click();
            Thread.sleep(1000);
            System.out.println("✅ Clicked on 'Select Other Product'.");
        } catch (Exception e) {
            System.err.println("⚠️ 'Select Other Product' button not found.");
        }
    }

    // Send a message in the chat input field
    private void sendMessage(WebElement chatInput, String message) throws InterruptedException {
        chatInput.sendKeys(message);
        chatInput.sendKeys(Keys.ENTER);
        Thread.sleep(2000); // Wait for response
    }

    // Wait for ChatGenie to respond
    private void waitForChatResponse() throws InterruptedException {
        Thread.sleep(20000); // Adjust timing based on response speed
    }

    // Read query, expected variant, and fallback question from Excel
    public static List<String[]> readExcelData(String filePath, String sheetName) throws IOException {
        List<String[]> data = new ArrayList<>();
        FileInputStream file = new FileInputStream(new File(filePath));
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // Skip header row

            Cell queryCell = row.getCell(0);   // Column A: Tamil Query
            Cell expectedAnswerCell = row.getCell(1); // Column B: Expected Answer
            Cell questionCell = row.getCell(2); // Column C: Question (fallback)
            Cell variantCell = row.getCell(3);  // Column D: Expected Variant Option

            if (queryCell != null && queryCell.getCellType() == CellType.STRING) {
                String query = queryCell.getStringCellValue();
                String expectedAnswer = (expectedAnswerCell != null && expectedAnswerCell.getCellType() == CellType.STRING)
                        ? expectedAnswerCell.getStringCellValue()
                        : "";
                String question = (questionCell != null && questionCell.getCellType() == CellType.STRING)
                        ? questionCell.getStringCellValue()
                        : "";
                String variant = (variantCell != null && variantCell.getCellType() == CellType.STRING)
                        ? variantCell.getStringCellValue()
                        : "";

                data.add(new String[]{query, expectedAnswer, question, variant});
            }
        }
        workbook.close();
        return data;
    }
}

