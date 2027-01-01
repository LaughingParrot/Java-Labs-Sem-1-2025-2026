
public class DefaultArguments {
	static void example_with_arguments(int a, String b = "Blueberry") {
		System.out.println(a+b);
	}
	public static void main(String Args[]) {
		example_with_arguments(45,"Real");
	}
}
// Java doesn't support default arguments