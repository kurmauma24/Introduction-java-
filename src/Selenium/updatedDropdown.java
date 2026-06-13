package Selenium;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//TestNG is one of the testing framework
public class updatedDropdown {                           // assertion not working date and time not used from is not working

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		// driver.get("https://www.spicejet.com/")
		
	//  Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).isSelected());
		//System.out.println(driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).isSelected());		
		driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).click();
		Thread.sleep(1000);
	    System.out.println(driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).getText());
		//System.out.println(driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).isSelected());
//	Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).isSelected());
		Thread.sleep(1000);

		// count the number of checkboxs

		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());

		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000L);
		// driver.findElement(By.id("hrefIncAdt")).click(); //2 adults
		/*
		 * int i=1; while(i<5) { driver.findElement(By.id("hrefIncAdt")).click(); i++; }
		*/
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		for (int i = 0; i < 5; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.id("btnclosepaxoption")).click();

		// Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5
		// Adult");

		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		driver.quit();     
	}
}
