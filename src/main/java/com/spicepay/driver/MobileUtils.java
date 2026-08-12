package com.spicepay.driver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.Date;

public class MobileUtils {

    public static AndroidDriver driver;
    private ExtentReports extReport;
    public static ExtentTest extLogger;
    private WebDriverWait wait;


    public void launch_Phone(String deviceType, String version, String deviceName, String deviceId, String appName) {
        if(driver==null){
            DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
            desiredCapabilities.setCapability("appium:platformName", deviceType);
            desiredCapabilities.setCapability("appium:platformVersion", version);
            desiredCapabilities.setCapability("appium:deviceName", deviceName);
            desiredCapabilities.setCapability("appium:udid", deviceId);
            desiredCapabilities.setCapability("appium:app", appName);

            desiredCapabilities.setCapability("appium:automationName", "UiAutomator2");
            desiredCapabilities.setCapability("appium:autoGrantPermissions", true);

            desiredCapabilities.setCapability("appium:noReset", true);
            desiredCapabilities.setCapability("appium:appPackage", "com.upi.spicepay");
            desiredCapabilities.setCapability("appium:appActivity", "com.upi.spicepay.MainActivity");
            desiredCapabilities.setCapability("appium:launchTimeout", 60000);

            try {
                URL url = new URL("http://127.0.0.1:4723/wd/hub");
                driver = new AndroidDriver(url, desiredCapabilities);

                //   extLogger.log(Status.PASS,
                //       deviceName + " Driver launched successfully with APK: " + appName);

            } catch (MalformedURLException e) {
                //    extLogger.log(Status.INFO, "Malformed URL: " + e.getMessage());
                e.printStackTrace();

            } catch (Exception e) {
                //    extLogger.log(Status.FAIL, "Failed initializing driver: " + e.getMessage());
                e.printStackTrace();
            }
        }

    }


    public void extentReport() {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String reportPath = System.getProperty("user.dir") + "\\ExtentReport\\" + timestamp + "report.html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        extReport = new ExtentReports();
        extReport.attachReporter(spark);
        extReport.setSystemInfo("OS Name", "Windows 11");
        extReport.setSystemInfo("Tester", "Chandan Kumar");
        extReport.setSystemInfo("Environment", "Production");
        extReport.setSystemInfo("Server", "Appium GUI Server");
        extReport.setSystemInfo("Framework", "BDD Hybrid - Appium + Cucumber + TestNG");
    }


    public ExtentReports getExtReport() {
        return extReport;
    }

    public static ExtentTest getExtentLogger() {
        return extLogger;
    }

    public void setExtentLogger(String mt) {
        extLogger = extReport.createTest(mt);
    }

    public void flushReport() {
       // extReport.flush();
    }

    public void quitDriver() {
        try {
            driver.quit();
          //  extLogger.log(Status.PASS, "Driver successfully quit");
        } catch (Exception e) {
           // extLogger.log(Status.FAIL, "Failed to quit the driver: " + e.getMessage());
        }
    }

    public String takeScreenShot(String name) {
        TakesScreenshot takeScreenShot = (TakesScreenshot) driver;
        File file = takeScreenShot.getScreenshotAs(OutputType.FILE);
        File destinationFile = new File(System.getProperty("user.dir") + "\\Screenshot\\failed" + name + ".png");

        try {
            FileUtils.copyFile(file, destinationFile);
           // extLogger.log(Status.PASS, "ScreenShot Taken Successfully" + destinationFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
           // extLogger.log(Status.FAIL, "Failed To Taken ScreenShot" + e.getMessage());
        }
        return destinationFile.getAbsolutePath();
    }

    public static AppiumDriver getDriver() {
        return driver;
    }

    public WebDriverWait implicit_Wait() {
        return wait;
    }

    public void implicitWait1(int implicitWait) {
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
          //  extLogger.log(Status.PASS, "Implicit wait set successfully for " + implicitWait + " seconds");
        } catch (Exception e) {
//            extLogger.log(Status.FAIL, "Failed to set implicit wait: " + e.getMessage());
        }
    }

    public WebElement waitForElementToBeVisible(WebDriver driver, By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            extLogger.log(Status.PASS, "Waiting for element to be visiable" + locator.toString());
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            extLogger.log(Status.FAIL, "Element not visible within" + timeoutInSeconds + "seconds" + locator);
        }
        return null;
    }


    public void closeDriver() {
        try {
            driver.close();
            extLogger.log(Status.PASS, "Driver window closed successfully");
        } catch (Exception e) {
            extLogger.log(Status.FAIL, "Failed to close the driver window: " + e.getMessage());
        }
    }


    public void click(WebElement element) {
        try {
            element.click();
            System.out.println("Clicked on: " + element);
        } catch (Exception e) {
            System.out.println("Failed to click on element: " + e.getMessage());
            throw e;
        }
    }

    public void sendKeys(WebElement element, String text) {
        try {
            element.click();
            element.clear();
            element.sendKeys(text);
            System.out.println("Entered text: " + text);
        } catch (Exception e) {
            System.out.println("Failed to send keys: " + e.getMessage());
            throw e;
        }
    }

    // Swipe action (could be a reusable method)
    @SuppressWarnings("deprecation")
    public void swipeUp() {
        // Add the swipe logic here (like you did in the previous example with TouchAction)
        @SuppressWarnings("rawtypes")
        TouchAction action = new TouchAction((PerformsTouchActions) driver);

        // Starting point near the bottom of the screen (adjust coordinates as needed)
        int startX = 500;
        int startY = 2200;
        // Target point to drag towards (adjust coordinates as needed)
        int moveX = 520;
        int moveY = 1500;
        // Perform the click, hold, drag upwards, and release
        action.press(PointOption.point(startX, startY)) // Press down at the starting point
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500))) // Optional wait during the hold
                .moveTo(PointOption.point(moveX, moveY)) // Drag upwards
                .release() // Release the drag
                .perform(); // Perform the action

    }

    public boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false; // element not found or not visible
        }
    }

    public String getText(WebElement element) {
        try {
            return element.getText();
        } catch (Exception e) {
            return null; // element not found
        }
    }

    public WebElement waitForVisibility(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }


    public static void waitForElementToBeVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(element));
    }


    public static void waitForElementToBeClickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void click(WebElement element, String name) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        System.out.println("Clicked: " + name);
    }

    public void type(WebElement element, String value, String name) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(value);
        System.out.println("Typed into " + name + ": " + value);
    }

     public void hideKeyboard() {
        try {
            ((AndroidDriver) driver).hideKeyboard();
            System.out.println("Keyboard hidden");
        } catch (Exception e) {
            System.out.println("Failed to hide the keyboard: " + e.getMessage());
        }
    }


    @SuppressWarnings("deprecation")
    public void swipeUp8Percent() {  // This method is used for only 8% scroll on the page

        Dimension size = driver.manage().window().getSize();
        int width = size.getWidth();
        int height = size.getHeight();

        int startX = width / 2;

        // 8% swipe = startY - endY difference = 0.08
        int startY = (int) (height * 0.54);   // start slightly below middle
        int endY   = (int) (height * 0.46);   // move up 8%

        TouchAction action = new TouchAction((PerformsTouchActions) driver);
        action
                .press(PointOption.point(startX, startY))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
                .moveTo(PointOption.point(startX, endY))
                .release()
                .perform();
    }



    public void uninstallApp(String appPackage) {
        try {
            if (driver != null) {
                driver.removeApp(appPackage);
                System.out.println("App uninstalled successfully: " + appPackage);
            } else {
                System.out.println("Driver is null — cannot uninstall app.");
            }
        } catch (Exception e) {
            System.out.println("Failed to uninstall app: " + appPackage);
            e.printStackTrace();
        }
    }
}