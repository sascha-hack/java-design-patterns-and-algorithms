package com.sadevio.examples;

import java.util.HashMap;

/**
 * Demonstrates manual conversion from numeric strings to integer values.
 */
public class StringToIntCast {
	
	/**
	 * Runs both string-to-integer conversion examples.
	 *
	 * @param args unused command-line arguments
	 */
	public static void main(String[] args) {
		
		
		String myNumber = "83419";
		
		int number = stringCastToInt(myNumber);
		System.out.println(number);
		
		number = convertStringToNumber(myNumber);
		System.out.println(number);
		
	}

	/**
	 * Converts a positive numeric string using a lookup table.
	 *
	 * @param number numeric string containing digits only
	 * @return integer value represented by the string
	 */
	public static int stringCastToInt(String number) {
		
		HashMap<Character,Integer> numberLookUp = new HashMap<>();
		numberLookUp.put('1', 1);
		numberLookUp.put('2', 2);
		numberLookUp.put('3', 3);
		numberLookUp.put('4', 4);
		numberLookUp.put('5', 5);
		numberLookUp.put('6', 6);
		numberLookUp.put('7', 7);
		numberLookUp.put('8', 8);
		numberLookUp.put('9', 9);
		numberLookUp.put('0', 0);
		
		int result = 0;
		int position = 0;
		int tenExpo = 1;
		
		for (int i = number.length() - 1; i >= 0; i--) {
			
			char num = number.charAt(i);
			int lookedUp = 0;
			try{
				lookedUp = numberLookUp.get(num);

			}catch (NullPointerException e){
				throw e;
			}
						
			if(position > 0){
				tenExpo = tenExpo * 10;
				result = result + ( lookedUp * tenExpo);
			}else{
				result += lookedUp;
			}
			position++;
		}

		return result;
	}
	
	/**
	 * Converts a positive numeric string by subtracting the ASCII value of zero.
	 *
	 * @param numStr numeric string containing digits only
	 * @return integer value represented by the string
	 */
	public static int convertStringToNumber(String numStr){
        
        char ch[] = numStr.toCharArray();
        int sum = 0;
        //get ascii value for zero
        int zeroAscii = (int)'0';
        for(char c:ch){
            int tmpAscii = (int)c;
            sum = (sum*10)+(tmpAscii-zeroAscii);
        }
        return sum;
    }

	/**
	 * Legacy snake-case alias kept for compatibility with older examples.
	 *
	 * @param numStr numeric string containing digits only
	 * @return integer value represented by the string
	 * @deprecated use {@link #convertStringToNumber(String)}
	 */
	@Deprecated
	public static int convert_String_To_Number(String numStr){
		return convertStringToNumber(numStr);
	}

}
