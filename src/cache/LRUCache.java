package cache;

/**
 * 	Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.

	Implement the LRUCache class:

	LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
	int get(int key) Return the value of the key if the key exists, otherwise return -1.
	void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-value pair to the cache. If the number of keys exceeds the capacity from this operation, evict the least recently used key.
	The functions get and put must each run in O(1) average time complexity.
	
	Constraints:
	1 <= capacity <= 3000
	0 <= key <= 10^4
	0 <= value <= 10^5
	At most 2 * 10^5 calls will be made to get and put.
	
	Solution:
	HashMap with Doubly LinkedList
	Ordering :
		head- MRU
		tail - LRU
	1. get - move node to the head
	2. put - insert/update at head
	3. when capacity exceed remove from the tail
	
 */

import java.util.Map;
import java.util.HashMap;

public class LRUCache {
	
	private static class Node{
		int key;
		int value;
		Node prev;
		Node next;
		
		public Node(int key, int value) {
			this.key = key;
			this.value = value;
		}		
	}

	
	private final Map<Integer, Node> cache;
	private final Node head;
	private final Node tail;
	
	private final int capacity;

	public LRUCache(int capacity) {
		this.capacity = capacity;
		this.cache = new HashMap<>();
		
		this.head = new Node(-1, -1);
		this.tail = new Node(-1, -1);
		
		head.next = tail;
		tail.prev = head;
	}
	
	public void put(int key, int value) {
		Node node = cache.get(key);
		
		if (node!=null) {
			node.value = value;
			remove(node);
			addToFront(node);
			return;
		}
		
		if (cache.size() == capacity) {
			Node lru = tail.prev;
			remove(lru);
			cache.remove(lru.key);
		}
		
		//insert new node to front 
		Node newNode = new Node(key, value);
		addToFront(newNode);
		cache.put(key, newNode);
	}
	
	public int get(int key) {
		Node node = cache.get(key);
		if (node == null) {
			return -1;
		}
		
		remove(node);
		addToFront(node);
		return node.value;
	}
	
	private void remove(Node node) {
		node.prev.next = node.next;
		node.next.prev = node.prev;
	}
	
	private void addToFront(Node node) {
		node.next = head.next;
		node.prev = head;
		
		head.next.prev = node;
		head.next = node;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
