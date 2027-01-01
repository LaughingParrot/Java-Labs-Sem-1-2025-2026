public class CurrentThreadDemo {
	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		System.out.println("Current Thread: " + t.getName());
		t.setName("MainThread");
		System.out.println("Renamed Thread: " + t.getName());
	}
}