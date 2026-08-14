package interviewDB;

public class BookEndings2 {
	
	public BookEndings2() {
		// TODO Auto-generated constructor stub
	}
	
	private static int findEnding(int[] endings, int[][] choices, int option) {
		
		
		
		
		return 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] endings = {6, 15, 21, 30};
		int[][] choices = {{3, 14, 2}};
		System.out.println(findEnding(endings, choices, 1) );
		
		System.out.println(findEnding(endings, choices, 1) );
	}
		

}

/**
You really love this book and so you decide to read all the story sequences. You notice that you are reading some pages more than others. You want to find out which page you read the most often when you read every storyline.

You set some rules for your reading to avoid repeating pages too often. These rules are:

All storylines start at page 1.
In one storyline you will never make the same choice twice (you can choose the other option)
If you reach a choice where you've already made both choices, this doesn't count as a valid storyline (all storylines conclude at an ending).
Given a list of endings and a list of the choices with destinations, return the page which was read the most often and how many times it was read. If multiple pages were read the same number of times, return any of them. If there are no valid storylines, return -1 or None.

Example:

endings_1 = [5, 10]  
choices1_1 = [[3, 7, 9], [9, 10, 8], [9, 10, 8]]
Paths:

1->2->3(choice)->7->8->9(choice)->10(ending)  
      |                 |  
      |                 8->9(choice, can't repeat 8)->10  
      |
      9(choice)->10(ending)  
      |  
      8->9(choice, can't repeat 8)->10  
All Storylines:

1->2->3->7->8->9->10  
1->2->3->7->8->9->8->9->10  
1->2->3->9->10  
1->2->3->9->8->9->10  
Page reads:

(1:4), (2:4), (3:4), (4:0), (5:0), (6:0), (7:2), (8:4), (9:6), (10:4)
Page with most reads = Page: 9, Reads: 6 (outputs can be in any format)
  
  
 */
