package Arrays.TwoPointer;

import java.util.Arrays;

/*
Remove all occurrences of val in-place and return the number of remaining elements.
Example:
nums = [3,2,2,3]
val = 3
Valid result:
[2,2,_,_]
return 2
We only care about the first k elements.
 */
public class RemoveElement {
    public static void main(String[] args) {
        int[] nums = {3,2,2,3};
        int val = 3;
        System.out.println("Number of elements without val is/are :" + removeEle(nums,val));
    }

    private static int removeEle(int[] nums,int val) {
        int slow = 0;
        int fast = 0;
        while (fast < nums.length){
            if(nums[fast] == val){
                fast++;
            }else {
                nums[slow] = nums[fast];
                slow++;
                fast++;
            }
        }
        return slow;
    }
}
//Time : O(n)
//Space : O(1)
