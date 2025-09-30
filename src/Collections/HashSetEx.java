package Collections;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetEx {

	public static void main(String[] args) {
		
		/*Hashset treeset, LinkedHashset implements interface 
		 * Do not accept duplicate values
		 * No guarantee Element not store in sequential order
		 * */

//		Set<Integer> numbers = new HashSet<>();
		
		HashSet<String> hs = new HashSet<String>();
		hs.add("UK");
		hs.add("India");
		hs.add("London");
		hs.add("Paris");
		hs.add("Mumbai");
		
		System.out.println(hs.size());
		System.out.println(hs); //Print all values
		
		Iterator<String> it = hs.iterator();
		
		while(it.hasNext()) //hasnext use when next place is present
		{
			System.out.println(it.next());
		}
		
	}

}
