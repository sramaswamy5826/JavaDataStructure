package keyValueStore;

import java.util.*;

/**
 * https://jojozhuang.github.io/algorithm/problem-versioned-key-value-store/
 * 
 * You are to build a simple key‐value store for storing integers (keys are strings, values are integers) and a global version (integer). 
 * You will not persist data to disk. You will store the data in memory.
 * The version number is an integer that increases monotonically. Every time any key is written with a value, the version number is increased.
 * The first write is version number 1 . 
 * The second write is version number 2 , 
 * and so on. Assume that all inputs are case sensitive

	The store supports three operations:
	PUT(key, value): Set the key name to the value, returns the version number of this write. Key strings will not contain spaces.
	GET(key): Get the value mapped to the key with the latest version number.
	GET(key, version number): Get the value mapped to the key at the time of the version number. 
	If the version number has not yet been recorded, return the most recent value for the key
	
	Output Format:
	PUT(key, value): Print out the version number, the key and the value in format PUT(#<version number>) <key> = <value> .
	GET(key): Print out the key and the last value of the key in format GET <key> = <value>, or <NULL> if that key has never been set.
	GET(key, version number): Print out the key, the version number and the value in format GET <key>(#version) = <value>, or <NULL> if that key was not set at that time.

	Solution: 
	Steps 1: Time-based/versioned key-value store
	Step2: Req, given above
		Edge cases: 
		1. no key -> return null,
		2. version too large ->return latest
		3. version small -> return null;
 * 	In summary supports historical reads.
 * 	step3: challenges - finding latest version <=target version efficiently
 * 	step4: Data structure
 * 			choice1:Map<String, List<(version, value)>> 
 * 			versions are monotonically increasing
 * 			sorted automatically
 * 			can do binary search
 * 			choice2:Map<String, TreeMap<Integer, Integer>>
 * 			if versions are not ordered we can use TreeMap with floorEntry()
 * 	
 *  ** Tradeoff: List vs TreeMap
		Approach				PUT			GET(version)	When to use
		List + Binary Search	O(1)		O(log n)		Versions are ordered
		TreeMap					O(log n)	O(log n)		Versions unordered
		
		In this case list_binary search would be ideal implementation since the versions are ordered, incremented monotonically
 */
public class VersionedKeyValueStore {
	static Map<String, TreeMap<Integer, Integer>> map = new HashMap<>();
	static private int currentVersion = 0;

	public VersionedKeyValueStore() {		
	}
	
	public static int put(String key, int value) {
		currentVersion++;
		map.computeIfAbsent(key, k-> new TreeMap<>()).put(currentVersion, value);
		return currentVersion;
	}
	
	//Return the value of last version
	public static Integer get(String key) {
		TreeMap<Integer, Integer> treeMap = map.get(key);
		return treeMap == null ? null : treeMap.lastEntry().getValue();
	}
	
	//return the value of specific version if present else closet previous 
	public static Integer get(String key, int version) {
		TreeMap<Integer, Integer> treeMap = map.get(key);
		if (treeMap == null) return null;
			
		Integer value = treeMap.get(version);
		
		if(value == null) {
			//find the largest smaller version
			//using floorEntry since it is given version inclusive
			//lowerEntry is exclusive of version
			Map.Entry<Integer, Integer> entry = treeMap.floorEntry(version);
			value = (entry == null ? null:entry.getValue());
		}
		
		return value;
	}
	

	private static void printPut(String key, int value) {
		int version = put(key, value);
        System.out.println("PUT(#" + version + ") " + key + " = " + value);
	}
	 
	private static void printGet(String key) {
		Integer val = get(key);
        if (val == null) {
            System.out.println("GET " + key + " = <NULL>");
        } else {
            System.out.println("GET " + key + " = " + val);
        }
	}
	
	private static void printGet(String key, int version) {
		Integer val = get(key, version);
        if (val == null) {
            System.out.println("GET " + key + "(#" + version + ") = <NULL>");
        } else {
            System.out.println("GET " + key + "(#" + version + ") = " + val);
        }
	} 

	public static void main(String[] args) {		
		
		printPut("key1", 5); // key 1-> (5-1)
		printPut("key2", 6); // key2 -> (6-1)
		
		printGet("key1");	//	5
		printGet("key1", 1); // 5
		printGet("key2", 2); // 6
		
		printPut("key1", 7); // key1 -> (5-1),(7-3)
		
		printGet("key1", 1); // 5		
		printGet("key1", 2); // 5
		printGet("key1", 3); // 7
		 
		printGet("key4"); // NULL
		printGet("key1", 4); // 7
	}		

}
