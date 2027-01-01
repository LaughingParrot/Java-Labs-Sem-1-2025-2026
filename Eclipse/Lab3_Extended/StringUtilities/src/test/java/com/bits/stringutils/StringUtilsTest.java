package com.bits.stringutils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    @Test
    @DisplayName("Test if string is palindrome")
    void testIsPalindrome() {
        StringUtils stringUtils = new StringUtils();
        
        assertTrue(stringUtils.isPalindrome("madam")); // Check palindrome
        assertFalse(stringUtils.isPalindrome("hello")); // Check non-palindrome
    }

    @Test
    @DisplayName("Test reverse of a string")
    void testReverseString() {
        StringUtils stringUtils = new StringUtils();
        
        assertEquals("olleh", stringUtils.reverse("hello")); // Verify reverse
        assertEquals("", stringUtils.reverse("")); // Verify empty string
        Exception e=assertThrows(IllegalArgumentException.class,()->stringUtils.reverse(null));
        assertEquals("Input cannot be null",e.getMessage());
    }
    
    @Test
    @DisplayName("Test if vowels are counted correctly")
    void testStringUtils() {
    	StringUtils stringUtils=new StringUtils();
    	assertEquals(0,stringUtils.countVowels(null));
    	assertEquals(0,stringUtils.countVowels(""));
    	assertEquals(0,stringUtils.countVowels("SkY"));
    	assertEquals(2,stringUtils.countVowels("DE Shaw"));
    	assertEquals(2,stringUtils.countVowels("carrom"));
    }
}

