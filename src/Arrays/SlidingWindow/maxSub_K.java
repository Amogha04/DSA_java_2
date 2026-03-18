package Arrays.SlidingWindow;
/*
PROBLEM: Maximum Sum Subarray of Size K
Given an integer array nums and an integer k,
find the maximum sum of any contiguous subarray of size k.
--------------------------------------------------
Example 1
Input:
nums = [2,1,5,1,3,2]
k = 3

Output:
9
Explanation:
Subarrays of size 3:
[2,1,5] → sum = 8
[1,5,1] → sum = 7
[5,1,3] → sum = 9  ← maximum
[1,3,2] → sum = 6
*/

public class maxSub_K {
    public static void main(String[] args) {
        int[] nums = {2,1,5,1,3,2};
        int k = 3;
        System.out.println("Maximum subarray sum with size " + k +" is :"+ maxSubArraySum(nums,k));
    }

    private static int maxSubArraySum(int[] nums, int k) {
        int max = Integer.MIN_VALUE;
        int left = 0;
        int right = k - 1;
        int sum = 0;
        for (int i = 0;i < k;i++){
            sum+= nums[i];
        }
        while (right < nums.length - 1){
            max = Math.max(max,sum);
            sum = sum - nums[left] + nums[right + 1];
            left++;
            right++;
        }
        max = Math.max(max, sum);//Check the sum for the last window
        return max;
    }
}
//Time  : O(n)
//Space : O(1)