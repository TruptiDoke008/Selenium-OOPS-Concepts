package Inheritacnce;

public class ChildClass extends ParentClass{

	public static void main(String[] args) {
		ChildClass c = new ChildClass();
		c.engine();
		c.gear();
		
		c.breaks(); //Method overrinding: Over ride Parent method
		
	}
	
	public void breaks()  //Method overrinding
	{
		System.out.println("Breaks from Child class");
	}

	public void color()
	{
		System.out.println("Color from Child class");
	}
}
