package problems;

//Write a program to reverse a string without using inbuilt methods.

public class Q4 {
	
	public static void main(String[] args) {
		
		String s = "DURVESHSHIDNE";
		
		for ( int i = s.length() - 1; i >= 0  ; i--) {
			System.out.println(s.charAt(i));
		}
	}

}
