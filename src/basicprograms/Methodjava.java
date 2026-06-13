package basicprograms;

public class Methodjava {

	public static void main(String[] args) {
		
		//why method , method should not create in main block, this main reserved for execution
		Methodjava d = new Methodjava();
		d.getData();
	    String name = d.getData();
	    System.out.println(name);
	    Methodjava2 d1 = new Methodjava2(); //creating object
	    d1.getUserData();
	    getData2();
	    
	    
	}

	public String getData() //used public as a access modifier, getData method can access by other class also
	{   //void, method retruns integer int, method didnt returning anything,so using void 
	
		System.out.println("hello world"); //to access methods 1st create object of that, using object access the method 
	    return "uma";
		
	}
	
	public static String getData2() // can access without creating object, method is static
	{     //static will move ur method to class level 
	 
		System.out.println("hi world"); //to access methods 1st create object of that, using object access the method 
	    return "uma";
	}
	
	
	
	
}
