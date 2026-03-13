package Arrays.LinearScan;
/* Given an integer array nums, find the pivot index.
The pivot index is the index where:
sum of elements on the left
=
sum of elements on the right

Key Idea:
rightSum = totalSum - leftSum - arr[i]
rightSum == leftSum ?
leftSum += arr[i]
 */
public class findPivot {
    public static void main(String[] args) {
        int[] arr = {1, 7, 3, 6, 5, 6};
        System.out.println("Pivot index is: " + pivotIndex(arr));
    }

    static int pivotIndex(int[] arr) {
        int totalSum = 0;
        for (int num : arr)
            totalSum += num;

        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {

            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum)
                return i;

            leftSum += arr[i];
        }
        return -1;
    }
}
//Time : O(n)
//Space : O(1)

/* Same idea appears in :
Pivot index
Equilibrium index
Subarray sum problems
Prefix sum problems
 */