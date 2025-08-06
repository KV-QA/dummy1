package exceptionhandling;

public class handlingex {
		public static void main(String[] args) {
		System.out.println("start");
		System.out.println("1");
		System.out.println("2");
		System.out.println("3");
		try {
		System.out.println(10/0);
		}
		catch(Exception e){
			
		System.out.println("not divisible by zero z  ");
		
		}
		finally{
		System.out.println("final");
		System.out.println("4");
		System.out.println("5");
		System.out.println("end");
	}
		}
		}
		


