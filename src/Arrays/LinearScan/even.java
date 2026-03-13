package Arrays.LinearScan;
/*
Given an integer array, count how many numbers in the array are even.
Return the count.
 */

public class even {
    public static void main(String[] args) {
        int[] arr = {3,4,7,10,12};
        System.out.println("Number of even numbers are: "+ countEven(arr));
    }

    private static int countEven(int[] arr) {
        int count = 0;
        for (int e :arr){
            if(e % 2 == 0){
                count++;
            }
        }
        return count;
    }
}
//Time : O(n)
//Space : O(1)

/* Similar idea:
count even numbers
count negatives
count frequencies
count subarrays
 */