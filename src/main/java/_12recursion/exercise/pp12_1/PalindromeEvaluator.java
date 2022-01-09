package _12recursion.exercise.pp12_1;
//********************************************************************
//  PalindromeEvaluator.java       Author: Lewis/Loftus
//
//  Solution to Programming Project 12.1 
//********************************************************************

public class PalindromeEvaluator {
    private final String testString;

    //-----------------------------------------------------------------
    //  Stores the string to be evaluated.
    //-----------------------------------------------------------------
    public PalindromeEvaluator(String test) {
        testString = convertString(test);
    }

    //-----------------------------------------------------------------
    //  Removes all characters except for number and digits and
    //  converts all characters to lower case.
    //-----------------------------------------------------------------
    private String convertString(String str) {
        StringBuilder str2 = new StringBuilder();

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++)
            if (Character.isLetterOrDigit(str.charAt(i)))
                str2.append(str.charAt(i));

        return str2.toString();
    }

    //-----------------------------------------------------------------
    //  Determines if the string is a palindrome.
    //-----------------------------------------------------------------
    public boolean isPalindrome() {
        return testPalindrome(0, testString.length() - 1);
    }

    //-----------------------------------------------------------------
    //  Recursively determines if the string is a palindrome by
    //  testing smaller substrings.
    //-----------------------------------------------------------------
    private boolean testPalindrome(int startIndex, int endIndex) {
        boolean result;

        if (endIndex == startIndex || endIndex < startIndex)  // base case
            result = true;
        else if (testString.charAt(startIndex) == testString.charAt(endIndex))
            result = testPalindrome(startIndex + 1, endIndex - 1);
        else
            result = false;

        return result;
    }
}
