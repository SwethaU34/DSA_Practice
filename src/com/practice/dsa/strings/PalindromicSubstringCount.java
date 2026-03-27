package com.practice.dsa.strings;

public class PalindromicSubstringCount {

	public static void main(String[] args) {

		String input = "aaa";
		int palindromicSubstringsCount = countOfPalindromes(input);
		System.out.println(palindromicSubstringsCount);
	}
	
	private static int countOfPalindromes(String str) {
		//If empty string as considered as palindrome
		if(str.length()==0) {
			return 1;
		}
		int count = 0;
		for(int center = 0; center<str.length(); center++) {
			//for odd length palindromes
			count+= expandAroundCenter(str, center, center);
			//for even length palindromes
			count+= expandAroundCenter(str, center, center+1);
		}
		return count;
	}
	
	//Finding the palindromes count
	private static int expandAroundCenter(String str, int left, int right) {
		int count = 0;
		while(left>=0 && right<str.length() && str.charAt(left)==str.charAt(right)) {
			count++;
			left--;
			right++;
		}
		return count;
	}

}
