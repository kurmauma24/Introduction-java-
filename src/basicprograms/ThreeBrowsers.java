package basicprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ThreeBrowsers {
    public static void main(String[] args) {
        // Run tests on all browsers
        runTestOnChrome();
        runTestOnFirefox();
        runTestOnEdge();
    }

    public static void runTestOnChrome() {
        System.out.println("Running test on Chrome...");
        WebDriver driver = new ChromeDriver();
        performActions(driver);
    }

    public static void runTestOnFirefox() {
        System.out.println("Running test on Firefox...");
        WebDriver driver = new FirefoxDriver();
        performActions(driver);
    }

    public static void runTestOnEdge() {
        System.out.println("Running test on Edge...");
        WebDriver driver = new EdgeDriver();
        performActions(driver);
    }

    public static void performActions(WebDriver driver) {
        try {
            // Open Google
            driver.get("https://www.google.com");

            // Print the title of the page
            System.out.println("Page title is: " + driver.getTitle());
            System.out.println("Current URL: " + driver.getCurrentUrl());
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}
