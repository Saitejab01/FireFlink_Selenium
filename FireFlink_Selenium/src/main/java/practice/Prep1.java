package practice;

class Parent{
	public  void m1() {
		System.out.println("Parent");
	}
}
public class Prep1 extends Parent{
	static int a;
	int b;
	public  void m1() {
		System.out.println("Child");
	}
	public static void main(String[] args) {
		Prep1 p = new Prep1();
		p.m1();
	}

}
