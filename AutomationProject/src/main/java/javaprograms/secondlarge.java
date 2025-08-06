package javaprograms;
public class secondlarge{
	public static void main (String[]args) {
		
		int[]arr= {23,24,43,42,56,67,};
		 int max1 = 0;
		 int max2 = 0;
		 
		 for (int num:arr){
			 if(num > max1) {
				 max2 = max1 ;
				 max1 = num ; 
			 }
			 else if (num > max2) {
				 max2 = num ;
			 }
		 }
			 System.out.println(" first large number "+max1);
			 System.out.println(" second large number "+max2);
		 }
}
 
