package problems;

//Write a program where multiple catch blocks handle different exceptions

public class Q3 {
	
	public static void main(String[] args) {
		
		try {
			int a = 10 / 0;
			String s = null;
			s.length();
		}
		catch (ArithmeticException e) {
			System.out.println("Cannot be divisbile by zero");
		}
		catch (NullPointerException e) {
			System.out.println("Null pointer exception");
		}
		catch (Exception e) {
			System.out.println("general Exception");
		}
	}

}
