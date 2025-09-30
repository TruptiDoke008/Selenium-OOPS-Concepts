package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapEX {

	public static void main(String[] args) {
		
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(9, "Ash");
		hm.put(0, "Trupti");
		hm.put(4, "Sensei");
		
		System.out.println(hm);
		
	 	Set s =  hm.entrySet();
	 	
	 	Iterator it = s.iterator();
	 	
	 	while(it.hasNext())
	 	{
	 		Map.Entry mp=(Map.Entry)it.next(); 
	 		System.out.println(mp.getKey());
	 		System.out.println(mp.getValue());

	 	}

	}

}
