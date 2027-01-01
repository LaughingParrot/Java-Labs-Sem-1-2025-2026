import java.util.Scanner;

public class WordSwap {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String input;
		while(true) {
			System.out.println("Input any string of even length");
			input=sc.next();
			if(input.length()%2==0) break;
			else System.out.println("Please enter again input of even length");
		}
		sc.close();
		System.out.println("Input: "+input);
		char[] chip=input.toCharArray();
		for(int i=0;i<chip.length;i+=2) {
			char c=chip[i];
			chip[i]=chip[i+1];
			chip[i+1]=c;
		}
		input=String.valueOf(chip);
		System.out.println("Output: "+input);
	}
}
