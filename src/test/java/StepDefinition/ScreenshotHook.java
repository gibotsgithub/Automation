package StepDefinition;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class ScreenshotHook {
	private static WebDriver driver;

	public static WebDriver getDriver() {
		return driver;
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		try {
			System.out.println("before scenario");

			WebDriverManager.chromedriver().timeout(30).setup();

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless=new");
			options.addArguments("--disable-gpu");
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--disable-application-cache");
			options.addArguments("no-cache");
			options.addArguments("disable-cache");

			driver = new ChromeDriver(options);

			// Set viewport size via DevTools (CDP)
			driver.get("about:blank");
			((ChromeDriver) driver).executeCdpCommand("Emulation.setDeviceMetricsOverride",
					Map.of("width", 1920, "height", 1080, "deviceScaleFactor", 1, "mobile", false));

			System.out.println("Viewport size forced via CDP to 1920x1080");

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
				// Wait until the page is fully loaded (example: wait for a specific element)
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

				TakesScreenshot ts = (TakesScreenshot) driver;
				byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

				// Attach screenshot in any case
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
					killProcess("chromedriver.exe");
					killProcess("chrome.exe");
					System.out.println("Killed lingering Chrome processes");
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
//




//package StepDefinition;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.Dimension;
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
//	private static WebDriver driver;
//
//	public static WebDriver getDriver() {
//		return driver;
//	}
//
//	@Before
//	public void beforeScenario(Scenario scenario) {
//		try {
//			System.out.println("before scenario");
//
//			WebDriverManager.chromedriver().timeout(30).setup();
//
//			ChromeOptions options = new ChromeOptions();
////			options.addArguments("--headless=new");
//			options.addArguments("--disable-gpu");
//			options.addArguments("--window-size=1920,1080");
//			options.addArguments("--no-sandbox");
//			options.addArguments("--disable-dev-shm-usage");
//
//			// Disable cache
//			options.addArguments("--disable-application-cache");
//			options.addArguments("no-cache");
//			options.addArguments("disable-cache");
//
//			// Initialize WebDriver
//			driver = new ChromeDriver(options);
////            driver.manage().window().maximize();
//
//			driver.manage().window().setSize(new Dimension(1920, 1080));
//			// confirm viewport size if needed
//			System.out.println("Viewport Size: " + driver.manage().window().getSize());
//
//			// Optionally delete cookies as well if needed
//			driver.manage().deleteAllCookies();
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	@After
//	public void afterScenario(Scenario sc) {
//		System.out.println("after scenario");
//
//		if (driver != null) {
//			try {
//				// Wait until the page is fully loaded (example: wait for a specific element)
//				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//				wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//				TakesScreenshot ts = (TakesScreenshot) driver;
//				byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//				if (sc.isFailed()) {
//					sc.attach(screenshot, "image/png", "taking screenshot");
//				} else {
//					sc.attach(screenshot, "image/png", "screenshot attached");
//				}
//			} catch (Exception e) {
//				e.printStackTrace();
//			} finally {
//				try {
////					driver.quit();
//					System.out.println("Driver quit successfully");
//				} catch (Exception e) {
//					e.printStackTrace();
//					System.out.println("Failed to quit the driver");
//				}
//
//				// Clean up lingering processes
////				try {
////					killProcess("chromedriver.exe");
////					killProcess("chrome.exe");
////					System.out.println("Killed lingering Chrome processes");
////				} catch (Exception e) {
////					e.printStackTrace();
////				}
//			}
//		} else {
//			System.out.println("WebDriver instance is not initialized.");
//		}
//	}
//
//	private void killProcess(String processName) throws Exception {
//		ProcessBuilder processBuilder = new ProcessBuilder("taskkill", "/F", "/IM", processName, "/T");
//		Process process = processBuilder.start();
//		process.waitFor();
//	}
//}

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
//     //               driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
////                try {
////                    killProcess("chromedriver.exe");
////                    killProcess("chrome.exe");
////                    System.out.println("Killed lingering Chrome processes");
////               } catch (Exception e) {
////                    e.printStackTrace();
////                }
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
//            // Check if the scenario has the @noHeadless tag
//            if (scenario.getSourceTagNames().contains("@noHeadless")) {
//                System.out.println("Running in non-headless mode for scenario: " + scenario.getName());
//            } else {
//                System.out.println("Running in headless mode for scenario: " + scenario.getName());
//              options.addArguments("--headless");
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
//               driver.quit();
//                    System.out.println("Driver quit successfully");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    System.out.println("Failed to quit the driver");
//                }
//
//                // Clean up lingering processes
//               try {
//                   killProcess("chromedriver.exe");
//                   killProcess("chrome.exe");
//                  System.out.println("Killed lingering Chrome processes");
//               } catch (Exception e) {
//                   e.printStackTrace();
//               }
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














//chrome 2725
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
//
//            WebDriverManager.chromedriver().timeout(30).setup();
//
//            ChromeOptions options = new ChromeOptions();
//            options.addArguments("--headless=new");
//            options.addArguments("--window-size=1920,1080");
//            options.addArguments("--disable-gpu");
//            options.addArguments("--no-sandbox");
//            options.addArguments("--disable-dev-shm-usage");
//            options.addArguments("--disable-application-cache");
//
//            driver = new ChromeDriver(options);
//
//            System.out.println("Chrome launched with headless mode at 1920x1080");
//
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
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
//
//                TakesScreenshot ts = (TakesScreenshot) driver;
//                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//                sc.attach(screenshot, "image/png", sc.getName() + " Screenshot");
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
//                // Kill lingering processes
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

