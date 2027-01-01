class MyThread extends Thread {
	Thread m=null;
	public MyThread(Thread t) {m=t;};
	public void run() {
		m.yield();
		for (int i = 0; i < 10; i++) {
			System.out.println("Child Thread");
		}
	}
}

class ThreadPriorityDemo {
	public static void main(String args[]) {
		MyThread t = new MyThread(Thread.currentThread());
		t.setPriority(10);
		t.start();
		for (int i = 0; i < 10; i++)
			System.out.println("Parent Thread");
	}
}