package AllPrograms;

public class ReverseString {

	public static void main(String[] args) {

		 String str = "Trupti";

	        // Method 1: Using for loop
	        for (int i = str.length() - 1; i >= 0; i--) {
	            System.out.print(str.charAt(i)); //Returns the character at position i in the string str.
	        }

	        // Method 2: Using StringBuilder (short & efficient)
	        System.out.println("\nReversed (StringBuilder): " + new StringBuilder(str).reverse());
	}

}
