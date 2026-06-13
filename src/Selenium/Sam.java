package Selenium;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Sam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		
		WebDriver driver = new ChromeDriver();
		//implicity wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		String[] itemsNeeded = {"Cucumber", "Brocolli", "Carrot" };
		Thread(3000);
		addItems(driver,itemsNeeded); // calling addItems method withput creating object 
       //additems is an utilities , developedwhere accepts the array of inputs
	   driver.findElement(By.xpath("//img[@alt='Cart']")).click();
	   driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
	   driver.findElement(By.cssSelector("input.promocode")).sendKeys("rahulshettyacademy");
	   driver.findElement(By.cssSelector("button.promoBtn")).click();
	   //explicit wait target specific element
	   WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(10));
	   w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Code applied ..!')]")));
	   
	   
	   System.out.println(driver.findElement(By.xpath("//span[contains(text(),'Code applied ..!')]")).getText());
       driver.findElement(By.xpath("//button[text()='Place Order']")).click(); 
       driver.findElement(By.xpath("//option[contains(text(),'India')]")).click();
       driver.findElement(By.xpath("//input[@type=\'checkbox\']")).click();   
       driver.findElement(By.xpath("//button[contains(text(),'Proceed')]")).click();
		}
	private static void Thread(int i) {
		// TODO Auto-generated method stub
		
	} 


public static void addItems(WebDriver driver, String[] itemsNeeded)
{ 
	int j =0;
List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name")); //findelements return type webeleemnt 
for( int i=0; i<products.size(); i++)
{
	String[] name = products.get(i).getText().split("-");     // name stored in variabe 
	String formatttedName = name[0].trim();
	
	//format it to get actual veggi name
	//check wheter name u extracted is preent in array or not
	//covert array into array list for easy search
	
	List itemsNeededList = Arrays.asList(itemsNeeded);
	
	if(itemsNeededList.contains(formatttedName))
	{
		j++;
		//click om add to cart
	driver.findElements(By.xpath("//div[@class = 'product-action']")).get(i).click();

	if(j==3)
		break;
	}
	
	/*if(name.contains("Cucumber"))
	{
		//click om add to cart
	driver.findElements(By.xpath("//button[text() = 'ADD TO CART']")).get(i).click();
    break;
	} */
}
}
}

