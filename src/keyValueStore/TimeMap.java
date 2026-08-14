package keyValueStore;

import java.util.*;

/**
 * https://algomaster.io/learn/dsa/time-based-key-value-store
 * 
 * Design a time-based key-value data structure that can store multiple values for the same key at different time stamps and 
 * retrieve the key's value at a certain timestamp.
 * Implement the TimeMap class:

	TimeMap() Initializes the object of the data structure.
	void set(String key, String value, int timestamp) Stores the key key with the value value at the given time timestamp.
	String get(String key, int timestamp) Returns a value such that set was called previously, with timestamp_prev <= timestamp. 
	If there are multiple such values, it returns the value associated with the largest timestamp_prev. 
	If there are no values, it returns the empty string "".
 * 
 * Solutions: 
 * 
 */
public class TimeMap {
	
	private static class Entry{
		int timestamp;
		String value;
		
		Entry(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
	}

	private final Map<String, List<Entry>> map;
	public TimeMap() {
		map = new HashMap<>();
	}
	
	public void set(String key, String value, int timestamp) {
		map.computeIfAbsent(key, k->new ArrayList<>()).add(new Entry(timestamp, value));
	}
	
	public String get(String key, int timestamp) {
		//return  latest value at or before that time
		List<Entry> list = map.get(key);
		if ( list == null || list.isEmpty()) {
			return "";
		}
		
		//binary search to find the value
		int left = 0;
		int right = list.size()-1;
		
		String result = "";
		while(left <= right) {
			int mid = left+(right-left)/2;
			
			if (list.get(mid).timestamp <= timestamp){
				result = list.get(mid).value;
				left = mid+1;
			}else {
				right = mid-1;
			}
		}
		return result;
	}

	public static void main(String[] args) {
		TimeMap timeMap  =new TimeMap();
		
		timeMap.set("foo", "bar", 1);
		timeMap.set("foo", "bar", 3);
		
		 System.out.println(timeMap.get("foo", 1)); // bar
	     System.out.println(timeMap.get("foo", 3)); // bar
	        
	     timeMap.set("foo", "bar2", 4);
	     
	     System.out.println(timeMap.get("foo", 4)); // bar2
	     System.out.println(timeMap.get("foo", 5)); // bar2
	        
	     timeMap.set("foo", "bar2", 6);
	     timeMap.set("foo", "", 0);
		
		
	}

}
