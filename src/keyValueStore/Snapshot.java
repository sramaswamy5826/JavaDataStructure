package keyValueStore;

/**
 * https://algomaster.io/learn/dsa/snapshot-array
 * 
 * Implement a SnapshotArray that supports the following interface:

	SnapshotArray(int length) initializes an array-like data structure with the given length. Initially, each element equals 0.
	void set(index, val) sets the element at the given index to be equal to val.
	int snap() takes a snapshot of the array and returns the snap_id: the total number of times we called snap() minus 1.
	int get(index, snap_id) returns the value at the given index, at the time we took the snapshot with the given snap_id.
	
	Solutions:
	1. Array with versioning /snapshot
	2. snap_id is sequential: 0, 1, 2, ...
	3. initial values are all 0
	4. total operations are at most 50000 hence full copy is too xpensive
		moreover the indices don't change between snapshots, so store only the changes
	5. Store history per index
	
	
 */

import java.util.List;
import java.util.ArrayList;

public class Snapshot {
	
	private static class Entry {
        int snapId;
        int value;

        Entry(int snapId, int value) {
            this.snapId = snapId;
            this.value = value;
        }
    }
	
	private final List<Entry>[] history;
	private int currentSnapId;	
	
	public Snapshot(int length) {
		history = new ArrayList[length];
		currentSnapId = 0;
		
		for(int i=0; i<history.length; i++) {
			history[i] = new ArrayList<>();
			history[i].add(new Entry(0, 0));
		}
	}
	
	public void set(int index, int val) {
		List<Entry> list = history[index];
		Entry last = list.getLast();
		
		//when set is called multiple times, the snapId must be only one entry
		//only when a new snapId then a new Entry is added
		if (last.snapId == currentSnapId) {
			last.value = val;
		}else {
			list.add(new Entry(currentSnapId, val));
		}
	}
	
	public int snap() {				
		return currentSnapId++;
	}
	
	public int get(int index, int snapId) {
		List<Entry> list = history[index];
		int left = 0, right = list.size()-1;
		int result = 0;
		
		while(left<right) {
			int mid = left+(right-left)/2;			
			Entry entry = list.get(mid);
			
			if (entry.snapId == snapId) {
				return entry.value;
			}else if(entry.snapId < snapId) {
				result = entry.value;
				left = mid+1;
			}else {
				right = mid-1;
			}
		}				
		return result;
	}

	public static void main(String[] args) {
		System.out.println("=== Test 1: Basic Example ===");
        Snapshot arr = new Snapshot(3);
        
        arr.set(0, 5);
        int snap0 = arr.snap(); // 0
        arr.set(0, 6);

        System.out.println("snap0 = " + snap0);                 // 0
        System.out.println("get(0, 0) = " + arr.get(0, 0));     // 5
        System.out.println("get(0, 1) = " + arr.get(0, 1));     // 6
        
        System.out.println("\n=== Test 2: Multiple sets before snap ===");
        Snapshot arr2 = new Snapshot(2);

        arr2.set(1, 3);
        arr2.set(1, 4);
        arr2.set(1, 9); // only this should matter before snap
        int snapA = arr2.snap(); // 0

        System.out.println("snapA = " + snapA);                 // 0
        System.out.println("get(1, 0) = " + arr2.get(1, 0));    // 9
        
        System.out.println("\n=== Test 3: Unchanged indices remain 0 ===");
        Snapshot arr3 = new Snapshot(5);
        int s0 = arr3.snap(); // 0
        int s1 = arr3.snap(); // 1

        System.out.println("s0 = " + s0);                       // 0
        System.out.println("s1 = " + s1);                       // 1
        System.out.println("get(3, 0) = " + arr3.get(3, 0));    // 0
        System.out.println("get(4, 1) = " + arr3.get(4, 1));    // 0

        System.out.println("\n=== Test 4: Historical correctness ===");
        Snapshot arr4 = new Snapshot(1);

        arr4.set(0, 10);
        int sA = arr4.snap(); // 0

        arr4.set(0, 20);
        int sB = arr4.snap(); // 1

        arr4.set(0, 30);
        int sC = arr4.snap(); // 2

        System.out.println("sA = " + sA + ", sB = " + sB + ", sC = " + sC);
        System.out.println("get(0, 0) = " + arr4.get(0, 0));    // 10
        System.out.println("get(0, 1) = " + arr4.get(0, 1));    // 20
        System.out.println("get(0, 2) = " + arr4.get(0, 2));    // 30

        System.out.println("\n=== Test 5: Sparse updates ===");
        Snapshot arr5 = new Snapshot(4);

        arr5.set(2, 100);
        int x0 = arr5.snap(); // 0

        arr5.set(1, 50);
        int x1 = arr5.snap(); // 1

        arr5.set(2, 200);
        int x2 = arr5.snap(); // 2

        System.out.println("get(2, 0) = " + arr5.get(2, 0));    // 100
        System.out.println("get(1, 0) = " + arr5.get(1, 0));    // 0
        System.out.println("get(1, 1) = " + arr5.get(1, 1));    // 50
        System.out.println("get(2, 1) = " + arr5.get(2, 1));    // 100
        System.out.println("get(2, 2) = " + arr5.get(2, 2));    // 200
	}

}
