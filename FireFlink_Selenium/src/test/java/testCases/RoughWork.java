package testCases;

public class RoughWork {
	public static void main(String[] args) {
		String a = "asdfghjkl;1234567890-nbgvfsdfghjkiuyt";
		String per = a.replaceAll("[^0-9]", "");
		System.out.println(per);
	}
}
