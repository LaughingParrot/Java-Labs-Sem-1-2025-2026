public class BoxTest {
	public static void main(String[] args) {
		BOX b1 = new BOX(10, 40, 60);
		BOX b2 = new BOX(20, 30, 80);
		System.out.println("Before swapping:");
		System.out.println("Box 1: " + b1);
		System.out.println("Box 2: " + b2);
		BOX.swapBoxes(b1, b2); // This won't swap the objects
		System.out.println("After swapping:");
		System.out.println("Box 1: " + b1);
		System.out.println("Box 2: " + b2);
	}
}