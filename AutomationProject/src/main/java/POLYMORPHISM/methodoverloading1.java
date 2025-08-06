package POLYMORPHISM;

public class methodoverloading1 {
	public void methodoverloading1  (String name,char c) {
		System.out.println("apple");
	}
		public void methodoverloading1  (String name, int number) {
			System.out.println("fruit");
		}
			public void methodoverloading1  (char d) {
				System.out.println('k');
			}
			
		public static void main(String[]args) {
			methodoverloading1  obj=new methodoverloading1 ();
			obj.methodoverloading1 ("keerthi",'B');
			obj.methodoverloading1 ("kk",23);
			obj.methodoverloading1 ('B');
		}
	}


