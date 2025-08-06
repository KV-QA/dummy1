package POLYMORPHISM;

public class methodoverloading {
	private void methodoverloading (String name , int age) {
        System.out.println("done");
}
 
  public void methodoverloading(String name) {
		
	   System.out.println("ok");   
	}
  
  private void methodoverloading (int age) {
      System.out.println("id");
}

  public static void main(String[] args) {
	  
	 
	  methodoverloading obj = new methodoverloading();
	  
	 obj.methodoverloading("srm",21);
	 obj.methodoverloading(22);
	 obj.methodoverloading("kk");
	 obj.methodoverloading("bubu");
  }

}
