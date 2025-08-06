package excersicePractice;

import java.util.Scanner;

public class scanner {
	
 public static void main(String[] args) {
	
	 Scanner obj = new Scanner(System.in);
	 System.out.println("Whats your name??");
	 String hk =obj.nextLine();
	 System.out.println(hk);
	 
	 System.out.println("Whats your age??");
	 int lk = obj.nextInt();
	 System.out.println(lk);
 
	 System.out.println("my name is :" +hk +      " my age is :"+lk);
    
	 
 }
}

