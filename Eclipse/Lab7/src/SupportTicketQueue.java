import java.util.ArrayDeque;
import java.util.Queue;

public class SupportTicketQueue {
	public static void main(String[] args) {
// Step 1: Create a Queue to store support tickets
		Queue<String> supportQueue = new ArrayDeque<>();
// Step 2: Add 3 more support tickets to the queue
		supportQueue.offer("Issue with login");
		supportQueue.offer("Payment not processed");
		supportQueue.offer("Deposits not showing");
		supportQueue.offer("Server is busy");
		supportQueue.offer("Internet protocol blocked");
		while (!supportQueue.isEmpty()) {
			System.out.println(supportQueue);
			supportQueue.remove();
		}
		System.out.println("Now empty");
// Step 3: Process each ticket one by one
// Step 4: Check if the queue is empty
	}
}