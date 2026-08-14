package heap;

public class MaxHeap<T extends Comparable> extends Heap<T>{
		
	public MaxHeap(Class<T> clazz) {
		super(clazz);
	}
	
	public MaxHeap(Class<T> clazz, int size) {
		super (clazz, size);		
	}	

	@Override
    protected void siftDown(int index) {
        int leftIndex = getLeftChildIndex(index);
        int rightIndex = getRightChildIndex(index);

        // Find the minimum of the left and right child elements.
        int largerIndex = -1;
        if (leftIndex != -1 && rightIndex != -1) {
            largerIndex = getElementAtIndex(leftIndex).compareTo(getElementAtIndex(rightIndex)) > 0
                    ? leftIndex : rightIndex;
        } else if (leftIndex != -1) {
            largerIndex = leftIndex;
        } else if (rightIndex != -1) {
            largerIndex = rightIndex;
        }

        // If the left and right child do not exist stop sifting down.
        if (largerIndex == -1) {
            return;
        }

        // Compare the smaller child with the current index to see if a swap
        // and further sift down is needed.
        if (getElementAtIndex(largerIndex).compareTo(getElementAtIndex(index)) > 0) {
            swap(largerIndex, index);
            siftDown(largerIndex);
        }
    }
	
	@Override
	//processing of moving it up 
	protected void siftUp(int index) {
		int  parentIndex = getParentIndex(index);
		if (parentIndex!=-1 && getElementAtIndex(index).compareTo(getElementAtIndex(parentIndex)) > 0) {
			swap(index, parentIndex);
			siftUp(parentIndex);
		}
	}
	
	public static void main(String[] args) throws Exception{
		MaxHeap<Integer> minHeap = new MaxHeap<Integer>(Integer.class);
		
		minHeap.insert(9);
		minHeap.insert(4);
		minHeap.insert(17);
		minHeap.printHeapArray();
		minHeap.insert(6);
		minHeap.printHeapArray();
		
		minHeap.insert(100);
		minHeap.insert(20);	
		minHeap.insert(2);
		minHeap.insert(1);
		minHeap.printHeapArray();
		minHeap.insert(5);
		minHeap.insert(3);
		minHeap.printHeapArray();
		
		minHeap.removeHighestPriority();
		minHeap.printHeapArray();
		minHeap.removeHighestPriority();
		minHeap.printHeapArray();
		
	}
}
