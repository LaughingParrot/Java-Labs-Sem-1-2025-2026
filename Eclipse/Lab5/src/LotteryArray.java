public class LotteryArray {
	public static void main(String[] args) {
		final int NMAX = 10;
// Allocating triangular array
		int[][] odds = new int[NMAX + 1][];
		int n;
		for (n = 0; n <= NMAX; n++)
// TODO: initialise the nth row of odds to an array of (n+1) elements
			odds[n]=new int[n+1];
			for (n = 0; n < odds.length; n++)
				for (int k = 0; k < odds[n].length; k++) {
					if(k==0) odds[n][k]=1;
					else {
						odds[n][k]=(odds[n][k-1]*(n-k+1))/k;
					}
					/*
					 * TODO: Compute binomial coefficient: n*(n-1)*(n-2)...*(n-k+1)/(1*2*3*...*k)
					 * and store in the kth element of the nth row
					 */
				}
			for(int[] x: odds) {
				for(int y:x) {
					System.out.printf("%4d",y);
				}
				System.out.println();
			}
// TODO: Print triangular array odds
	}
}