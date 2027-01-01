
public class StaticBlockExample {
	static int[] values = initializeArray(10);
	private static int[] initializeArray(int size) {
		int[] arr =new int[size];
		for(int i=0;i<arr.length;i++) {
			arr[i]=i;
		}
		return arr;
	}
	void listValues() {
		for(int value: values) {
			System.out.println(value);
		}
	}
	public static void main(String[] args) {
		StaticBlockExample example=new StaticBlockExample();
		System.out.println("\nFirst object: ");
		example.listValues();
		example=new StaticBlockExample();
		System.out.println("\nSecond object: ");
		example.listValues();
	}
}
