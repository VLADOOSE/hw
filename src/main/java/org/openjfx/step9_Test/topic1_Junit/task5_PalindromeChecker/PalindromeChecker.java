package org.openjfx.step9_Test.topic1_Junit.task5_PalindromeChecker;

public class PalindromeChecker {
    public static boolean isPalindrome(String text) {
        if(text.length() == 0){
            throw new IllegalArgumentException("Пустая строка");
        }
        text = text.toLowerCase();
        text = text.trim().replace(" ", "");
        String reversed = new StringBuilder(text).reverse().toString();
        return text.equals(reversed);
    }
}
