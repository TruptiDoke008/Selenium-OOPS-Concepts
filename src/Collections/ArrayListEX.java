package Collections;

import java.util.ArrayList;

public class ArrayListEX {

	public static void main(String[] args) {
		
		/*Arraylist  LinkedList implements interface 
		 * Accept duplicate values
		 *Element store in sequential order
		 *If there is no value it will print empty list
		  */
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("apple");
		a.add("banana");
		a.add("cherry");
		a.add("mango");
		a.add("apple");
		System.out.println(a);
		
		a.remove(0); //Remove apple from list
		System.out.println("List after  the first occurrence of 'apple': " + a); 
		
		System.out.println("'orange' is not found, " + a.contains("orange")); //check orange is present or not
		System.out.println("Size of ArrayList: " + a.size()); //Size of list
		
	
		for(int i=0; i<a.size(); i++)
		{
			
			System.out.println("Index: " + i + " Value: " + a.get(i));
			/* Print the size of the ArrayList.
			 * Use a loop to iterate through the ArrayList and print the index and value of each element.*/
		}

		
	}

}
