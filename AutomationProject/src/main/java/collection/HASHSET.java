package collection;

import java.util.HashSet;
import java.util.Set;
//Hashset random order
// RANDOM ORDER IGNORE DUPLICATE VALUES
public class HASHSET {
	public static void main (String[]args) {
		Set<Object> bb = new HashSet<Object>();
		bb.add("keerthi");
		bb.add("kumar");
		bb.add('b');
		bb.add(32);
		bb.add(32);
		//bb.remove("kumar");
		//System.out.println(bb);
		for(Object i:bb) {
		System.out.println(i);
		
	}

}
}

