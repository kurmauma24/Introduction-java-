package basicprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {
	
	
  public static void main(String[] args) throws InterruptedException {
	
	  WebDriver driver = new ChromeDriver();
	  
	 driver.get("https://chatgpt.com/");
	 Thread.sleep(2000);
	  // Print the title of page
     System.out.println("Page title is: " + driver.getTitle());
	 driver.close();
	  
}
}
