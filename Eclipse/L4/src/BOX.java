public class BOX {
	private double length, width, height;

// Constructor
	BOX(double l, double w, double h) {
		length = l;
		width = w;
		height = h;
	}

// Mutator and Accessor Methods
	public void setLength(double l) {
		length = l;
	}

	public void setWidth(double w) {
		width = w;
	}

	public void setHeight(double h) {
		height = h;
	}

	public double getLength() {
		return length;
	}

	public double getWidth() {
		return width;
	}

	public double getHeight() {
		return height;
	}

	public String toString() {
		return "Length=" + length + ", Width=" + width + ", Height=" + height;
	}

	public static void swapBoxes(BOX b1, BOX b2) {
		BOX temp = b1;
		b1 = b2;
		b2 = temp;
	}
}