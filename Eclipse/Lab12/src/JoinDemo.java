class Worker implements Runnable {
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println("Worker running...");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
			}
		}
	}
}

public class JoinDemo {
	public static void main(String args[]) throws InterruptedException {
		Thread worker = new Thread(new Worker());
		worker.start();
		System.out.println("Started the worker thread");
		worker.join(); // Main waits until worker finishes
		System.out.println("Worker completed, main continues.");
	}
}