package Selenium;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Broke {                     // assert not working 

	public static void main(String[] args) throws MalformedURLException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		// broken URL, java methods call URL and gets u the status code
		// java methods will call urls and gets you the status code
		// if status code >400 the that url is not working> link whoch tied to url is
		// broken
		
		List<WebElement> links = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		SoftAssert a = new SoftAssert();
		
		
		for(WebElement link : links) 
		{
			
			String url = link.getAttribute("href"); // soapui 200
			HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect(); // call to url anad responce
			int respCode = conn.getResponseCode();
			System.out.println(respCode);
			a.assertTrue(respCode>400, "The link with text" + link.getText() +"is broken with code" + respCode);
//
//			if(respCode>400)
//			{
//				System.out.println("The link with text" + link.getText() +"is broken with code" + respCode);
//				Assert.assertTrue(false);
//			}
		}
		a.assertAll();

	/*	String url = driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href"); // soapui 200
		// method openconnection, come from url class in java which exposes open
		// connection method
		// to call any method usinf object off that class
		// to call open connection method, present i URL Class // return type is
		// HttpURLConnection

		HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
		conn.setRequestMethod("HEAD");
		conn.connect(); // call to url anad responce
		int respCode = conn.getResponseCode();
		System.out.println(respCode);   */

		
	}

}
