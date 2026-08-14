package leetcode;

import java.util.HashSet;
import java.util.Set;

public class LinearGame {

	public LinearGame() {
		// TODO Auto-generated constructor stub
	}
	
	private static boolean play(int[] obstacles, String instructions) {
		Set<Integer> obstacleSet = new HashSet<Integer>();
		for (int num : obstacles) {
			obstacleSet.add(num);
		}
		
		int goal = 10;
		int curr = 0;
		int dir = 1; //+1 -> right, -1-> left
		for (char ch : instructions.toCharArray()) {
			switch(ch) {
				case 'L' :
					curr--;
					dir = -1;
					break;
				case 'R' : 
					curr++;
					dir = +1;
					break;
				case 'J' :
					curr +=2*dir;
					break;				
			}
			if (curr == goal) return true;
			if (obstacleSet.contains(curr)) return false;
		}
		return false;
	}

	public static void main(String[] args) {
		 	int[] obstacles_1 = {4, 6};
		    int[] obstacles_2 = {9, 4, 2};
		    int[] obstacles_3 = {};
		    String instructions_1 = "RRRJJRRR";
		    String instructions_2 = "RRRLJ";
		    String instructions_3 = "RRRJJRRRL";
		    String instructions_4 = "RRRLRJJRRR";
		    String instructions_5 = "RRRRRRRRRR";
		    String instructions_6 = "RRJJJJ";
		    String instructions_7 = "RLRRRJJRRLLJJJLRRRJJRRR";
		    String instructions_8 = "RRRJJRLJJJRRR";
		    String instructions_9 = "R";
		    String instructions_10 = "RJJJJR";
		    String instructions_11 = "RJJRRRRR";
		    String instructions_12 = "RJJRRRJ";
		    String instructions_13 = "RJJJLJRJRJ";
		   
		   boolean result = LinearGame.play(obstacles_1, instructions_9);
		   System.out.println(result);
	}

}
