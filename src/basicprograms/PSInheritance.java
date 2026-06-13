package basicprograms;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class PSInheritance {
 
	// u can acquire the properties of parent class
//	methods, variables 
		
		// method
		public void doThis() 
		{
			System.out.println("i am from parent");
		
	}
		
		@BeforeMethod
		public void beforeRun() 
		{
			System.out.println("run me 1sts");
		}
		
		@AfterMethod
		public void afterRun() 
		{
			System.out.println("run me laststs");
		}
		
		

}
