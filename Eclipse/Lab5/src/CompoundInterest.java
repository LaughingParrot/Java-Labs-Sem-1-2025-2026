
public class CompoundInterest {
	public static void main(String[] args) {
		final double STARTRATE = 10;
		final int NRATES = 6;
		final int NYEARS = 10;
		double[] interestRate = new double[NRATES];
		for (int j = 0; j < interestRate.length; j++)
			interestRate[j] = STARTRATE + j;
		double[][] balances = new double[NYEARS][NRATES];
		for (int j = 0; j < balances[0].length; j++)
			balances[0][j] = 10000;
		/*
		 * TODO: Write code here to set all balances for the first year to 10000
		 */
		for(int i=1;i<NYEARS;i++) {
			for(int j=0;j<NRATES;j++) {
				balances[i][j]=balances[i-1][j]*(1+interestRate[j]/100);
			}
		}
		System.out.printf("%9s","YEAR");
		for(int j=0;j<interestRate.length;j++) {
			System.out.printf("%8.0f%%",interestRate[j]);
		}
		System.out.println();
		for(int i=0;i<NYEARS;i++) {
			for(int j=-1;j<NRATES;j++) {
				if(j==-1) System.out.printf("%9d",i+1);
			else System.out.printf("%9.0f",balances[i][j]);
			}
			System.out.println();
		}
	}
}