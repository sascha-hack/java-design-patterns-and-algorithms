package com.sadevio.examples;

import java.util.LinkedList;
import java.util.Stack;

/**
 * Validates whether bracket characters are correctly nested and closed.
 */
public class BracketsBalanced {

	
	/**
	 * Runs sample balanced-bracket checks.
	 *
	 * @param args unused command-line arguments
	 */
	public static void main(String[] args) {


		LinkedList<String> list = new LinkedList<String>();
		list.add("{[()]}");
		list.add("{[(])}");
		list.add("{{[[(())]]}}");
		
        while(!list.isEmpty()){
            
        	if(isBalanced(list.pop())){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
        
    }
    
    /**
     * Checks whether all supported opening brackets are closed in the correct order.
     *
     * @param str expression containing bracket characters
     * @return {@code true} when brackets are balanced
     */
    public static boolean isBalanced(String str){
        
        if (str.isEmpty())
        return true;

        Stack<Character> stack = new Stack<Character>();
        
        for (int i = 0; i < str.length(); i++)
        {
            char current = str.charAt(i);
            
            if (current == '{' || current == '(' || current == '[')
            {
                stack.push(current);
            }


            if (current == '}' || current == ')' || current == ']')
            {
                if (stack.isEmpty())
                    return false;
                
                char last = stack.peek();
                if (current == '}' && last == '{' || current == ')' && last == '(' || current == ']' && last == '['){
                    stack.pop();
                }
                else{
                    return false;
                }
                   
            }

        }

        return stack.isEmpty();
        
    }
    
}
