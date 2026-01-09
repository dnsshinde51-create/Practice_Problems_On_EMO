package problems;

//Write a program to create a thread using Thread class

public class Q7  extends Thread {

	public void run() {
		System.out.println("Thread is running");
	}
	
	public static void main(String[] args) {
		
		Q7 t = new Q7();
		t.start();
	}
 }
