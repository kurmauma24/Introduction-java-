package Selenium;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class SSLCheck {
	
	public static void main(String[] args) {
	
	ChromeOptions options = new ChromeOptions();  // ChromeOptions class
	Proxy proxy = new Proxy();  // proxy from java class
	proxy.setHttpProxy("ipaddeeess:4444"); // iparess from IT team
	options.setCapability("proxy", proxy);
	options.setAcceptInsecureCerts(true);
	
	/*FirefoxOptions options1 =new FirefoxOptions();
	EdgeOptions options2 =new EdgeOptions();
	options1.setAcceptInsecureCerts(true);
	options2.setAcceptInsecureCerts(true);
	WebDriver driver1 = new EdgeDriver(options2);
    WebDriver driver = new FirefoxDriver(options1);
    driver1.get("https://expired.badssl.com/");
	System.out.println(driver1.getTitle());
	driver2.get("https://expired.badssl.com/");
	System.out.println(driver2.getTitle()); */
	
	WebDriver driver  = new ChromeDriver(options);

	driver.manage().window().maximize();
	driver.get("https://expired.badssl.com/");
	System.out.println(driver.getTitle());

}
}


