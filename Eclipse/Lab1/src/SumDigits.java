
public class SumDigits {
	public static void main(String[] args) {
		int n=Integer.parseInt(args[0]);
		System.out.println("The no. is stored in Projects>>Properties>>Run/Debug Settings>>Selct SumDigits>>Edit>>Arguements\nThe no. is: "+n);
		int sum = 0;
		while(n!=0) {
			sum+=(n%10);
			n/=10;
		}
		System.out.println("The sum of digits is:"+sum);
	}
}
