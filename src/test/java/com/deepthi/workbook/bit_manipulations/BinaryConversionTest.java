package com.deepthi.workbook.bit_manipulations;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryConversionTest {

    @Test
    void shouldConvertDecimalToBinary() {
        assertEquals("0", BinaryConversion.decimalToBinary(0));
        assertEquals("1", BinaryConversion.decimalToBinary(1));
        assertEquals("101", BinaryConversion.decimalToBinary(5));
        assertEquals("1000", BinaryConversion.decimalToBinary(8));
        assertEquals("1010", BinaryConversion.decimalToBinary(10));
    }

    @Test
    void shouldConvertBinaryToDecimal() {
        assertEquals(0, BinaryConversion.binaryToDecimal("0"));
        assertEquals(1, BinaryConversion.binaryToDecimal("1"));
        assertEquals(5, BinaryConversion.binaryToDecimal("101"));
        assertEquals(8, BinaryConversion.binaryToDecimal("1000"));
        assertEquals(10, BinaryConversion.binaryToDecimal("1010"));
    }

    @Test
    void shouldValidateBinaryString() {
        assertTrue(BinaryConversion.isValidBinary("0"));
        assertTrue(BinaryConversion.isValidBinary("1"));
        assertTrue(BinaryConversion.isValidBinary("1010"));

        assertFalse(BinaryConversion.isValidBinary(null));
        assertFalse(BinaryConversion.isValidBinary(""));
        assertFalse(BinaryConversion.isValidBinary("102"));
        assertFalse(BinaryConversion.isValidBinary("abc"));
        assertFalse(BinaryConversion.isValidBinary("10A01"));
    }

    @Test
    void shouldCountOnes() {
        assertEquals(0, BinaryConversion.countOnes("0"));
        assertEquals(1, BinaryConversion.countOnes("1"));
        assertEquals(2, BinaryConversion.countOnes("1010"));
        assertEquals(4, BinaryConversion.countOnes("1111"));
    }

    @Test
    void shouldCountZeroes() {
        assertEquals(1, BinaryConversion.countZeroes("0"));
        assertEquals(0, BinaryConversion.countZeroes("1"));
        assertEquals(2, BinaryConversion.countZeroes("1010"));
        assertEquals(3, BinaryConversion.countZeroes("10010"));
    }

    @Test
    void shouldReverseBinaryString() {
        assertEquals("0", BinaryConversion.reverseBinary("0"));
        assertEquals("1", BinaryConversion.reverseBinary("1"));
        assertEquals("0101", BinaryConversion.reverseBinary("1010"));
        assertEquals("001", BinaryConversion.reverseBinary("100"));
    }

    @Test
    void shouldAddBinaryStrings() {
        assertEquals("0", BinaryConversion.addBinary("0", "0"));
        assertEquals("1", BinaryConversion.addBinary("0", "1"));
        assertEquals("10", BinaryConversion.addBinary("1", "1"));
        assertEquals("1000", BinaryConversion.addBinary("101", "11"));
        assertEquals("10101", BinaryConversion.addBinary("1010", "1011"));
    }

    @Test
    void shouldConvertDecimalToBinaryUsingBuiltInMethod() {
        assertEquals("0", BinaryConversion.decimalToBinaryUsingBuiltIn(0));
        assertEquals("1", BinaryConversion.decimalToBinaryUsingBuiltIn(1));
        assertEquals("1010", BinaryConversion.decimalToBinaryUsingBuiltIn(10));
    }

    @Test
    void shouldConvertBinaryToDecimalUsingBuiltInMethod() {
        assertEquals(0, BinaryConversion.binaryToDecimalUsingBuiltIn("0"));
        assertEquals(1, BinaryConversion.binaryToDecimalUsingBuiltIn("1"));
        assertEquals(10, BinaryConversion.binaryToDecimalUsingBuiltIn("1010"));
    }
}