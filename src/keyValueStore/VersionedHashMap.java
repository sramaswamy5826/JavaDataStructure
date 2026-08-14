package keyValueStore;

/**
 * VersionedHashMap (time-travel key-value store)
Design and implement a data structure VersionedHashMap<K, V> backed by a hash map that supports retrieving the latest value for a key as of a given timestamp, and creating a frozen snapshot at a timestamp.

Requirements
Implement the following methods:

long put(K key, V value) 
Store value for key. Return a timestamp representing when this write happened.

V get(K key) 
Return the latest value currently associated with key. If key has never been set, return null .

V get(K key, long timestamp)
Return the value associated with key as of timestamp (i.e., the value written with the greatest write-timestamp t such that t <= timestamp ).
If there is no write for key at or before timestamp , return null .

Map<K, V> freeze(long timestamp)
Return a plain (non-versioned) hash map representing a snapshot of the entire map as of timestamp.
The returned map should contain, for each key that existed at or before timestamp, exactly its latest value as of timestamp .

Notes / Assumptions to clarify during implementation
Timestamps returned by put are comparable and strictly increasing for successive put calls (e.g., an internal counter, or millisecond time if guaranteed monotonic in your environment).

freeze(timestamp) should not be affected by future put operations.
Ignore deletion unless you choose to support it (not required).
Example (one possible behavior)
If operations occur at timestamps 1, 2, 3:

put("a", 10) -> 1
put("a", 20) -> 2
put("b", 7) -> 3
Then:
get("a", 1) == 10
get("a", 2) == 20
get("a", 100) == 20
freeze(2) returns { "a": 20 }
freeze(3) returns { "a": 20, "b": 7 }

Define any additional constraints (expected time/space complexity, concurrency expectations) if needed.
 */
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class VersionedHashMap<K, V> {

	private static class Entry<V>{
		long timeStamp;
		V value;
		
		Entry(long timeStamp, V value){
			this.timeStamp = timeStamp;
			this.value = value;
		}
	}
	
	private Map<K, List<Entry<V>>> store;
	private long currentTimeStamp; 
	
	public VersionedHashMap() {
		store = new HashMap<>();
		currentTimeStamp = 0L;
	}	
	
	public long put(K key, V value) {
		currentTimeStamp++;
		store.computeIfAbsent(key, k-> new ArrayList<>()).add(new Entry<>(currentTimeStamp, value));
		return currentTimeStamp;
	}
	
	public V get(K key) {
		List<Entry<V>> history = store.get(key);
		if (history ==null || history.isEmpty()) return null;
		return history.getLast().value;		
	}	
	
	public V get(K key, long timeStamp) {
		List<Entry<V>> history = store.get(key);
		if (history ==null || history.isEmpty()) return null;
		
		//binary search		
		return getValueAtTimeStamp(history, timeStamp);
	}
	
	public Map<K, V> freeze(long timeStamp){
		Map<K, V> snapShot = new HashMap<>();
		
		for (Map.Entry<K, List<Entry<V>>> entries : store.entrySet()) {
			List<Entry<V>> history = entries.getValue();
			K key = entries.getKey();			
			V value = getValueAtTimeStamp(history, timeStamp);
			if (value!=null) {
				snapShot.put(key, value);
			}
		}
		return snapShot;
	}
	
	private V getValueAtTimeStamp(List<Entry<V>> history, long timeStamp) {
		//binary search
		int left = 0, right = history.size()-1;
				
		V result = null;
		while(left<=right) {
			int mid = left + (right-left)/2;
			Entry<V> entry = history.get(mid);
					
			if (entry.timeStamp == timeStamp) {
				return entry.value;
			}else if (entry.timeStamp < timeStamp){
				result = entry.value;
				left = mid+1;
			}else {
				right = mid-1;
			}
		}
		return result;
	}
	
	public static void main(String[] args) {		
		 VersionedHashMap<String, Integer> map = new VersionedHashMap<>();

	        long t1 = map.put("a", 10);   //a->(10-1)
	        long t2 = map.put("a", 20); //a->(10-1), (20-2)
	        long t3 = map.put("b", 7);  //b->(7-3)

	        System.out.println("t1 = " + t1); // 1
	        System.out.println("t2 = " + t2); // 2
	        System.out.println("t3 = " + t3); // 3

	        System.out.println("get(a) = " + map.get("a"));          // 20
	        System.out.println("get(a, 1) = " + map.get("a", 1));    // 10
	        System.out.println("get(a, 2) = " + map.get("a", 2));    // 20
	        System.out.println("get(a, 100) = " + map.get("a", 100));// 20
	        System.out.println("get(b, 2) = " + map.get("b", 2));    // null
	        System.out.println("get(c) = " + map.get("c"));          // null

	        Map<String, Integer> snap2 = map.freeze(2);
	        Map<String, Integer> snap3 = map.freeze(3);

	        System.out.println("freeze(2) = " + snap2); // {a=20}
	        System.out.println("freeze(3) = " + snap3); // {a=20, b=7}

	        // prove snapshot is frozen
	        map.put("a", 99);
	        System.out.println("after new put, current get(a) = " + map.get("a")); // 99
	        System.out.println("old freeze(2) still = " + snap2); // still {a=20}
	        System.out.println("old freeze(3) still = " + snap3); // still {a=20, b=7}
	}

}
