package basicprograms;

import java.lang.reflect.Array;

public class Javabasics {

	public static void main(String[] args) {

		int mynum = 5;
		String website = "https://www.google.com/";
		char letter = 'S';
		double dec = 0.1;
		boolean myCrad = true;

		System.out.println(mynum + " is the value storted in mynum");
		System.out.println(website);
		// Arrays
		int[] arr = new int[5];
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 4;
		arr[4] = 5;

		int[] arr2 = { 1, 2, 3, 4, 5, 100, 102, 156 };

//		for (int i = 0; i < arr.length; i++) {
//			System.out.println(arr[i]);
//		}
//		
		for(int i = 0; i<arr2.length; i++) {
			System.out.println(arr2[i]);
			
		}
		String[] name = {"uma", "kurma", "tester"};
	
		for(int i = 0; i<name.length; i++) {
			System.out.println(name[i]);
		}
		
		for(String s : name)
		{
			System.out.println(s);
		}

	}
}
