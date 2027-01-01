package com.bits.bankaccount;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.TestInfo;
class BankAccountTest {
	double max=Double.MAX_VALUE;
	double min=Double.MIN_VALUE;
	BankAccount bankAccount;
	@BeforeEach
	public void setupClass() {
		bankAccount=new BankAccount(1000.0);
	}
	@Test
	@DisplayName("Test to check deposit method")
	public void depositTest() {
		bankAccount.deposit(500);
		assertEquals(1500.0,bankAccount.getBalance());
		bankAccount.deposit(max);
		assertEquals(max,bankAccount.getBalance());
	}
	@Test
	@DisplayName("Test to check withdraw method")
	public void withdrawTest() throws InsufficientFundsException{
		Exception e=assertThrows(InsufficientFundsException.class,()->bankAccount.withdraw(1500));
		assertEquals("Insufficient funds!",e.getMessage());
		bankAccount.withdraw(750);
		assertEquals(250.0,bankAccount.getBalance());
		bankAccount.withdraw(250);
		assertEquals(0,bankAccount.getBalance());
	}
	@AfterEach
	public void printResult(TestInfo testInfo) {
		System.out.println("The final balance after the "+testInfo.getDisplayName()+" is: "+bankAccount.getBalance());
	}
}
