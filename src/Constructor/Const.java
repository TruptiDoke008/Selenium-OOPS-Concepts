package Constructor;

public class Const {
	// Constructor: executes block of code whenever an object is created.
	//Constructor not return any value.
	//Name always is class name.
	
	public Const()  //Constructor
	{
		System.out.println("Im the constructor");
	}
	
	//Parameterize Constructor
	public Const(int a , int b)  //Constructor
	{
		System.out.println("Im the Parameterize constructor: " + a + " " + b);
	}
	
	
	public void getData() 
	{
		System.out.println("Im the Method");
	}
	
	public static void main(String[] args) 
	{
		Const c = new Const(); //Constructor will execute bcz when object is created const automatically get's called.
		Const cd = new Const(4,5);
	}

}
