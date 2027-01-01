import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class ArrayListMethods {
	public static void main(String[] args) {
		ArrayList<Integer> intList=new ArrayList<>();
		for(int i=1;i<=10;i++) {
			intList.add(i);
		}
		System.out.println("Print the intList: "+intList);
		ArrayList<Integer> intList2=new ArrayList<>(Arrays.asList(2,5,3,4,3,88,5,56,44));
		System.out.println("Print the intList2: "+intList2);
		intList.addAll(3, intList2);
		System.out.println("intList after inserting intList2 at index 3: "+intList);
		System.out.println("Size of the intList: "+intList.size());
		intList2.clear();
		System.out.println("Clearing intList2: "+intList2+" Is it empty: "+intList2.isEmpty());
		System.out.println("Does intList contains intList2"+ intList.contains(intList2)+"\nDoes it contain 5: "+intList.contains(5));
		System.out.println("Index 5th element: "+intList.get(5));
		System.out.println("Index of 44: "+intList.indexOf(44));
		intList.set(intList.indexOf(44),57);
		
		System.out.println("57 replacing 44\nintList now: "+intList);
		while(intList.contains(3))
		intList.remove((Object)3);
		System.out.println("Removing all occurances of 3: "+intList);
		Iterator<Integer> iterator=intList.iterator();
		System.out.println("Printing using iterator");
		while(iterator.hasNext()) {
			System.out.print(iterator.next()+" ");
		}
		System.out.println(intList);
		intList2=(ArrayList<Integer>)intList.clone();
		System.out.println("intList2 is now equal to intList"+intList2);
		intList2.remove(0);
		System.out.println(intList);
	}
}
