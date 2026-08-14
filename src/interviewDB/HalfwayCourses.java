package interviewDB;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HalfwayCourses {
	

	public HalfwayCourses() {
		// TODO Auto-generated constructor stub
	}
	
	private static Set<String> getHalfWayCourses(List<String[]> coursePathList) {		
		
		//Step1: build adjacency matrix
		Map<String, List<String>> courseGraph = new HashMap<>();
		Map<String, Integer> indegree = new HashMap<>();
		Map<String, Integer> outdegree = new HashMap<>();
		
		for (String[] coursePath: coursePathList) {
			String start = coursePath[0];
			String end = coursePath[1];
			
			courseGraph.computeIfAbsent(start, k->new ArrayList<>()).add(end);
			courseGraph.computeIfAbsent(end, k->new ArrayList<>());
			
			//indegree - 0 - root
			indegree.put(end, indegree.getOrDefault(end, 0)+1);
			indegree.putIfAbsent(start, indegree.getOrDefault(start, 0));
			
			//outdegree - 0- leaf
			outdegree.put(start, outdegree.getOrDefault(start, 0)+1);
			outdegree.putIfAbsent(end, outdegree.getOrDefault(end, 0));			
		}
		
		//step 2:  collect roots for traversal
		List<String> roots = new ArrayList<>();
		for (String key : courseGraph.keySet()){
			if (indegree.getOrDefault(key, 0) == 0) {
				roots.add(key);
			}
		}
		
		//step 3: dfs to traverse the path, find the mid and collect in result
		Set<String> result = new HashSet<>();
		Deque<String> path = new ArrayDeque<>(); // using dequeue since have to remove the last node for recursive traversal
		//DFS - root to all leaves, also collect mid point
		for (String root : roots) {
			dfs(root, courseGraph, outdegree, path, result);
		}
		return result;
	}
	
	private static void dfs(String node, Map<String, List<String>> courseGraph, Map<String, Integer> outdegree, Deque<String> path, Set<String> result) {
		path.add(node);
		if (outdegree.getOrDefault(node, 0)== 0) {
			int len = path.size(); 
			int midIdx = (len-1)/2;
			
			String mid = getMid(path, midIdx);
			result.add(mid);
		}else {
			for (String next : courseGraph.getOrDefault(result, Collections.emptyList())){
				dfs(next, courseGraph, outdegree, path, result);
			}
		}
		path.removeLast();//go up one level to process other path
	}
	
	private static String getMid(Deque<String> path, int midIdx) {
		int i=0;
		for (String str : path) {
			if (midIdx == i) return str;
			i++;
		}
		throw new IndexOutOfBoundsException();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String[]> coursePathList1 = Arrays.asList(
				new String[]{"Logic", "COBOL"},
				new String[]{"Logic", "COBOL"},
				new String[]{"Creative Writing", "Data Structures"},
				new String[]{"Algorithms", "COBOL"},
				new String[]{"Intro to Computer Science", "Data Structures"},
				new String[]{"Logic", "Compilers"},
				new String[]{"Data Structures", "Logic"},
				new String[]{"Graphics", "Networking"},
				new String[]{"Networking", "Algorithms"},
				new String[]{"Creative Writing", "System Administration"},
				new String[]{"Databases", "System Administration"},
				new String[]{"Creative Writing", "Databases"},
				new String[]{"Intro to Computer Science", "Graphics"}
				);
		
		Set<String> midCourses = getHalfWayCourses(coursePathList1);
		System.out.println(midCourses);

		/*
		//Approach : Graph, DFS - depth traversal from root to leaf to collect all paths.
		Step1 : build adjacency matrix
		step2 : find root and leaf for traversal
				root - in-degree map
				leaf - out-degree map
		step3 : collect all root in a list for traversal for starting point
				dfs - traversal for every item in the list
						end condition  - if the node is outdegree == 0
											-calculate the midIdx = (len-1)/2;
											-iterate the queue to find the midIdx
											colllect the result in list
										else
											get the neighbors for the node and traverse
						
				
		
		
		Build adjacency matrix		
		Logic ->  COBOL, Compilers
		COBOL -> null
		DATA STRUCTURE ->  ALGORITHM, Logic
		ALGORITHM -> COBOL
		Creative Writing -> Data Structures, Databases
		Intro to Computer Science -> Data Structures, Graphics
		Compilers-> null
		Graphics -> Networking
		Networking-> Algorithms
		System Administration-> null
		Databases-> System Administration
		*/
	}

}
