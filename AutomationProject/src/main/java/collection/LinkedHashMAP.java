package collection;

import java.util.*;
import java.util.Map.*;

 class LinkedHashMAP {
	public static void main (String[]args) {
		 Map<String,Integer> arr = new HashMap<String,Integer>();

		 arr.put("yes",1);
		 arr.put("no",2);

		 Set<Entry<String,Integer>> gh = arr.entrySet();

		 for(Entry<String,Integer> sh:gh){
		 System.out.println(sh);
		 System.out.println(sh.getValue());
		 }

	}}

