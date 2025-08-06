
package collection;

//Treeset ascending order
import java.util.Set;
import java.util.TreeSet;

// ASCENDING ORDER
public class TREESET {
		public static void main (String[]args) {
			Set<Integer> dd=new TreeSet<Integer>();
			dd.add(1);
			dd.add(3);
			dd.add(7);
			dd.add(8);
			dd.add(2);
			dd.add(4);
			dd.remove(2);
			//System.out.println(dd);
			
			//ENCHANCED FOR LOOP
			for(int i:dd){
				System.out.println(i);
		}
		}	
}
