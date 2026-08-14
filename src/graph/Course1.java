package graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Course1 {

	public Course1() {
	}
	
	public boolean canFinish(int numOfCourses, int[][] prerequisities) {
		//initialize graph
		List<List<Integer>> adj = new ArrayList<>(numOfCourses);
		int[] indegree = new int[numOfCourses];
		
		for (int i=0; i<numOfCourses; i++) {
			adj.add(new ArrayList<>());
		}
		
		for (int[] preReq : prerequisities) {
			int course = preReq[0];
			int preCourse = preReq[1];			
			adj.get(preCourse).add(course);
			indegree[course]++;			
		}
		
		//traverse the neighbors
		Queue<Integer> queue = new LinkedList<>();
		//push nodes in indegree = 0 to the queue to start the process
		for (int i=0; i<indegree.length; i++) {
			if (indegree[i] == 0) {
				queue.offer(i);
			}
		}
		
		//start the process
		ArrayList<Integer> visited = new ArrayList<>();
		while(!queue.isEmpty()) {
			int node = queue.poll();
			visited.add(node);
			
			for (int neighbor : adj.get(node)) {
				//remove the edge from node->neighbor
				//reduce the indegree on neigbor
				indegree[neighbor]--;
				if (indegree[neighbor]==0) {
					queue.offer(neighbor);
				}
			}
		}
		
		return (visited.size() == numOfCourses);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
