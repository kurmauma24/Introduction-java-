package basicprograms;

public class Stringsadmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   // string is an object , 2ways to create //string literal 
		String s ="uma"; 
		
		//new memory operator 
		String s1 = new String("Kurma");
		String s2 = new String("Kurma");
		
		String s3 = "uma kurma smiley";
		
		String[] splittedString = s3.split("kurma");
		System.out.println(splittedString[0]);
		System.out.println(splittedString[1]);
	//	System.out.println(splittedString[2]);
		System.out.println(splittedString[1].trim()); //trim for removing starting spacce
		for(int i = 0; i<s3.length(); i++)
		{
			System.out.println(s3.charAt(i));
		}
		//reverse order 
		for(int i=s3.length()-1; i>=0; i-- ) 
		{
			System.out.println(s3.charAt(i));
		}
	}

}
