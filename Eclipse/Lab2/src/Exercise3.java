import java.io.*;

public class Exercise3 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		String movies[] = new String[5];
		int ratings[] = new int[5];
		double avg = 0;
		for (int i = 0; i < 5; i++) {
			System.out.println("Enter the movie no. " + (i + 1));
			movies[i] = br.readLine();
			System.out.println("Enter rating for movie no. under five " + (i + 1));
			ratings[i] = Integer.parseInt(br.readLine());
			avg += (double)ratings[i] / 5;
		}
		System.out.println("The average rating is " + avg);
	}

}
