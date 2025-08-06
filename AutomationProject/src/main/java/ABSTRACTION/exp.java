package ABSTRACTION;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class exp{

	public static void main(String[] args) {
		String s="Keeerthi";
		Map<Character,Integer> map = new LinkedHashMap<Character, Integer>();


		for(char c: s.toCharArray()){

		if(map.containsKey(c)){
		map.put(c, map.get(c)+1);
		}

		else{
		map.put(c,1);

		}
		}

		for(Map.Entry<Character,Integer> entry :map.entrySet()){	
		System.out.println(entry.getKey() + "-->XXX" + entry.getValue());
		
		}

	}
}
