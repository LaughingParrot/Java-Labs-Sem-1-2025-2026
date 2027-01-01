import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LibraryManagementSystem {
public static void main(String[] args) {
// 1 Using List (ArrayList) to store books (A,B,C,D,E)
	List<String> books=new ArrayList<>(Arrays.asList("Book A","Book B","Book C","Book D","Book E"));
System.out.println("Books Available: " + books);
// Remove book C
books.remove("Book C");
System.out.println("Books After Removal: " + books);
Set<String> users=new HashSet<>(Arrays.asList("Alice","Bob","Charlie"));
// 2 Using Set (HashSet) to store unique users(Alice,Bob,Charlie)
users.add("Alice"); // Attempt to add duplicate user
System.out.println("Registered Users: " + users); // HashSet prevents duplicates
var borrowedBooks=new HashMap<String,String>();
borrowedBooks.put("Book A","Alice");
borrowedBooks.put("Book B","Bob");
borrowedBooks.put("Book D","Charlie");
// 3 Using Map (HashMap) to track borrowed books {(A,Alice),(B,Bob),(D,Charlie)}
System.out.println("Borrowed Books: " + borrowedBooks);
System.out.println("Who borrowed 'Book A'? " + borrowedBooks.get("Book A"));
// Remove an entry when book is returned
borrowedBooks.remove("Book A");
System.out.println("Updated Borrowed Books: " + borrowedBooks);
}
}