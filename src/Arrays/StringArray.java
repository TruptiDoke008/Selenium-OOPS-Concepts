package Arrays;

public class StringArray {

	public static void main(String[] args) {
		
		String[][] string = {{"Trupti","Doke"},{"Sagar","Doke"}};
		
		//Print string all values
		for(int i=0; i<string.length; i++)
		{
			for(int j=0; j<string[i].length; j++)
			{
				System.out.println(string[i][j]);
			}
		}
		
	}

}
