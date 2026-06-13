package Selenium;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Streamfilter {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.id("search-field")).sendKeys("Rice");
		List<WebElement> veggies = driver.findElements(By.xpath("//tr/td[1]"));
		
	    List<WebElement> filteredList = veggies.stream()
	    	    .filter(veggie -> veggie.getText().contains("Rice")) 
	    	    .collect(Collectors.toList());                     

	    	filteredList.forEach(veggie -> System.out.println(veggie.getText()));

	    Assert.assertEquals(veggies.size(),filteredList.size());
	    
	    
	}
	
}