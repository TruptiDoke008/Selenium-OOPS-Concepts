package Interface;

public class Traffic implements Country, Centralise {

	public static void main(String[] args) {

		Country t = new Traffic(); // calling Country interface methods via creating object of that interface
		t.India();
		t.Paris();

		Centralise c = new Traffic();
		c.red();
		c.green();
		c.yellow();
		
	}

	@Override
	public void India() {
		System.out.println("India from Interface: Contry");

	}

	@Override
	public void Paris() {
		System.out.println("Paris from Interface: Contry");

	}

	@Override
	public void red() {
		System.out.println("Red from Interface: Centralise");
	}

	@Override
	public void green() {
		System.out.println("green from Interface: Centralise");
	}

	@Override
	public void yellow() {
		System.out.println("Yellow from Interface: Centralise");
	}

}
