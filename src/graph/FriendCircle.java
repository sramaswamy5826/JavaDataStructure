package graph;

public class FriendCircle {

	/**
	 *Find all the people on FB that are in user's friend Circle.
	 *Let's assume there are n users on FB. And relationship between 
	 *n people is represented as nxn matrix. 
	 */
	public FriendCircle() {
		
	}
	
	private static int friendCircles(boolean[][] friends, int n) {
		if (n==0) return 0;
		
		int numCircles = 0;
		boolean visited[] = new boolean[n];
		
		for (int i=0; i<n; i++) {
			if (!visited[i]) {
				visited[i] = true;
				dfs(friends, n, visited, i);//find all friends recursively
				numCircles++;
			}			
		}
		return numCircles;
	}

	private static void dfs(boolean[][] friends, int n, boolean[] visited, int v) {
		for (int i=0; i<n; i++) {
			if (friends[v][i]==true && !visited[i] && i!=v /*//not friend with itself*/) {
				visited[i] = true;
				dfs(friends, n, visited, i);
			}
		}
	}
	
	public static void main(String[] args) {		
		int n=4;
		boolean[][] friends = {
								{true, true, false, false},
								{true, true, false, false},
								{true, false, true, true},
								{false, true, true, true},
								};		
		int result = friendCircles(friends, n);
		System.out.println("Total friend circle: "+result);
	}

}
