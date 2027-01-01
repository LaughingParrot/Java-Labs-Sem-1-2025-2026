package com.bits.math;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

class MathUtilsTest {
@Test
@DisplayName("Test for checking factorial")
void factorialTest() {
	MathUtils m=new MathUtils();
	assertEquals(1,m.factorial(0));
	assertEquals(1,m.factorial(1));
	assertEquals(2,m.factorial(2));
	Exception e=assertThrows(IllegalArgumentException.class,()->m.factorial(-1));
	assertEquals("Input must be non-negative.",e.getMessage());
}
@Test
@DisplayName("Test if the no. is prime")
void isPrimeTest() {
	MathUtils m=new MathUtils();
	assertFalse(m.isPrime(0));
	assertFalse(m.isPrime(1));
	assertTrue(m.isPrime(11));
	assertFalse(m.isPrime(15));
}
@Test
@DisplayName("Test to check the Fibonacci Series generated")
void generateFibonacciTest() {
	MathUtils m=new MathUtils();
	assertArrayEquals(new int[]{},m.generateFibonacci(0));
	assertArrayEquals(new int[]{0,1,1,2,3,5,8,13},m.generateFibonacci(8));
	Exception e=assertThrows(IllegalArgumentException.class,()->m.generateFibonacci(-1));
	assertEquals("Input must be non-negative.",e.getMessage());
}
@Test
@DisplayName("Test recursive Fibonacci for n = 50 with timeout (should fail)")
void testRecursiveFibonacciLarge() {
MathUtils mathUtils = new MathUtils();
assertTimeout(Duration.ofMillis(100), () -> {
mathUtils.generateFibonacci(50); // This will likely exceed the timeout
});
}
@Test
@DisplayName("Test to check the gcd function")
void gcdTest() {
	MathUtils m=new MathUtils();
	assertEquals(1,m.gcd(1,0));
	assertEquals(5,m.gcd(20,45));
}
}
