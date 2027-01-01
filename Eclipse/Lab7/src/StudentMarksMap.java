import java.util.HashMap;
import java.util.Map;

public class StudentMarksMap {
	public static void main(String[] args) {
// Step 1: Create a HashMap to store student names and marks
		Map<String, Integer> studentMarks = new HashMap<>();
// Step 2: Add 3 more students and their marks
		studentMarks.put("Alice", 85);
		studentMarks.put("Bob", 78);
		studentMarks.put("Ravi", 20);
		studentMarks.put("Mankaran", 32);
		studentMarks.put("Prakshit", 56);
		System.out.println(studentMarks.entrySet());
// Step 3: Print all students and their marks
		System.out.println("Alice's marks "+studentMarks.get("Alice"));
// Step 4: Find and print Alice's marks
		studentMarks.remove("Bob");
		System.out.println(studentMarks.entrySet());
// Step 5: Remove Bob from the map
// Step 6: Check if David exists in the map
		System.out.println("Total no. "+studentMarks.size());
// Step 7: Display the total number of students
	}
}