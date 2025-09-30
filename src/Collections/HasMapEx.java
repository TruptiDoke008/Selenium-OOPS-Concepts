package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HasMapEx {

	public static void main(String[] args) {
		
/*Stores data as key → value.
Keys must be unique, values can be duplicated.*/	

		HashMap<Integer, String> hm = new HashMap<Integer, String>(); 
		//Integer is a key & String is a value.
		
		hm.put(0, "India");
		hm.put(1, "China");
		hm.put(2, "Austrellia");
		hm.put(3, "Paris");
		hm.put(4, "Paris");
		
		System.out.println(hm); //print the values
		
		//Now I want to iterate in each and every value and separate the key and values.
		
		Set s = hm.entrySet(); 
		//Convert HashMap to set bcz hasmap not allowed iteration. You first need to convert to set.
		/*HashMap does not support direct iteration (like a list).
		 * But entrySet() converts it into a Set of Map.Entry objects.*/
		
		Iterator it = s.iterator();
		
		while(it.hasNext())
		{
			Map.Entry mp=(Map.Entry)it.next(); 
			//Convert set into the mapentry
			/*entrySet() returns a Set of Map.Entry objects.
			 * Each Map.Entry represents one key-value pair from the HashMap.
			 * Map.Entry is a nested interface inside Map.
			 * It defines methods:
			 * getKey() → returns key
			 * getValue() → returns value */
			System.out.println("Key's: "+ mp.getKey()); 
			System.out.println("Value's: " + mp.getValue()); 
			
		}
	}

}
