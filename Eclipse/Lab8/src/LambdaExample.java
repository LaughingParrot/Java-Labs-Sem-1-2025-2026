// Step 1: Define a functional interface
@FunctionalInterface
interface Greeting {
	void sayHello(String name);
}

// Step 2: Use a lambda expression to implement the interface
class LambdaExample {
	public static void main(String[] args) {
		Greeting greet = (name) -> System.out.println("Hello, " + name + "!");
		greet.sayHello("Alice"); // Output: Hello, Alice!
	}
}