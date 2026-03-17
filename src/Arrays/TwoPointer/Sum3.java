package Arrays.TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Given an integer array nums, return all the unique triplets
[nums[i], nums[j], nums[k]] such that:

    nums[i] + nums[j] + nums[k] == 0
    i != j, i != k, j != k

The solution set must not contain duplicate triplets.

--------------------------------------------------
Input:
nums = [-1,0,1,2,-1,-4]
Output:
[[-1,-1,2],[-1,0,1]]
Explanation:
Triplets that sum to zero:
(-1) + (-1) + 2 = 0
(-1) + 0 + 1 = 0
Even though -1 appears twice in the array, the triplet
[-1,-1,2] should only appear once in the result.
Key Idea

1. Sort the array.
2. Fix the first element using a loop.
3. Use two pointers (left and right) to find the remaining two numbers.
4. Skip duplicate elements to avoid repeated triplets.
 */
public class Sum3 {
    public static void main(String[] args) {
       int[] nums = {-1,0,1,2,-1,-4};
        System.out.println("Triplets :" + _3Sum(nums));
    }

    private static List<List<Integer>> _3Sum(int[] nums) {
         List<List<Integer>> list = new ArrayList<>();
         Arrays.sort(nums);
         int i;
         int left;
         int right;
         for (i = 0;i < nums.length - 2;i++){
             if(i > 0 && nums[i] == nums[i - 1]){
                 continue;
             }
             left = i + 1;
             right = nums.length - 1;
             while (left < right){
                 int sum = nums[i] + nums[left] + nums[right];
                 if(sum == 0){
                     list.add(Arrays.asList(nums[i],nums[left],nums[right]));
                     left++;
                     right--;
                     while (left < right && nums[left] == nums[left - 1]){
                         left++;
                     }
                     while (left < right && nums[right] == nums[right + 1]){
                         right--;
                     }
                 }
                 else if(sum < 0){
                     left++;
                 }else right--;
             }
         }
         return list;
    }
}
//Time  : O(n²)
//Space : O(1) extra space (excluding result list)