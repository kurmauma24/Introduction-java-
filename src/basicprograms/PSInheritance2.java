package basicprograms;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PSInheritance2 extends PSInheritance{
 
	// u can acquire the properties of parent class
//	methods, variables 

	@Test
	public void testRun()
	{
		//PSInheritance ps = new PSInheritance();  // obejct creatio
		//ps.doThis();
		// below object creation
		PS2 ps2 = new PS2(3);   // parameterized constructor
		int a =3;
		doThis();
		System.out.println(ps2.increment());
		System.out.println(ps2.decrement());
	//	PS3 ps3 = new PS3(3); instead of this use super keyword by constructing parent class
		System.out.println(ps2.multiplyThree());
	}

	// reuseable methods call them by creating objects sending the data 
	// thar reusable methds needed a single 

}
