import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class ConvertAndModifyLinkedList {
	public static void main(String[] args) {
		ArrayList<Integer> arrayList=new ArrayList<>();
		arrayList.addAll(Arrays.asList(new Integer[]{1,3,4,5,7,3}));
		LinkedList<Integer> linkedList=new LinkedList(arrayList);
		System.out.println(linkedList);
		linkedList.addFirst(45);
		System.out.println(linkedList);
		linkedList.addLast(98);
		System.out.println(linkedList);
		linkedList.remove(2);
		System.out.println(linkedList);
// Create an ArrayList
// Add elements to ArrayList below
// Convert ArrayList to LinkedList
// Add an element at the beginning
// Add an element at the end
// Remove the second element
// Reverse the LinkedList
// Print both lists
		System.out.println("Original ArrayList: " + arrayList);
		System.out.println("Modified LinkedList: " + linkedList);
	}
}