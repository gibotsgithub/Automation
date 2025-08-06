//main
//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
////
//import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class ScreenshotHook {
//    private static WebDriver driver;
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario() {
//        try {
//            System.out.println("before scenario");
//            WebDriverManager.chromedriver().setup(); // Automatically sets up the ChromeDriver
//            
//            ChromeOptions options = new ChromeOptions();
//   //         options.addArguments("--headless"); // Enable headless mode
//            options.addArguments("--disable-gpu");
//            options.addArguments("--window-size=1920,1080");
//            
//     
//          options.addArguments("--disable-extensions");
//          options.addArguments("--proxy-server='direct://'");
//          options.addArguments("--proxy-bypass-list=*");
//          options.addArguments("--start-maximized");
//          options.addArguments("--disable-dev-shm-usage");
//          options.addArguments("--no-sandbox");
//          options.addArguments("--ignore-certificate-errors");
//            
//          //disable chache
//          options.addArguments("--disable-cache");
//          options.addArguments("--disable-application-cache");
//          options.addArguments("--aggressive-cache-discard");
//            
//            
//           
//           
//            driver = new ChromeDriver(options);
//            driver.manage().window().maximize();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario sc) {
//        System.out.println("after scenario");
//
//        if (driver != null) {
//            try {
//                // Wait until the page is fully loaded (example: wait for a specific element)
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                if (sc.isFailed()) {
//                    sc.attach(screenshot, "image/png", "taking screenshot");
//                } else {
//                    sc.attach(screenshot, "image/png", "screenshot attached");
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                try {
//                    driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
//                try {
//                    killProcess("chromedriver.exe");
//                    killProcess("chrome.exe");
//                  System.out.println("Killed lingering Chrome processes");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//}
//






















//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class ScreenshotHook {
//    private static WebDriver driver;
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario() {
//        try {
//            System.out.println("before scenario");
//            WebDriverManager.chromedriver().setup(); // Automatically sets up the ChromeDriver
//            
//            ChromeOptions options = new ChromeOptions();
//            options.addArguments("--headless"); // Enable headless mode
//            options.addArguments("--disable-gpu");
//            options.addArguments("--window-size=1920,1080");
//            
//           // options.addArguments("--headless");
//          //options.addArguments("--disable-gpu");
//          //options.addArguments("--window-size=1920,1080");
//          options.addArguments("--disable-extensions");
//          options.addArguments("--proxy-server='direct://'");
//          options.addArguments("--proxy-bypass-list=*");
//          options.addArguments("--start-maximized");
//          options.addArguments("--disable-dev-shm-usage");
//          options.addArguments("--no-sandbox");
//          options.addArguments("--ignore-certificate-errors");
//            
//            
//            
//            
//            
//            
//            
//            
//            
//            driver = new ChromeDriver(options);
//            driver.manage().window().maximize();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario sc) {
//        System.out.println("after scenario");
//
//        if (driver != null) {
//            try {
//                // Wait until the page is fully loaded (example: wait for a specific element)
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                if (sc.isFailed()) {
//                    sc.attach(screenshot, "image/png", "taking screenshot");
//                } else {
//                    sc.attach(screenshot, "image/png", "screenshot attached");
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                try {
//                    driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
//                try {
//                    killProcess("chromedriver.exe");
//                    killProcess("chrome.exe");
//                    System.out.println("Killed lingering Chrome processes");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//}
//
//




//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class ScreenshotHook {
//    private static WebDriver driver;
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        try {
//            System.out.println("before scenario");
//            WebDriverManager.chromedriver().setup();
//
//            ChromeOptions options = new ChromeOptions();
//
//            // Check if the scenario is tagged with @noHeadless
//            if (scenario.getSourceTagNames().contains("@noHeadless")) {
//                System.out.println("Running without headless mode for Gmail login");
//            } else {
//                System.out.println("Running in headless mode");
//                options.addArguments("--headless");
//            }
//
//            options.addArguments("--disable-gpu");
//            options.addArguments("--window-size=1920,1080");
//            options.addArguments("--disable-extensions");
//            options.addArguments("--proxy-server='direct://'");
//            options.addArguments("--proxy-bypass-list=*");
//            options.addArguments("--start-maximized");
//            options.addArguments("--disable-dev-shm-usage");
//            options.addArguments("--no-sandbox");
//            options.addArguments("--ignore-certificate-errors");
//
//            driver = new ChromeDriver(options);
//            driver.manage().window().maximize();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario sc) {
//        System.out.println("after scenario");
//
//        if (driver != null) {
//            try {
//                // Wait until the page is fully loaded (example: wait for a specific element)
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                if (sc.isFailed()) {
//                    sc.attach(screenshot, "image/png", "taking screenshot");
//                } else {
//                    sc.attach(screenshot, "image/png", "screenshot attached");
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                try {
//                    driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
//                try {
//                    killProcess("chromedriver.exe");
//                    killProcess("chrome.exe");
//                    System.out.println("Killed lingering Chrome processes");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//}

//3
//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class ScreenshotHook {
//    private static WebDriver driver;
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        System.out.println("before scenario: " + scenario.getName());
//        WebDriverManager.chromedriver().setup();
//
//        ChromeOptions options = new ChromeOptions();
//
//        // Check if the scenario is tagged with @noHeadless
//        if (scenario.getSourceTagNames().contains("@noHeadless")) {
//            System.out.println("Running without headless mode for Gmail login");
//        } else {
//            System.out.println("Running in headless mode");
//            options.addArguments("--headless");
//        
//
//        options.addArguments("--disable-gpu");
//        options.addArguments("--window-size=1920,1080");
//        options.addArguments("--disable-extensions");
//        options.addArguments("--proxy-server='direct://'");
//        options.addArguments("--proxy-bypass-list=*");
//        options.addArguments("--start-maximized");
//        options.addArguments("--disable-dev-shm-usage");
//        options.addArguments("--no-sandbox");
//        options.addArguments("--ignore-certificate-errors");
//        options.addArguments("--disable-features=VizDisplayCompositor");
//        options.addArguments("--enable-features=NetworkService,NetworkServiceInProcess");
//
//        }
//        try {
//            driver = new ChromeDriver(options);
//            driver.manage().window().maximize();
//        } catch (Exception e) {
//            System.err.println("Failed to initialize WebDriver: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario scenario) {
//        System.out.println("after scenario: " + scenario.getName());
//
//        if (driver != null) {
//            try {
//                // Wait until the page is fully loaded (example: wait for a specific element)
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                if (scenario.isFailed()) {
//                    scenario.attach(screenshot, "image/png", "screenshot on failure");
//                } else {
//                    scenario.attach(screenshot, "image/png", "screenshot on success");
//                }
//            } catch (Exception e) {
//                System.err.println("Error during screenshot capture: " + e.getMessage());
//                e.printStackTrace();
//            } finally {
//                try {
//                    driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    System.err.println("Failed to quit the driver: " + e.getMessage());
//                    e.printStackTrace();
//                }
//
//                // Clean up lingering processes
//                try {
//                    killProcess("chromedriver.exe");
//                    killProcess("chrome.exe");
//                    System.out.println("Killed lingering Chrome processes");
//                } catch (Exception e) {
//                    System.err.println("Failed to kill Chrome processes: " + e.getMessage());
//                    e.printStackTrace();
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized or has already quit.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//}

//4
//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class ScreenshotHook {
//    private static WebDriver driver;
//    private static boolean isHeadless;
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        try {
//            System.out.println("before scenario");
//            WebDriverManager.chromedriver().setup(); // Automatically sets up the ChromeDriver
//            
//            ChromeOptions options = new ChromeOptions();
//            
//            // Check if the scenario has the @noHeadless tag
//            if (scenario.getSourceTagNames().contains("@noHeadless")) {
//                isHeadless = false;
//            } else {
//                isHeadless = true;
//            }
//            
//            if (isHeadless) {
//                options.addArguments("--headless"); // Enable headless mode
//                options.addArguments("--disable-gpu");
//                options.addArguments("--window-size=1920,1080");
//            }
//            
//            options.addArguments("--disable-extensions");
//            options.addArguments("--proxy-server='direct://'");
//            options.addArguments("--proxy-bypass-list=*");
//            options.addArguments("--start-maximized");
//            options.addArguments("--disable-dev-shm-usage");
//            options.addArguments("--no-sandbox");
//            options.addArguments("--ignore-certificate-errors");
//
//            driver = new ChromeDriver(options);
//            
//            if (!isHeadless) {
//                driver.manage().window().maximize();
//            }
//            
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario sc) {
//        System.out.println("after scenario");
//
//        if (driver != null) {
//            try {
//                // Wait until the page is fully loaded (example: wait for a specific element)
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                if (sc.isFailed()) {
//                    sc.attach(screenshot, "image/png", "taking screenshot");
//                } else {
//                    sc.attach(screenshot, "image/png", "screenshot attached");
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                try {
//                    driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
//                try {
//                    killProcess("chromedriver.exe");
//                    killProcess("chrome.exe");
//                    System.out.println("Killed lingering Chrome processes");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//}
//

//5 currenty using this
//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class ScreenshotHook {
//    private static WebDriver driver;
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        try {
//            System.out.println("before scenario");
//            WebDriverManager.chromedriver().timeout(30).setup();
//
//            ChromeOptions options = new ChromeOptions();
//
//            // Check if the scenario has the @noHeadless tag
//            if (scenario.getSourceTagNames().contains("@noHeadless")) {
//                System.out.println("Running in non-headless mode for scenario: " + scenario.getName());
//            } else {
//                System.out.println("Running in headless mode for scenario: " + scenario.getName());
//             //   options.addArguments("--headless");
//                options.addArguments("--headless=new");
//            }
//
//            options.addArguments("--disable-gpu");
//            options.addArguments("--window-size=1920,1080");
//            options.addArguments("--disable-extensions");
//            options.addArguments("--proxy-server='direct://'");
//            options.addArguments("--proxy-bypass-list=*");
//            options.addArguments("--start-maximized");
//            options.addArguments("--disable-dev-shm-usage");
//            options.addArguments("--no-sandbox");
//            options.addArguments("--ignore-certificate-errors");
//
//            // Disable cache
//            options.addArguments("--disable-application-cache"); 
//            options.addArguments("no-cache");
//            options.addArguments("disable-cache");
//
//            // Initialize WebDriver
//            driver = new ChromeDriver(options);
//            driver.manage().window().maximize();
//
//            // Cast the driver to JavascriptExecutor to use executeScript
//          //  JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
//
//            // Clear local and session storage
//         //   jsExecutor.executeScript("window.localStorage.clear();");
//         //   jsExecutor.executeScript("window.sessionStorage.clear();");
//
//            // Optionally delete cookies as well if needed
//            driver.manage().deleteAllCookies();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario sc) throws InterruptedException {
//        System.out.println("after scenario");
//        Thread.sleep(1000); 
//
//        if (driver != null) {
//            try {
//                // Wait until the page is fully loaded (example: wait for a specific element)
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                if (sc.isFailed()) {
//                    sc.attach(screenshot, "image/png", "taking screenshot");
//                } else {
//                    sc.attach(screenshot, "image/png", "screenshot attached");
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                try {
//                  driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
//                try {
//                    killProcess("chromedriver.exe");
//                   killProcess("chrome.exe");
//                    System.out.println("Killed lingering Chrome processes");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//}


//cookies handling
//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.util.Set;
//
//public class ScreenshotHook {
//    private static WebDriver driver;
//    private static Set<Cookie> savedCookies;  // Store cookies to maintain session
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        try {
//            System.out.println("before scenario");
//            WebDriverManager.chromedriver().setup();
//
//            ChromeOptions options = new ChromeOptions();
//
//            // Check if the scenario has the @noHeadless tag
//            if (scenario.getSourceTagNames().contains("@noHeadless")) {
//                System.out.println("Running in non-headless mode for scenario: " + scenario.getName());
//            } else {
//                System.out.println("Running in headless mode for scenario: " + scenario.getName());
//                options.addArguments("--headless");
//            }
//
//            options.addArguments("--disable-gpu");
//            options.addArguments("--window-size=1920,1080");
//            options.addArguments("--disable-extensions");
//            options.addArguments("--proxy-server='direct://'");
//            options.addArguments("--proxy-bypass-list=*");
//            options.addArguments("--start-maximized");
//            options.addArguments("--disable-dev-shm-usage");
//            options.addArguments("--no-sandbox");
//            options.addArguments("--ignore-certificate-errors");
//            
//            //disable chache
//          options.addArguments("--disable-cache");
//          options.addArguments("--disable-application-cache");
//          options.addArguments("--aggressive-cache-discard");
//            
//            
//            
//
//            driver = new ChromeDriver(options);
//            driver.manage().window().maximize();
//
//            // Restore cookies if available
//            if (savedCookies != null) {
//                reuseCookies(savedCookies);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario sc) {
//        System.out.println("after scenario");
//
//        if (driver != null) {
//            try {
//                // Wait until the page is fully loaded
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//                // Take screenshot
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                // Attach screenshot to scenario
//                if (sc.isFailed()) {
//                    sc.attach(screenshot, "image/png", "taking screenshot");
//                } else {
//                    sc.attach(screenshot, "image/png", "screenshot attached");
//                }
//
//                // Save cookies before quitting
//                savedCookies = driver.manage().getCookies();
//
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                try {
//                    driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
//                try {
//                    killProcess("chromedriver.exe");
//                    killProcess("chrome.exe");
//                    System.out.println("Killed lingering Chrome processes");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//
//    // Save cookies to maintain session between scenarios
//    private void storeCookies() {
//        savedCookies = driver.manage().getCookies();
//    }
//
//    // Reuse cookies for session continuation
//    private void reuseCookies(Set<Cookie> cookies) {
//        for (Cookie cookie : cookies) {
//            driver.manage().addCookie(cookie);
//        }
//        driver.navigate().refresh();
//    }
//}

//for mozilla



//4625
//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class ScreenshotHook {
//    private static WebDriver driver;
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        try {
//            System.out.println("before scenario");
//            WebDriverManager.firefoxdriver().timeout(30).setup();
//
//            FirefoxOptions options = new FirefoxOptions();
//
//            // Check if the scenario has the @noHeadless tag
//            if (scenario.getSourceTagNames().contains("@noHeadless")) {
//                System.out.println("Running in non-headless mode for scenario: " + scenario.getName());
//            } else {
//                System.out.println("Running in headless mode for scenario: " + scenario.getName());
//                options.addArguments("--headless"); // Headless mode for Firefox
//            }
//            
////            options.setAcceptInsecureCerts(true);
//            options.addArguments("--width=1920");
//            options.addArguments("--height=1080");
//            options.addArguments("--disable-extensions");
//
//            // Initialize WebDriver
//            driver = new FirefoxDriver(options);
//            driver.manage().window().maximize();
//            driver.manage().deleteAllCookies();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario sc) throws InterruptedException {
//        System.out.println("after scenario");
//        Thread.sleep(1000);
//
//        if (driver != null) {
//            try {
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                if (sc.isFailed()) {
//                    sc.attach(screenshot, "image/png", "taking screenshot");
//                } else {
//                    sc.attach(screenshot, "image/png", "screenshot attached");
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                try {
//                    driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
//               try {
//                    killProcess("geckodriver.exe");
//                    killProcess("firefox.exe");
//                    System.out.println("Killed lingering Firefox processes");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//}


//4625mozila
package StepDefinition;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScreenshotHook {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        try {
            System.out.println("before scenario");

            WebDriverManager.firefoxdriver().timeout(30).setup();

            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--headless");
            options.addArguments("--width=1920");
            options.addArguments("--height=1080");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-application-cache");

            driver = new FirefoxDriver(options);

            System.out.println("Firefox launched with headless mode at 1920x1080");

            driver.manage().deleteAllCookies();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @After
    public void afterScenario(Scenario sc) {
        System.out.println("after scenario");

        if (driver != null) {
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

                TakesScreenshot ts = (TakesScreenshot) driver;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

                sc.attach(screenshot, "image/png", sc.getName() + " Screenshot");

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
               try {
                    driver.quit();
                    System.out.println("Driver quit successfully");
                } catch (Exception e) {
                    e.printStackTrace();
                    System.out.println("Failed to quit the driver");
                }

                // Kill lingering processes
                try {
                    killProcess("geckodriver.exe");
                    killProcess("firefox.exe");
                  System.out.println("Killed lingering Firefox processes");
               } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            System.out.println("WebDriver instance is not initialized.");
        }
    }

    private void killProcess(String processName) throws Exception {
        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
        Process process = processBuilder.start();
        process.waitFor();
    }
}




//session id null solution
//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
//import org.openqa.selenium.remote.RemoteWebDriver;
//
//import java.time.Duration;
//
//public class ScreenshotHook {
//    // ✅ Remove static to make it instance-level (thread-safe for parallel runs)
//    private WebDriver driver;
//
//    // ✅ Getter for driver to use inside step definitions via dependency injection pattern
//    public WebDriver getDriver() {
//        return driver;
//    }
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        try {
//            System.out.println("before scenario");
//
//            WebDriverManager.firefoxdriver().timeout(30).setup();
//
//            FirefoxOptions options = new FirefoxOptions();
//            options.addArguments("--headless");
//            options.addArguments("--width=1920");
//            options.addArguments("--height=1080");
//            options.addArguments("--disable-gpu");
//            options.addArguments("--no-sandbox");
//            options.addArguments("--disable-dev-shm-usage");
//            options.addArguments("--disable-application-cache");
//
//            driver = new FirefoxDriver(options);
//
//            System.out.println("Firefox launched with headless mode at 1920x1080");
//
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//            driver.manage().deleteAllCookies();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario sc) {
//        System.out.println("after scenario");
//
//        if (driver != null) {
//            try {
//                // ✅ Safe check for valid session before interacting with driver
//                if (((RemoteWebDriver) driver).getSessionId() != null) {
//                    // ✅ Take screenshot directly — no need to wait for body element
//                    TakesScreenshot ts = (TakesScreenshot) driver;
//                    byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//                    sc.attach(screenshot, "image/png", sc.getName() + " Screenshot");
//                }
//            } catch (NoSuchSessionException nse) {
//                System.out.println("Session already closed.");
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                try {
//                    driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // ✅ Optional: kill lingering processes only if necessary — wrap in try-catch
//                try {
//                    killProcess("geckodriver.exe");
//                    killProcess("firefox.exe");
//                    System.out.println("Killed lingering Firefox processes");
//                } catch (Exception e) {
//                    System.out.println("No lingering processes to kill.");
//                }
//            }
//        } else {
//            System.out.println("WebDriver instance is not initialized.");
//        }
//    }
//
//    private void killProcess(String processName) throws Exception {
//        ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//        Process process = processBuilder.start();
//        process.waitFor();
//    }
//}










