package ABSTRACTION;


public class Abstraction1 extends Abstarction{
	public void saving() {
		System.out.println("SAVINGS REGULAR");
		
	}

	public void current() {
		System.out.println("CURRENT");
		
	}
	public void salary() {
		System.out.println("salary");
		
	}
	 public void joint() {
		System.out.println("JOINT ACCOUNT");
		
	}
	public static void main (String[]args) {
		Abstraction1 kv=new Abstraction1();
		kv.branchDetails();
		kv.salary();
		kv.current();
		kv.atmpin();
		
		
	
		
	}

}
