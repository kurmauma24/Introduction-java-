package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Actiondemo {
	
	public static void main(String[] args) {
   
		WebDriver driver = new ChromeDriver();  //webdriver interface, 
		//t provides methods to interact with web pages, chromedriver class,controls the Google Chrome browser.
		//new -  new Chrome browser window for automation.
		//The driver variable is declared as a WebDriver type
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Actions a = new Actions(driver);
		WebElement move = driver.findElement(By.cssSelector("a[id=\"nav-link-accountList\"]"));
		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().perform();
		//moves to specific elements
		a.moveToElement(move).contextClick().build().perform();
	}

}
