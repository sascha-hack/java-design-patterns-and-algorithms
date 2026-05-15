package com.sadevio.examples;

/**
 * Demonstrates scanning a string for contiguous substrings that use at most two letters.
 */
class MinTwoLetters {

	public static void main(String[] args) {
		String string = "aabaccb";
		String[] array = new String[15];
	  
		String temp = "";
		int i = 0;
		while(i<string.length()-1){
		 if (i < string.length()-1) {
		  int j = i;
		  int k = ++j;
		  char a = string.charAt(i);
		  char b = string.charAt(k);
		  
		  temp = "" + a + b;
		  
		  temp += help(string, a, b, k);
		 }
		 array[i]=temp;
		 ++i;
		}
		
		for (int j = 0; j < array.length; j++) {
		 System.out.println(array[j]);
		}
	   }
	  
	   private static String help(String string, char a, char b, int i) {
		String temp = "";
		if (i < string.length()-1) {
		 int k = ++i;
		 char c = string.charAt(k);
		 if (a == c || b == c) {
		  temp += c;
		  temp += help(string, b, c, k);
	  
		 }
		}
		return temp;
	   }
}
