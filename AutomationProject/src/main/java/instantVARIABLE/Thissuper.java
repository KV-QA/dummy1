 package instantVARIABLE;

public class Thissuper extends k {
	int age =20;
	int id;
	String name ;
	public void keerthi() {
		int age=18;
		System.out.println(this.age);
		System.out.println(super.age);
		System.out.println(age);
		
	}
	public static void main (String[]args) {
		Thissuper kv=new Thissuper();
		kv.keerthi();
	}
}

class k{
	int age= 24;
	
}

