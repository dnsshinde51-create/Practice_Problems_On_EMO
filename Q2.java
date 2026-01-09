package problems;

//Create a custom exception InvalidAgeException and throw it using throw

public class Q2 {
	
	public static void main(String[] args) {
		
		try {
			throw new MyException();
		} catch (MyException e) {
			System.out.println("Custom Exception");
		}
	}

}
