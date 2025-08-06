package excersicePractice;

public class inheritanceSample extends inheritance {
public void car() {
	System.out.println("Rolls");
}
public void truck() {
	System.out.println("benz");
}
public void cycle() {
	System.out.println("champ");
}
	public static void main (String[]args) {
		inheritanceSample obj = new inheritanceSample();
		obj.bro();
		obj.car();
		obj.cycle();
		obj.truck();
		obj.addition();
		obj.multiplication();
		obj.subraction();
}
}
