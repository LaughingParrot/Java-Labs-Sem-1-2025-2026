package com.passwordvalidator;
//import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class PasswordValidatorTest {
	PasswordValidator p;
	@BeforeEach
	void setUp() {
		p = new PasswordValidator();
	}
	@ParameterizedTest
	@CsvSource({"<>&pargnIfm83","Jdsh4@ghi","383-dfkNh!fkl"})
	@DisplayName("Testing correct passwords")
	void ValidPasswordTest(String password) {
		assertTrue(p.isValidPassword(password));
	}
	@ParameterizedTest
	@CsvSource({"<>pargnIfm83","jdsh4@ghi","383-!fl","95734857#","@!#$*^#@"})
	@DisplayName("Testing incorrect passwords")
	void InvalidPasswordTest(String password) {
		assertFalse(p.isValidPassword(password));
	}
	@ParameterizedTest
	@CsvSource({"<>&pargnIfm83","Jdsh4@ghi","383-dfkNh!fkl"})
	@DisplayName("Testing strong passwords")
	void StrongPasswordTest(String password) {
		assertEquals("Strong",p.getPasswordStrength(password));
	}
	@ParameterizedTest
	@CsvSource({"<>pargnIfm83","jdOh@ghi","383-AXfyt","9573485Ab","@!#$*^#@Ab"})
	@DisplayName("Testing medium passwords")
	void MediumPasswordTest(String password) {
		assertEquals("Medium",p.getPasswordStrength(password));
	}
	@ParameterizedTest
	@CsvSource({"<>parg","jdghi","383-!","95734857#","@!#$*^#@"})
	@DisplayName("Testing weak passwords")
	void WeakPasswordTest(String password) {
		assertEquals("Weak",p.getPasswordStrength(password));
	}
}
