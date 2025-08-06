package POLYMORPHISM;


public class methodoverride1 extends methodoverride {
	public  void addition() {
		int a=50;
		int b=50;
		System.out.println(a+b);
		
	}
	public  void cartoon() {
		System.out.println("ben10");
		
	}
public static void main(String[]args) {
	
	methodoverride obj = new methodoverride();
	 
	methodoverride1 obj1 = new methodoverride1();
	
	obj1.addition();
	obj1.cartoon();
	obj.addition();
	
	
}	
}
