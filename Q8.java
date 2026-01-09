package problems;

//Write a program to create a thread using Runnable interface

public class Q8 implements Runnable {
	
	public void run() {
		System.out.println("Thread is running ");
	}

	public static void main(String[] args) {
		
		Q8 th = new Q8();
		Thread t = new Thread(th);
		
		t.start();
	}
}
