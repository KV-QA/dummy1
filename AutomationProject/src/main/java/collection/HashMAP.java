package collection;

import java.util.HashMap;
import java.util.Map;

//It is a random order(based on key)
public class HashMAP {
		public static void main(String[] args) {
		Map<Integer, String> ex = new HashMap<Integer, String>();
		ex.put(10, "Java");
		ex.put(20, "Java");
		ex.put(30, "sql");
		ex.put(40, ".net");
		ex.put(50, "sales");
		ex.put(50, "fire");
		System.out.println(ex);
		}
		}
