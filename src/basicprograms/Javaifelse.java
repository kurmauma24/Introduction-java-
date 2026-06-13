package basicprograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Javaifelse {

	public static void main(String[] args) {

		int[] arr2 = { 1, 2, 3, 4, 8, 5, 100, 102, 156 };
		// 2,4,6,8,

		for (int i = 0; i < arr2.length; i++) {
			if (arr2[i] % 2 == 0) {
				System.out.println(arr2[i]);
				break; // exit if match at 1st
			} else {
				System.out.println(arr2[i] + "Is not multiple of 2");
			}
		}

		ArrayList<String> a = new ArrayList<String>();
		a.add("uma");
		a.add("kurma");
		a.add("java");
		a.add("selenium");
		System.out.println(a.get(2));

		for (int i = 0; i < a.size(); i++) {
			System.out.println(a.get(i));
		}

		System.out.println("*******");

		for (String val : a) {
			System.out.println(val);

		}
		//item is present in array list
		System.out.println(a.contains("selenium"));

		String[] name = {"uma", "kurma", "tester"};
		List<String> nameArrayList = Arrays.asList(name);
		System.out.println(nameArrayList.contains("tester"));

		
	}
}