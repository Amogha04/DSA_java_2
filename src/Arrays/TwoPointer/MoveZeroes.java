package Arrays.TwoPointer;

import java.util.Arrays;

/*
Given an integer array nums, move all the 0's to the end of the array
while maintaining the relative order of the non-zero elements.
You must do this in-place without making a copy of the array.
Return type: void (modify the array directly).

--------------------------------------------------

Example 1
Input  : nums = [0,1,0,3,12]
Output : [1,3,12,0,0]

Explanation:
All non-zero elements (1,3,12) stay in the same order,
and all zeros are moved to the end.
 */
public class MoveZeroes {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        moveZeroes(arr);
        System.out.println("Array after zeroes are moved :" + Arrays.toString(arr));
    }

    private static void moveZeroes(int[] arr) {
        int slow = 0;
        int fast = 0;
        while (fast < arr.length) {
            if (arr[fast] == 0) {
                fast++;
            }else {
                arr[slow] = arr[fast];
                slow++;
                fast++;
            }
        }
        while (slow < arr.length){
            arr[slow] = 0;
            slow++;
        }
    }
}
//Time : O(n)
//Space : O(1)