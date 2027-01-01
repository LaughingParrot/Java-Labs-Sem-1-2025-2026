public class DeadlockDemo {
	public static void main(String args[]) throws InterruptedException {
		Thread.currentThread().join(); // main waiting on itself forever
	}
}