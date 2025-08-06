
package excersicePractice;

public class constructor {
	public constructor(String a, String b) {
		System.out.println(a+b);
	}
	public constructor(String name) {
		System.out.println("keerthi");
	}
	public constructor (){
		System.out.println('b');
	}
	public constructor(char name) {
		System.out.println('k');
	}
	public constructor(int a,int b,int c) {
		System.out.println(a+b+c);
	}
	
	public static void main (String[]args) {
		constructor kv=new constructor("KEERTHI","VASAN");
		constructor kv2=new constructor("kumar");
		constructor kv3= new constructor();
		constructor kv4= new constructor('k');
		constructor kv5=new constructor(23,244,2454);
		
	}
	}
	
	
	