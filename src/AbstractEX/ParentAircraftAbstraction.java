package AbstractEX;

public abstract class ParentAircraftAbstraction {

	/* Abstraction in programming is the process of hiding implementation details and showing only the essential features to the user.

Abstraction class is having the combination of implemented & unimplemented Methods.

A method which are not having body it called as Abstract method.
use "extends" keyword to implement Abstract class methods into the class.
can not create the object of Abstract classes as it not allows.
Private access modifier is not allowed in the Abstract classes as someone is going to use Abstract classes method. 
You can add Public and Protected as well.*/
	
	public void engine()
	{
		System.out.println("This is the Engine of the Aircraft");
		
	}
	
	public void guidelines()
	{
		System.out.println("This is the Saftey Guidelines of the Aircraft");
	}
	
	public abstract void colorOfAircraft(); //Abstract method bcz not having body.
}
