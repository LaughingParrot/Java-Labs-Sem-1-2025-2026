import java.io.*;
public class Exercise1 {
	public static void main(String[] args) throws IOException{
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		int sum=0;
		for(int i=0;i<10;i++){
			System.out.println("Please enter no. "+(i+1)+":");
			String str=br.readLine();
			sum+=Integer.parseInt(str);
		}
		System.out.println("The final sum is "+sum);
	}
}
