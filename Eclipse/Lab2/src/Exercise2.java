import java.util.Scanner;
public class Exercise2 {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int sum=0;
		for(int i=0;i<10;i++){
			System.out.println("Please enter no. "+(i+1)+":");
			String str=sc.nextLine();
			sum+=Integer.parseInt(str);
		}
		System.out.println("The final sum is "+sum);
		sc.close();
	}
}
