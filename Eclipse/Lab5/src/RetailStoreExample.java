import java.util.StringTokenizer;

public class RetailStoreExample extends RetailStore {
	public static void main(String[] args) {
		RetailStore retailOne = new RetailStore();
		String description = retailOne.fetchDescription(1004);
// below line illustrates the use of split function of String class
		String StringArray[];
		StringTokenizer st=new StringTokenizer(description," ");
		StringArray=new String[st.countTokens()];
		for(int i=0;st.hasMoreTokens();i++) {
			StringArray[i]=st.nextToken();
		}
		/*
		 * TODO: Use the StringTokenizer class to split the String description using
		 * whitespace delimiter, and store the tokens in the array StringArray
		 */
		String type;
		type=StringArray[2];
		/*
		 * TODO: Store the third token that has the item and price in the variable type
		 */
		char c;
		c=type.charAt(0);
		/*
		 * TODO: Store the first character of the variable type in c 13
		 */
		System.out.println("The type of the item is " + type);
		System.out.println("The character at starting position is " + c);
		int index;
		index=type.indexOf("-");
		/*
		 * TODO: Store the location of the symbol "-" in index
		 */
		String stringFromSubstring;
		stringFromSubstring=type.substring(index+1);
		/*
		 * TODO: Use the substring method to store the price in the variable
		 * stringFromSubstring (Hint: Use the index variable)
		 */
		System.out.println("Price using substring method: " + stringFromSubstring);
		String stringFromDouble;
		stringFromDouble=String.valueOf(retailOne.computePrice(1004));
		/*
		 * TODO: Save the price of the product with ID 1004 as a String in
		 * stringFromDouble by calling the computePrice method
		 */
		System.out.println("Price using computePrice method: " + stringFromDouble);
		boolean flag;
		flag=stringFromDouble.equals(stringFromSubstring);
		System.out.println("Flag is "+flag+" for stringFromDouble equals stringFromSubstring");
		/*
		 * TODO: Compare the strings stringFromDouble and stringFromSubstring and use
		 * flag to store true if they are equal, false if not. Print flag with an
		 * appropriate message.
		 */
	}
}