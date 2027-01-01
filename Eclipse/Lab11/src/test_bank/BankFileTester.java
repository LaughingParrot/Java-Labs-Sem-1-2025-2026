package test_bank;

import java.io.File;
import java.util.Scanner;

public class BankFileTester {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name of the file to read bank details from");
		String filename="src/badinput.txt";
		Bank test_bank=new Bank(100);
		BankIO.readFile(filename,test_bank);
		System.out.println("Now, after reading files. These details are presented below:\n"+test_bank.toString());
		//Writing to a file
		System.out.println("Enter filename to write the bank details");
		filename="src/BankDetailsPrinted.txt";
		BankIO.write(filename, test_bank);
	}
}
