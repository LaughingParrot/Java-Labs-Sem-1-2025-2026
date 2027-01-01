
public class Fibonacci {
	static int a = 0, b = 1,avg=0,temp;

	public static void main(String[] args) {
		for (int i = 0; i < 20; i++) {
			temp=a+b;
			a=b;
			b=temp;
			System.out.print(a+" ");
			avg+=a;
		}
		System.out.println();
		System.out.println("The avg of given nos.= "+(double)avg/20);
	}
}
