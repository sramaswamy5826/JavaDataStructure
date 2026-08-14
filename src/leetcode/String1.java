package leetcode;

import java.util.*;

public class String1 {

	public String1() {
		
	}
	
	public static String stringProcessing(String str, List<Integer> numbers) {
		StringBuilder result=new StringBuilder();		
		int sum_sofar=0; 			
		int i=0;
		while(sum_sofar<=20 && i<str.length()) {
			result.append(str.charAt(i)=='z' ? 'a': (char)(str.charAt(i)+1));
			sum_sofar+=(int)Math.round(numbers.get(i)/2);
			i++;			
		}
		result.reverse();
		String remainingNum = numbers.subList(i, numbers.size()).toString();		
		result.append(" "+remainingNum.substring(1, remainingNum.length()-2));
				
		return result.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30, 50, 100));
		System.out.println(stringProcessing("books", numbers) );
	}

}
