package collection;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

public class TreeMAP {
	public static void main(String[] args) {
		Map<Integer, String> ex = new TreeMap<Integer, String>();
		ex.put(10, "Java");
		ex.put(20, "Java");
		ex.put(30, "sql");
		ex.put(40, "hk");
		ex.put(50, null);
		ex.put(60, "fire");
		//System.out.println(ex);
		
		//TO GET ONLY KEY 
		//System.out.println(ex.keySet());
		
		//TO GET ONLY VALUE
		//System.out.println(ex.values());
		
		// TO GET A PARTICULAR Value
		//System.out.println(ex.get(5));
		
		// CHANGEING MAP TO SET 
		 //GET ITERATE ORDER
		Set<Entry<Integer,String>> s= ex.entrySet();	
		for(Entry<Integer,String> i:s)
		{
		System.out.println(i);
	
		//to get iterate VALUE
		System.out.println(i.getValue());
	
		
		// TO GET ITERATE VALUE
		//System.out.println(i.getKey());
		
		}		}
}



