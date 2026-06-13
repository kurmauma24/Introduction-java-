package basicprograms;

public class PS2 extends PS3 {
	
	// reuseable method increment
	int a;   // class variable  
	// below one s constructor
	
	
	public PS2(int a)// instance variable    
	{
		super(a);  // It allows access to the parent class's methods, constructors, and member variables.  parent class constructor is invoked
		this.a =a ;  // this. is a keyword, refres to current  class variable  
	// refers to the current object of the class.
	}

	// default constructor
	public int increment()
	{
		a  = a+1;
		return a;
	}
	
	public int decrement()
	{
		a  = a-1;
		return a;
	}

}
