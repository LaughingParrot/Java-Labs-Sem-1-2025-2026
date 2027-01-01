package test_bank;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class BankIO {
	public static void readFile(String filename, Bank bank) {
		Scanner in = null;
		try {
			in = new Scanner(new File(filename));
			while (in.hasNextLine()) {
				var account=readAccount(in);
				if(account==null) break;
				bank.add(account);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		in.close();
	}

	public static BankAccount readAccount(Scanner in) {
		try {
		int accountNumber = in.nextInt();
		double initialBalance = in.nextDouble();
		BankAccount found = new BankAccount(initialBalance, accountNumber);
		return found;
		}catch(NoSuchElementException e) {
			return null;
		}
	}

	public static void write(String filename, Bank bank) {
		FileWriter out = null;
		try {
			out = new FileWriter(filename);
			out.write(bank.toString());
			System.out.print("Writing the file completed.");
			out.close();
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Some printing mistake due to IOException occurred.");
		}
	}
}
