package Arrays;

public class ArrayP {

	public static void main(String[] args) {

		//Single array
		int[] numbers = new int[3]; 
		//3 means you want three numbers to store in array.
		//index always starts from 0
		numbers[0]=1;
		numbers[1]=10;
		numbers[2]=15;
		
		//To print single value
		System.out.println("Single value: " + numbers[1]);
		
		//To print all values
		System.out.print("All values: ");
		for(int i=0; i<numbers.length;i++)
		{
			System.out.println(numbers[i]);
		}
		
		//2D Arrays
		int[][] a = new int[2][2];
		a[0][0]=1;
		a[0][1]=2;
		a[1][0]=9;
		a[1][1]=10;
		
		System.out.print("All values from 2D Array a : ");
		for(int m=0; m<a.length; m++)
		{
			for(int n=0; n<a[m].length; n++)
			{
				System.out.println(a[m][n]);
			}
		}
		
		int[][] b = {{4,5},{6,7}};
		

		System.out.println("All values from 2D Array b: ");
		for(int x=0; x<b.length; x++)
		{
			for(int y=0; y<a[x].length; y++)
			{
				System.out.println(b[x][y]);
			}
		}
		
		
		
	}

}
