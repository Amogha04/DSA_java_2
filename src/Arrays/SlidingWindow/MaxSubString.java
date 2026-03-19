package Arrays.SlidingWindow;

import java.util.HashSet;
import java.util.Set;

/*
PROBLEM: Longest Substring Without Repeating Characters

Given a string s, find the length of the longest substring
without repeating characters.

--------------------------------------------------

Example 1
Input  : s = "abcabcbb"
Output : 3
Explanation: "abc"

Key Rule (VERY IMPORTANT)
Expand → right++
If invalid (duplicate) → shrink → left++

 */
public class MaxSubString {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println("Maximum substring length is :" + CountMaxSubString(s));
    }

    private static int CountMaxSubString(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        int right = 0;
        while (right < s.length()){
            char ch = s.charAt(right);
            //handle duplicate
            while (set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
            }
            //add character
            set.add(ch);
            //update max length
            maxLength = Math.max(maxLength,right - left + 1);
            right++;
        }
        return maxLength;
    }
}
//Time  : O(n)
//Space : O(1) or O(n)