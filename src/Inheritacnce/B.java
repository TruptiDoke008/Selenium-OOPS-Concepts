package Inheritacnce;

public class B extends A{

	static int i= 20; 


	public static void main(String[] args) {
		
		A a = new B();
		System.out.println(i);
		//Here, i is referenced without an object → it directly refers to the class B (because we are inside class B).
		//✅ So this prints 20.
		
		B b = new B();
		System.out.println(i);
		//Same situation → still inside class B, so it again refers to B.i.
		//✅ So this prints 20.
		
	}

}