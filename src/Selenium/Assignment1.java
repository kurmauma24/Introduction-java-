package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElement(By.xpath("//input[@id=\"checkBoxOption1\"]")).isSelected());
		driver.findElement(By.xpath("//input[@id=\'checkBoxOption1\']")).click();
		System.out.println(driver.findElement(By.xpath("//input[@id=\"checkBoxOption1\"]")).isSelected());
		driver.findElement(By.xpath("//input[@id=\'checkBoxOption2\']")).click();
		System.out.println(driver.findElement(By.xpath("//input[@id=\'checkBoxOption2\']")).isSelected());
		driver.findElement(By.xpath("//input[@id=\'checkBoxOption3\']")).click();
		System.out.println(driver.findElement(By.xpath("//input[@id=\'checkBoxOption3\']")).isSelected());
		
		//count the number of checkboxs
		
		System.out.println(driver.findElements(By.cssSelector("input[value='checkbox']")).size());
//		driver.findElements(By.cssSelector("input[value='checkbox']")).size();

		driver.quit();
	}

}
