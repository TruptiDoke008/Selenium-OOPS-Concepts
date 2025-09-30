package MethodOverloadingandRiding;

public class FunctionOveloading {

	public static void main(String[] args) {

		//When class have same name of multiple methods but diff arguments or argument data type is diff then it's called as Function Overloading
		FunctionOveloading functions =  new FunctionOveloading();
		functions.getData(9);
		functions.getData(5, 4);
		functions.getData("Trupti");
		
	}
	
	public void getData(int a)
	{
		System.out.println(a);
	}
	
	public void getData(int a, int b)
	{
		System.out.println(a + b);
	}

	public void getData(String i) //Argument data type is diff
	{
		System.out.println(i);
	}
}
