package Arrays.SlidingWindow;
/*
PROBLEM: Longest Repeating Character Replacement

Given a string s and an integer k, you can replace at most k characters
in the string to make all characters in a substring the same.

Return the length of the longest such substring.
--------------------------------------------------
Example 1
Input  : s = "ABAB", k = 2
Output : 4

Explanation:
Replace both 'A' or both 'B' → "AAAA" or "BBBB"
--------------------------------------------------
Example 2
Input  : s = "AABABBA", k = 1
Output : 4

Explanation:
Replace one 'B' → "AAAA" (substring "AABA")
*/
public class maxSubString_K {
    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;
        System.out.println("Longest Repeating Character Replacement with k :" + k + " is "+maxLengthSubString(s,k));
    }

    private static int maxLengthSubString(String s, int k) {
        int left = 0;
        int maxLength = 0;
        int right = 0;
        int maxFreq = 0;
        int[] freq = new int[26];
        while (right < s.length()){
            char ch = s.charAt(right);
            freq[ch - 'A']++;
            maxFreq = Math.max(maxFreq,freq[ch - 'A']);
            if(right - left + 1 - maxFreq > k){
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength,right - left + 1);
            right++;
        }
        return maxLength;
    }
}
//We may overestimate window validity,
//but we never miss the correct maximum.
/*
If asked:
Why don’t we decrease maxFreq?
Answer:
Because even if maxFreq becomes stale,
 it only causes us to allow slightly larger windows temporarily,
  but it never affects the correctness of the maximum length.
 */
//Time  : O(n)
//Space : O(1)