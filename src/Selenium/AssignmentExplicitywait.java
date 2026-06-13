package Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignmentExplicitywait {

	public static void main(String[] args) { 

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("learning");
		driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
		driver.findElement(By.xpath("//button[@id='okayBtn']")).click();
		driver.findElement(By.xpath("//button[contains(text(),'Okay')]")).click();
		driver.findElement(By.xpath("//option[@value='consult']")).click();
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@id='signInBtn']")).click();

		/*
		 * driver.findElement(By.xpath("(//button[@class='btn btn-info'])[1]")).click();
		 * driver.findElement(By.xpath("(//button[@class='btn btn-info'])[2]")).click();
		 * driver.findElement(By.xpath("(//button[@class='btn btn-info'])[3]")).click();
		 * driver.findElement(By.xpath("(//button[@class='btn btn-info'])[4]")).click();
		 */

		List<WebElement> products = driver.findElements(By.xpath("//button[@class='btn btn-info']"));
		for (int i = 0; i < products.size(); i++) {
			products.get(i).click();
		}
		

		driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();

	}

}
