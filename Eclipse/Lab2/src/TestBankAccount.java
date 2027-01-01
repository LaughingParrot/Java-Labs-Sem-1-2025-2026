
// Driver program
import java.util.Scanner;

class BankAccount {
	private String accountNumber;
	private String accountHolderName;
	private double balance;

	public BankAccount(String accountNumber, String accountHolderName, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}

	public BankAccount(String accountNumber, String accountHolderName) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = 0;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

// Deposit method
	public void deposit(double amount) {
		if (amount > 0)
			this.balance += amount;
		if (amount < 0)
			throw new IllegalArgumentException("The amount deposited can't be negative");
		System.out.println("Successfully Deposited");
	}

// Withdraw method
	public void withdraw(double amount) {
		if (balance >= amount)
			balance -= amount;
		else
			throw new IllegalArgumentException("The balance is insufficient to withdraw");
		System.out.println("Successfully Withdrawn");
	}

// Display account details
	public void displayDetails() {
		System.out
				.println("A/C No.: " + accountNumber + "\nHolder Name: " + accountHolderName + "\nBalance: " + balance);
	}
}

public class TestBankAccount {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String accountNumber = null, accountHolderName = null;
		double balance = 0;
		int n = 0;
		System.out.println("Enter details for Account 1");
		System.out.println("Enter the a/c no.: ");
		accountNumber = scanner.nextLine();
		System.out.println("Enter the holder name");
		accountHolderName = scanner.nextLine();
		System.out.println("Enter the balance");
		balance = scanner.nextDouble();
		if (scanner.hasNextLine())
			scanner.nextLine();
		var ac1 = new BankAccount(accountNumber, accountHolderName, balance);
		System.out.println("Enter details for Account 2");
		System.out.println("Enter the a/c no.: ");
		accountNumber = scanner.nextLine();
		System.out.println("Enter the holder name");
		accountHolderName = scanner.nextLine();
		System.out.println("Enter the balance");
		balance = scanner.nextDouble();
		if (scanner.hasNextLine())
			scanner.nextLine();
		var ac2 = new BankAccount(accountNumber, accountHolderName, balance);
// Menu-driven interface
		BankAccount ac = null;
		do {
			do {
				System.out.println("Enter the which account you want now to choose(1/2)");
				n = scanner.nextInt();
				switch (n) {
				case 1:
					ac = ac1;
					break;
				case 2:
					ac = ac2;
					break;
				default:
					System.out.println("Wrong input, try again");
				}
			} while ((n != 1) && (n != 2));
			balance = 0;
			do {
				System.out.println("Enter which operation you want to perform now:");
				System.out.println("1. See the details of the account");
				System.out.println("2. Deposit in the account");
				System.out.println("3. Withdraw from the account");
				System.out.println("0. Exit from the window");
				n = scanner.nextInt();
				switch (n) {
				case 0:
					System.out.println("Thanks for using the application");
					break;
				case 1:
					ac.displayDetails();
					System.out.println("Details of account no. " + ac.getAccountNumber() + " shown successfully");
					break;
				case 2:
					int d = 1;
					do {
						System.out.println("Enter amount to deposit: ");
						balance = scanner.nextDouble();
						try {
							ac.deposit(balance);
							d = 1;
						} catch (IllegalArgumentException e) {
							d = 0;
						}
					} while (d == 0);
					break;
				case 3:
					int w = 1;
					do {
						System.out.println("Enter amount to withdraw: ");
						balance = scanner.nextDouble();
						try {
							ac.withdraw(balance);
							w = 1;
						} catch (IllegalArgumentException e) {
							w = 0;
						}
					} while (w == 0);
					break;
				default:
					System.out.println("Wrong input, try again");
				}
			} while ((n != 0) && (n != 1) && (n != 2) && (n != 3));
		} while (n != 0);
		System.out.println("This is the final the summary of both the accounts:");
		System.out.println("The details of A/C 1: ");
		ac1.displayDetails();
		System.out.println("The details of A/C 2: ");
		ac2.displayDetails();
		scanner.close();
	}
}