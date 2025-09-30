package Arrays;

public class MinNMaxValueFromArray {

	public static void main(String[] args) {
		
		//2D Arrays
				int[][] a = new int[2][2];
				a[0][0]=1;
				a[0][1]=2;
				a[1][0]=15;
				a[1][1]=10;
				
				int max = a[0][0];
				for(int m=0; m<2; m++)
				{
					for(int n=0; n<2; n++)
					{
						if(a[m][n]>max)
						{
							max = a[m][n];
						}
					}
				}
				System.out.println("Max values from 2D Array: " + max);
			
				//Min value
				int min = a[0][0];
				for(int i=0; i<2; i++)
				{
					for(int j=0; j<=i; j++)
					{
						if(a[i][j]<min)
						{
							min=a[i][j];
						}
						
					}
				}
				System.out.println("Min value from 2D array: " + min);

	}

}
