package problems;

//Write a program to count vowels and consonants in a string.

public class Q5 {
	
	public static void main(String[] args) {
		
		String s = "Durvesh";
		int v = 0 , c = 0;
		
		for ( int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			
			if (ch=='a' || ch=='e' || ch=='i'|| ch=='o'|| ch=='u')
				v++;
			else
				c++;
			
			System.out.println("Vowels: " + v);
			
			
			System.out.println("Consonents: " +c);
		}
	}

}
