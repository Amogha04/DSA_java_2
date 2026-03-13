package Arrays.LinearScan;
/* Given an integer array arr, find the maximum difference:
arr[j] - arr[i]
such that j > i
 */
public class maxDiff {
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        System.out.println("Maximum difference is :" + maxDifference(arr));
    }

    private static int maxDifference(int[] arr) {
        int minSoFar = arr[0];
        int maxProfit = 0;

        int profit;
        for (int j : arr) {
            profit = j - minSoFar;
            maxProfit = Math.max(maxProfit, profit);
            minSoFar = Math.min(minSoFar, j);
        }
        return maxProfit;
    }
}
//Time : O(n)
//Space : O(1)

/* Similar idea used in :
Best Time to Buy and Sell Stock
Maximum difference
Maximum profit

The pattern is:
track the best candidate so far
update answer using current element
 */