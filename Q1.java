package problems;

//Write a program to handle arithmetic expression using try catch block

public class Q1 {
	
	public static void main(String[] args) {
		
		try {
			int a = 10;
			int b = 0;
			
			int result = a / b; 
			
			System.out.println( result);
		}catch (ArithmeticException e) {
			System.out.println("Cannot dvisible by zero");
			
		}
		
		System.out.println("Program Continues...!");
	}

}
