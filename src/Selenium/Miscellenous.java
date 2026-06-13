package Selenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Miscellenous {

	public static void main(String[] args) throws IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		// driver.manage().deleteCookieNamed("sessionkey"); //delete particular

		// convert webdriver object to screenshot obejct

		driver.get("https:/google.com/");

		// FileUtils java  casting driver object to takes screenshot, getScreenshotAs - method visible only when driver 

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File("F://Screenshotssss//ex.png"));
		
	/*	 working   // Specify the folder path where the screenshot will be saved
        String folderPath = "F://Screenshots//";
        String fileName = "example.png";
 
        // Save the screenshot in the specified folder
        File dest = new File(folderPath + fileName);
        FileUtils.copyFile(src, dest); */
	}


}
