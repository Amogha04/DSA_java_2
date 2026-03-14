package Arrays.TwoPointer;

import java.util.Arrays;

/*
You are given a sorted array.
Find two numbers whose sum equals the target.
Return their indices.
Example:
arr = [1,2,3,4,6]
target = 6
Output : [1,3]
If no solution exists return [-1,-1]
 */
public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,6};
        int target = 6;
        System.out.println("Two indices which add up to given target are :" + Arrays.toString(TwoSumSorted(arr,target)));
    }

    private static int[] TwoSumSorted(int[] arr, int target) {
        if(arr == null || arr.length < 2)
            return new int[]{-1,-1};

        int left = 0;
        int right = arr.length - 1;
        int sum;
        while (left < right){
            sum = arr[left] + arr[right];
            if(sum > target){
                right--;
            }else if (sum < target){
                left++;
            }else return new int[]{left,right};
        }
        return new int[]{-1,-1};
    }
}
//Time  : O(n)
//Space : O(1)

/* Similar pattern in :
Two Sum II
Container With Most Water
3Sum
4Sum
Valid Palindrome
Squares of Sorted Array
 */