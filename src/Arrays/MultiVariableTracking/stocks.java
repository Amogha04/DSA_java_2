package Arrays.MultiVariableTracking;
/*
You are given an array where:
arr[i] = stock price on day i
You want to buy once and sell once.
Return the maximum profit possible.
If no profit is possible, return: 0
 */

public class stocks {
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        System.out.println("Maximum Profit is: "+ maxProfit(arr));
    }

    private static int maxProfit(int[] arr) {
        int minSoFar = arr[0];
        int profit;
        int maxProfit = 0;

        for (int e : arr){
            profit = e - minSoFar;
            maxProfit = Math.max(profit,maxProfit);
            minSoFar = Math.min(e,minSoFar);
        }
        return maxProfit;
    }
}
//Time : O(n)
//Space : O(1)
