package problems;

//Write a program demonstrating thread priority

public class Q9  extends Thread{
	
	public void run() {
		System.out.println("Thread is running");
		
		System.out.println("Priority: " + getPriority());
	}
	
	public static void main(String[] args) {
		
		Q9 th = new Q9();
		th.setPriority(MAX_PRIORITY);
		th.start();
		
		
	}

}
