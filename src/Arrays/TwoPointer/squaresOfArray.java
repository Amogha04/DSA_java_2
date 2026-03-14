package Arrays.TwoPointer;

import java.util.Arrays;

/*
You are given a sorted array (ascending order), but it may contain negative numbers.
Example:
nums = [-7, -3, -1, 4, 8, 12]
If we square each element:
49, 9, 1, 16, 64, 144
Goal: return the squares in sorted order
[1, 9, 16, 49, 64, 144]
Think First (Key Insight)
The array is sorted by value, but not by absolute value.
Example:
-7  -3  -1  4  8  12
The largest square will come from:
the most negative number OR
the largest positive number
In other words:
👉 The largest square is at either start or at the end of the array.
This is the same opposite-pointer idea we used in Container With Most Water.
 */
public class squaresOfArray {
    public static void main(String[] args) {
        int[] nums = {-7, -3, -1, 4, 8, 12};
        System.out.println("Sorted Squares Array :" + Arrays.toString(sortSquaresArray(nums)));
    }

    private static int[] sortSquaresArray(int[] nums) {
        int[] result = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        int i = result.length - 1;
        while (left <= right){
            if(nums[left] * nums[left] < nums[right] * nums[right]){
                result[i] = nums[right] * nums[right];
                right--;
                i--;
            }else {
                result[i] = nums[left] * nums[left];
                left++;
                i--;
            }
        }
        return result;
    }
}
// Time : O(n)
//Space : O(n)

/* This pattern is called:
Two pointers filling from the back
You'll see it again in problems like:
Merge Sorted Array
Sort Colors
Move Zeroes variations
Dutch National Flag
 */