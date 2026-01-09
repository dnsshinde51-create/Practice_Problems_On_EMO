package problems;

//Write a program to check palindrome string using loops only.

public class Q6 {
	
	public static void main(String[] args) {
		
		String s = "Madam";
		String rev = "";
		
		for (int i = s.length() - 1; i >= 0; i--) {
			
			rev = rev + s.charAt(i);
		}
		
		if (s.equals(rev))
			
			System.out.println("Palindrome");
		else 
			System.out.println("Not palindrome");
		
	}

}
