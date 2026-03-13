package Arrays.LinearScan;

/* You are given an integer array.
Your task is to find the maximum element in the array.
Return the maximum value.
 */
public class Max_element {
    public static void main(String[] args) {
        int[] arr = {-9,8,0,3,19,3,23,16};
        System.out.println("Maximum element of the array is: " + max_element(arr));
    }

    private static int max_element(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
//Time : O(n)
//Space : O(1)

/* Same idea follows in :
maximum element
minimum element
majority element
Kadane
stock profit
 */
