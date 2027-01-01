import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class TaskScheduler {
	public static void main(String[] args) {
	String[] taskList={"Task A","Task B","Task C","Task D","Task E"};
	List<String> tasks=new LinkedList<>();
	for(String x: taskList) {
		tasks.add(x);
	}
	ListIterator<String> itr=new ListIterator<>();
	while(!tasks.isEmpty(){
		System.out.println("Excuting task"itr.);
	}
// Step 1: Define an array of tasks {A,B,C,D,E}
// Step 2: Initialize a Queue (LinkedList) to store tasks
// Step 3: Add tasks from array to queue
// Step 4: Process tasks in FIFO order
		System.out.println("Processing Tasks...");
		System.out.println("All tasks completed!");
	}
}