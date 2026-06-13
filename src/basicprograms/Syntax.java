package basicprograms;

import java.util.List;

import org.openqa.selenium.WebElement;

public class Syntax {

	
	// Example of findElement
	WebElement singleButton = driver.findElement(By.id("submit-button"));

	// Example of findElements
	List<WebElement> allButtons = driver.findElements(By.tagName("button"));
	
	WebElement element = driver.findElement(By.id("elementId"));

	WebElement element = driver.findElement(By.name("elementName"));

	WebElement element = driver.findElement(By.className("className"));

	WebElement element = driver.findElement(By.tagName("button"));

	WebElement element = driver.findElement(By.linkText("Click Here"));

	WebElement element = driver.findElement(By.partialLinkText("Click"));

	WebElement element = driver.findElement(By.cssSelector(".className"));
	WebElement element = driver.findElement(By.cssSelector("input[type='text']"));

	WebElement element = driver.findElement(By.xpath("//button[@id='submit']"));
	WebElement element = driver.findElement(By.xpath("//div[contains(text(), 'Welcome')]"));

	WebElement element = driver.findElement(MobileBy.AccessibilityId("accessibilityId"));
	
	Example (Explicit Wait with WebDriverWait):
	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dynamic-element")))
				
	Example (Implicit Wait):

				
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));  // Set a global 15-second wait

		driver.switchTo().window(windowHandle) method.
		
		
		


}
