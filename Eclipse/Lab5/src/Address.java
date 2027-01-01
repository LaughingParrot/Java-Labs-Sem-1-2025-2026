import java.util.StringTokenizer;

public class Address {
	private String line1;
	private String line2;
	private String line3;
	private char[] city;
	private char[] state;
	private String pin;

	public Address(String str) {
		StringTokenizer st = new StringTokenizer(str, "$");
		line1 = st.nextToken();
		line2 = st.nextToken();
		line3 = st.nextToken();
		city = st.nextToken().toCharArray();
		state = st.nextToken().toCharArray();
		pin = st.nextToken();
	}

	public String getLine1() {
		return line1;
	}

	public String getLine2() {
		return line2;
	}

	public String getLine3() {
		return line3;
	}

	public String getCity() {
		return city.toString();
	}

	public String getState() {
		return state.toString();
	}

	public String getPin() {
		return pin;
	}
}
