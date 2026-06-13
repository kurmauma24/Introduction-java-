package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class E2E {              // working        // assertion not working date and time not used from is not working

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub


		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='BLR']")).click();
		Thread.sleep(2000);
// working xpath driver.findElement(By.xpath("//div[@id=\"glsctl00_mainContent_ddl_destinationStation1_CTNR\"] //a[@value='MAA']")).click();
		driver.findElement(By.xpath("(//a[@text='Chennai (MAA)' and contains(.,' Chennai (MAA)')])[2]")).click();
		Thread.sleep(2000);
		
	//	 Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).isSelected());	
			driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).click();
			Thread.sleep(1000);
		    System.out.println(driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).getText());
	//	Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='StudentDiscount']")).isSelected());
			Thread.sleep(1000);
			
			
			System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());

			driver.findElement(By.id("divpaxinfo")).click();
			Thread.sleep(2000L);
			System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
			for (int i = 0; i < 5; i++) {
				driver.findElement(By.id("hrefIncAdt")).click();
			}
			driver.findElement(By.id("btnclosepaxoption")).click();
			System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
	
			
			//dropdown with select tag staticdropdown variable
			WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
			
			Select dropdown = new Select(staticDropdown); // drodpwn object select tag, if we have select we can use below 
			dropdown.selectByIndex(3);  // select the 3rd index option
			System.out.println(dropdown.getFirstSelectedOption().getText());  //return the webelement 
	        dropdown.selectByVisibleText("AED");
	        System.out.println(dropdown.getFirstSelectedOption().getText());
			dropdown.selectByValue("INR");
			System.out.println(dropdown.getFirstSelectedOption().getText());

		    driver.quit();

	}
	}

