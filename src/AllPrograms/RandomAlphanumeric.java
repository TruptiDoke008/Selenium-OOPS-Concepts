package AllPrograms;

import java.util.Random;

public class RandomAlphanumeric {

	public static void main(String[] args) {
		int requiredlen = 10;
		String alpha= "1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String reqString = "";
		
		Random ran = new Random();
		
		for(int i = 0; i<requiredlen; i++)
		{
			int index = ran.nextInt(alpha.length());
			reqString = reqString+alpha.charAt(index);
		}

		System.out.println("This is 10 alphanumeric random value: " + reqString.toString());
		

	}

}
