package com.practice.dsa.strings;

public class MaxRepeatedSubsequence {
	
	static String input;
	static String maxSubsequence="";
	static int maxCount=0;

	public static void main(String[] args) {
		input = "kilkil1";
		findSubSequences("",0);
		System.out.println("Most repeated sequence: "+maxSubsequence);
		System.out.println("Repeated times: "+maxCount);

	}
	
	//Generate All subsequences
	private static void findSubSequences(String current, int index) {
		
		if( index==input.length()){
			if(!current.isEmpty()) {
				int count = countOccurences(current);
				if(count>maxCount || (count==maxCount && current.length()>maxSubsequence.length())) {
					maxCount = count;
					maxSubsequence = current;
				}
			}
			return;
		}
		//include current character
		findSubSequences(current+input.charAt(index), index+1);
		//exclude surrent character
		findSubSequences(current, index+1);
	}
	
	//count how many times subsequent appears
	private static int countOccurences(String sub) {
		int count = 0;
		int i = 0;
		for(int j=0;j<input.length();j++) {
			if(input.charAt(j)==sub.charAt(i)) {
				i++;
				if(i==sub.length()) {
					count++;
					i=0;
				}
			}
		}
		return count;
	}
	

}
