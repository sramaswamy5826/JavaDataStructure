package leetcode;

import java.util.Arrays;

public class SubArrayMaxSumofKSize {
	
	
	public static int findMaxSumofSubArray(int k, int[] array) {
        int maxSubArraySum = 0, subArraySum = 0;

        for (int end = 0; end < array.length; end++) {
            subArraySum += array[end]; // Add the next element to the window
            // Adding the next element to calculate the subArray Sum

            // When the size of the subArray is equal to K , update
            // the max sum to the subarray Sum and forward the window
            // one element by subtracting the older element from the subArraySum
            if (end >= k - 1) {
                maxSubArraySum = Math.max(maxSubArraySum, subArraySum);
                subArraySum -= array[end - k + 1];
            }
        }
        return maxSubArraySum;
    }
	
	public static int[] largestSubarray(int[] nums, int k) {
        int length = nums.length;
        int maxIdx = 0;
        System.out.println("Window end : "+(length - k + 1));
        for ( int end = 0 ; end < length - k + 1; end++) {
            maxIdx = nums[maxIdx] > nums[end] ? maxIdx : end;
            System.out.println("Max Id: "+maxIdx);
        }
        
        int [] resultArr = new int [k];
        int counter = 0;
        for(int res = maxIdx; res < maxIdx+k; res++) {
            resultArr[counter++] = nums[res];
        }
        return resultArr;
    }
	
	
	
	public static void main(String[] args) {
		int[] exampleArray = {1,4,5,2,3};
        int k = 3;
//        System.out.println("Maximum sum of a subarray of size " + k + ": " + findMaxSumofSubArray(k, exampleArray));
        System.out.println("Maximum sum of a subarray : "+ Arrays.toString(largestSubarray(exampleArray, k)));
	}

}
