package Selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		// 1. give me the count of links on the page
		// 2. count of footer session
		// 3.
		// 4. click on each link in the coulmn and check if pages are open

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Actions a = new Actions(driver);

		// 1. give me the count of links on the page
		System.out.println(driver.findElements(By.tagName("a")).size());

		// 2. count of footer session
		WebElement footerdriver = driver.findElement(By.id("gf-BIG"));
		System.out.println(footerdriver.findElements(By.tagName("a")).size());

		WebElement columndriver = footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(columndriver.findElements(By.tagName("a")).size());

		// 4. click on each link in the coulmn and check if pages are open

		for (int i = 1; i < columndriver.findElements(By.tagName("a")).size(); i++) {

			String clickonlinkTab = Keys.chord(Keys.CONTROL, Keys.ENTER);
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
			Thread.sleep(5000L); // 5 sec
		}
		
		// open the all tabs grad the title from the page
		Set<String> abc = driver.getWindowHandles();
		Iterator<String> it = abc.iterator();

		while (it.hasNext()) // hasNext() method checks if there are more window handles (browser windows or
								// tabs) to iterate through.
		{
			driver.switchTo().window(it.next()); // it.next() retrieves the next window handle (a unique identifier for
													// each open window or tab).
			System.out.println(driver.getTitle());
		}

	}

}
