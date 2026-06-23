package com.deepthi.workbook.bit_manipulations;

public class BinaryConversion {

    /*
     * Exercise 1:
     * Convert decimal number to binary string.
     *
     * Example:
     * decimalToBinary(5) -> "101"
     * decimalToBinary(8) -> "1000"
     */
    public static String decimalToBinary(int number) {
        
        return "";
    }

    /*
     * Exercise 2:
     * Convert binary string to decimal number.
     *
     * Example:
     * binaryToDecimal("101") -> 5
     * binaryToDecimal("1000") -> 8
     */
    public static int binaryToDecimal(String binary) {
        // TODO: implement using loop
        return 0;
    }

    /*
     * Exercise 3:
     * Check whether a string is a valid binary number.
     *
     * Valid:
     * "1010", "0", "1"
     *
     * Invalid:
     * "102", "abc", "", null
     */
    public static boolean isValidBinary(String binary) {
        // TODO: check null, empty, and characters other than 0 or 1
        return false;
    }

    /*
     * Exercise 4:
     * Count number of 1s in a binary string.
     *
     * Example:
     * countOnes("1011") -> 3
     */
    public static int countOnes(String binary) {
        // TODO: implement after validating binary input
        return 0;
    }

    /*
     * Exercise 5:
     * Count number of 0s in a binary string.
     *
     * Example:
     * countZeroes("10010") -> 3
     */
    public static int countZeroes(String binary) {
        // TODO: implement after validating binary input
        return 0;
    }

    /*
     * Exercise 6:
     * Reverse a binary string.
     *
     * Example:
     * reverseBinary("1010") -> "0101"
     */
    public static String reverseBinary(String binary) {
        // TODO: implement using StringBuilder or loop
        return "";
    }

    /*
     * Exercise 7:
     * Add two binary strings.
     *
     * Example:
     * addBinary("101", "11") -> "1000"
     *
     * Explanation:
     * 101 is 5
     * 11 is 3
     * 5 + 3 = 8
     * 8 in binary is 1000
     */
    public static String addBinary(String binary1, String binary2) {
        // TODO: implement using carry
        return "";
    }

    /*
     * Exercise 8:
     * Convert decimal to binary using Java built-in method.
     *
     * Example:
     * decimalToBinaryUsingBuiltIn(10) -> "1010"
     */
    public static String decimalToBinaryUsingBuiltIn(int number) {
        // TODO: use Integer.toBinaryString(number)
        return "";
    }

    /*
     * Exercise 9:
     * Convert binary to decimal using Java built-in method.
     *
     * Example:
     * binaryToDecimalUsingBuiltIn("1010") -> 10
     */
    public static int binaryToDecimalUsingBuiltIn(String binary) {
        // TODO: use Integer.parseInt(binary, 2)
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Binary Conversion Exercises");
    }
}