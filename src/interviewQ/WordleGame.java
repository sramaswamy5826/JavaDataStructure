package interviewQ;

public class WordleGame {

	public WordleGame() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	}

}
/*
Question : Wordle Game Implementation

You are tasked with implementing the Wordle game. Your goal is to create a  method
 that takes a guess and the correct answer as input and returns the result based on the following rules.

Use '1' to indicate that a letter appears in the correct position. Use '0' to indicate that a letter exists in the answer but is in a different position. Use '.' to indicate that the letter does not appear in the answer.

Example
If the correct answer is "apple", then for the guess "table", the result should be ".0.11". The letters 't' and 'l' do not exist in the answer, 'a' is in the wrong position, and 'e' is in the correct position. For the guess "cloth", the result should be ".0...". The letters 'c' and 'l' are in the wrong positions, while 'a', 'p', and 'e' do not appear in the answer.

Your task is to implement the wordle_guess function.

-- Given s1 and s2, check if characters in s2 in s1
1. if character in s2 doesn't exist in s1 we say '.' in output s3
2. if the char in s2 exists in s1 in current position place a 1 in output s3
3. if the char in s2 exists in s1 in another position place a 0 in output s3

*/
