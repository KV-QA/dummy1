package javaprograms;

public class reverseString {
	
	public static void main (String[]args) {
		
		String name = "nasav ihtreek";
		String Reversed = "";


		for ( int i = name.length()-1;i>=0;i--){
		    Reversed+=name.charAt(i);
		}

		System.out.println("Reversed =" +Reversed);
		}}
