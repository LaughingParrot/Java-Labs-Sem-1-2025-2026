import java.util.Scanner;

public class StringPractice {
	public static void main(String[] args) {
		String str1="apple", str2="Banana", str3="Cucumber", str4="daisy",str5="apple";
		System.out.println(str2.compareTo(str3));
		System.out.println(str1.compareTo(str4));
		System.out.println(str1.compareTo(str2));
		System.out.println(str2.compareTo(str4));
		System.out.println(str1.equals(str5));
		System.out.println(str1==str5);
//		Scanner sc=new Scanner(System.in);
//		str5=sc.next();
//		System.out.println(str1==str5);
//		System.out.println(str1.equals(str5));
		System.out.println(str1.equalsIgnoreCase("Apple"));
		System.out.println(str1.replace("pp","tucu"));
	}
}
