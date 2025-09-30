package SuperNThis;

public class ThisKey extends SuperKey{

	int a = 10; 
 
	public ThisKey()
	{
		super(); //Call SuperKey constructor.
		System.out.println("This is a Constructor from ParentKey class");
	}
	public void getData()
	{
		super.getData(); //call same name method from SuperKey class.
		System.out.println("From 'ThisKey' class: " + this.a); //This will print ThisKey class variable.
		System.out.println("From 'SuperKey' class: " + super.a); //This will print SuperKey class variable
	}
	/*this is the same name variable in SuperKey class as well.
	 * When same name variable or method are present in the class and when you call method or variable in the child class
	 * child class give the first preference to child class variable only.
	 * To call the Parent variable use "super" keyword.
	 * "this" keyword is use to call same class method or variables.
	 * */
	
	public static void main(String[] args) {
		ThisKey data = new ThisKey();
		data.getData();
		
	}

}
