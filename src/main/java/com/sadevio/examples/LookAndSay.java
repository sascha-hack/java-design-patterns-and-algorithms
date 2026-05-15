package com.sadevio.examples;

/**
 * Generates values in the look-and-say sequence.
 */
public class LookAndSay {

	/**
	 * Prints ten look-and-say sequence values.
	 *
	 * @param args unused command-line arguments
	 */
	public static void main(String[] args) {		
		
		String result = "11";
		System.out.println(result + " ");
		for (int i = 1; i < 10; i++)
		{
		  result = lookandsay(result);
		  System.out.println(result + " ");
		}

	}
	
	/**
	 * Builds the next look-and-say value by counting adjacent repeated digits.
	 *
	 * @param number current sequence value
	 * @return next value in the sequence, or an empty string for null/empty input
	 */
	public static String lookandsay(String number){
		
		if (null == number || number.isEmpty()){
			return "";
		}

		StringBuilder result= new StringBuilder();
	 
		char repeat= number.charAt(0);
		number= number.substring(1) + " ";
		int times= 1;
	 
		for(char actual: number.toCharArray()){
			if(actual != repeat){
				result.append(times +""+ repeat);
				times= 1;
				repeat= actual;
			}else{
				times+= 1;
			}
		}
		return result.toString();
	}

}
