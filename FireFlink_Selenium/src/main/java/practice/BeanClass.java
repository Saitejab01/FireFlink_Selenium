package practice;

class BeanClass1{
	private int a;
	public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a = a;
	}
}
public class BeanClass {
	public static void main(String[] args) {
		BeanClass1 b =new BeanClass1();
		b.setA(10);
		System.out.println(b.getA());
	}
}
