package collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

//LIST
//It is all insertion order
//It allows duplicate value
//It is index based

public class ArrayListt {
		public static void main(String[] args) {
		List<Object> ex=new ArrayList<Object>();
		ex.add(10);
		ex.add(10000000000000000l);
		ex.add(10.12);
		ex.add("Hai");
		ex.set(2,100);
		ex.add(true);
		System.out.println(ex);
		
		// TO GET SIZE
       int i=ex.size();{
       System.out.println(i);
       
       //TO GET PARTICULAR VALUE
  
    	   System.out.println(ex.get(3));
    	   
    	   // FOR ENCHANCE FOR LOOP
    	   
    	   for(Object k:ex){
    		   System.out.println(k);
    	   }
       }
		}}
		


