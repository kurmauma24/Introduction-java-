package basicprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Example {
	public static void main(String[] args) {

		// Initialize a new Chrome browser instance
		WebDriver driver = new ChromeDriver();
        WebDriver driver1 = new FirefoxDriver();
        WebDriver driver2 = new EdgeDriver();

		// Open Google
		driver.get("https://www.google.com");

		// Print the title of the page
		System.out.println("Page title is: " + driver.getTitle());
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		// Close the browser
		driver.quit();
		driver.close();
	}
}
