package Selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandles {

	public static void main(String[] args) {
	

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
	//	String[] name = {"Please email us at mentor@rahulshettyacademy.com with below template to receive response"};
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.xpath("(//a[@class=\"blinkingText\"])[1]")).click();
		
		Set<String> windows = driver.getWindowHandles();  //parent id and child id 
		Iterator<String> it = windows.iterator();
		String parentId = it.next();  // grad the parent index 0 
		String childId = it.next();  // grad the child index 0 
		driver.switchTo().window(childId); 
		System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
		driver.findElement(By.cssSelector(".im-para.red")).getText();	
		String emailId = driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
		driver.switchTo().window(parentId); 
		driver.findElement(By.id("username")).sendKeys(emailId);
	
	}

}

