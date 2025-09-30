package AbstractEX;

public class ChildAircraftAbstraction extends ParentAircraftAbstraction{

	public static void main(String[] args) {
		
		ChildAircraftAbstraction Air = new ChildAircraftAbstraction();
		Air.engine();
		Air.guidelines();
		Air.colorOfAircraft();
		
		//ParentAircraftAbstraction P = new ParentAircraftAbstraction(); 
		//can not create the object of Abstract classes as it not allows.
	}

	@Override
	public void colorOfAircraft() 
	{
		System.out.println("This is the Color: White of Aircraft");
	}
}
