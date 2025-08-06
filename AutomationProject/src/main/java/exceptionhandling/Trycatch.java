package exceptionhandling;

public class Trycatch {
	public static void main(String[]args) {
		System.out.println("50");	
		
		try {
			String s=null;
			System.out.println(s.length());
		System.out.println(s );
		}
		catch(Exception e) {
			System.out.println("NOT APROBLEM");
		}
		finally {
			System.out.println("allokay");
			
		}
	
	}}
		
