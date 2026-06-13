package Selenium;

import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Streamexample {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

		// 1. click on column
		driver.findElement(By.xpath("//tr/th[1]")).click();

		// capture all webelements into list
		List<WebElement> elementList = driver.findElements(By.xpath("//tr/td[1]"));

		// capture text of all webelements into new(original) list
		List<String> originalList = elementList.stream().map(s -> s.getText()).collect(Collectors.toList());

		// sort on the original list of step 3-> sorted list
		List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());

		// compare original list vs sorted list
		assertTrue(originalList.equals(sortedList));
		System.out.println(originalList);
		
		//scan the name column with getText->Beans->print the price
		List<String> price = elementList.stream().filter(s->s.getText().contains("Beans")).map(s->getPriceVeggie(s)).collect(Collectors.toList());
		price.forEach(a->System.out.println(a));
		
		//scan the name column with getText->rice->print the price

		List<String> priceofrice;
		do
		{
		List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
		priceofrice = rows.stream().filter(s -> s.getText().contains("Rice"))
		.map(s -> getPriceVeggie(s)).collect(Collectors.toList());
		priceofrice.forEach(a -> System.out.println(a));
		if(priceofrice.size()<1)
		{
		driver.findElement(By.cssSelector("[aria-label='Next']")).click();
		}
		}while(priceofrice.size()<1);
		
		
	}

	private static String getPriceVeggie(WebElement s) {
		
	String pricevalue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
	return pricevalue;
	 
	}

}
