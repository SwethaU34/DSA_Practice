package com.practice.dsa.strings;

public class LongestRepeatedSubstring {
	
	 public static void main(String[] args) {
	        String s1 = "abracadabra";
	        System.out.println("The given string is: " + s1);
	        System.out.println("The longest repeated substring is: " + longestRepeated(s1)); // Output: abra

	        String s2 = "geeksforgeeks";
	        System.out.println("The given string is: " + s2);
	        System.out.println("The longest repeated substring is: " + longestRepeated(s2)); // Output: geeks
	        
	        String s3 = "banana";
	        System.out.println("The given string is: " + s3);
	        System.out.println("The longest repeated substring is: " + longestRepeated(s3)); // Output: ana
	    }

	public static String longestRepeated(String str) {
        String longestSubstring = "";
        int n = str.length();

        // Outer loop to select a starting character
        for (int i = 0; i < n; i++) {
            // Inner loop to select an ending character (thus defining a substring)
            for (int j = i + 1; j <= n; j++) {
                String sub = str.substring(i, j);
                // Check if the potential repeated substring is longer than the current longest
                if (sub.length() > longestSubstring.length()) {
                    // Check if this substring appears again in the rest of the string, ensuring no overlap
                    if (str.substring(j).contains(sub)) {
                        longestSubstring = sub;
                    }
                }
            }
        }
        return longestSubstring;
    }

}
