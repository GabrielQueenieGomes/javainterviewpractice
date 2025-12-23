package com.practice;

public class PalindromeChecker {
	public static boolean isPalindrome(String str) {
        if (str == null) return false;

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            // Compare characters at the start and end
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    // Example usage
    public static void main(String[] args) {
        String test1 = "racecar";
        String test2 = "hello";

        System.out.println(isPalindrome(test1)); // Output: true
        System.out.println(isPalindrome(test2)); // Output: false
    }
}
