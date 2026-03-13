package Arrays.MultiVariableTracking;
/*
Given an integer array, return the third distinct maximum number.
If the third maximum does not exist, return the maximum number.
 */
public class thirdMax {
    public static void main(String[] args) {
        int[] arr = {2,2,3,1};
        System.out.println("Third maximum element is: " + ThirdMax(arr));
    }

    private static int ThirdMax(int[] arr) {
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;
        //If arr contains Integer.MIN_VALUE , avoid ambiguity

        for (int j : arr) {
            if(j == first || j == second || j == third){
                continue;
            }// Skip duplicates
            if (j > first) {
                third = second;
                second = first;
                first = j;
            } else if (j > second) {
                third = second;
                second = j;
            } else if (j > third) {
                third = j;
            }
        }
        if(third == Long.MIN_VALUE){
            return (int)first;
        }
        return (int)third;
    }
}
//Time : O(n)
//Space : O(1)

/* Similar pattern in :
Top K elements
Kth largest element
Leaderboard problems
Streaming data problems
 */