
public class BankAccount {
	String accountNumber;
	double balance;
	static String BankName;
	static double interestRate, totalBankReserve;

	public void deposit(double value) {
		balance+=value;
		totalBankReserve+=value;
	}
	public void withdraw(double value) {
		if(balance-value<0) {
			System.out.println("Withdraw not possible since balance is insufficient");
			return;
		}
		if(totalBankReserve-value<0) {
			System.out.println("Withdraw not possible since balance is insufficient");
			return;
		}
		balance-=value;
		totalBankReserve-=value;
	}
	public double calculateInterest() {
		double interest=0;
		double rate=0.1;
		while(totalBankReserve>0&&balance>0) {
			interest+=balance*rate/100;
			balance-=1000;
			totalBankReserve-=1000;
		}
		return interest;
	}
	public void showInformation() {
		System.out.println("Bank Name: "+BankName+
				"\nInterest Rate: "+interestRate+
				"\nBalance: "+balance);
	}
}