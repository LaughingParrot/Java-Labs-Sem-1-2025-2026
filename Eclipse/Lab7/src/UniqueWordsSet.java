import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class UniqueWordsSet {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
// Choose the correct Set implementation
		Set<String> words=new LinkedHashSet<>();
		System.out.println("Enter words (type 'exit' to stop):");
		while (true) {
			String word = scanner.next();
			if (word.equalsIgnoreCase("exit"))
				break;
			words.add(word);
// Add the word to the set
		}
		System.out.println("Unique Words (Sorted): " + words);
// Print set size
		scanner.close();
	}
}