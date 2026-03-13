package Arrays.MultiVariableTracking;
/*
Given an integer array, find the second-largest element in the array.
Return the value of the second-largest element.
If the second-largest element does not exist, return: -1
 */
public class SecondLarge {
    public static void main(String[] args) {
        int[] arr = {4,2,7,1,9};
        System.out.println("Second largest element is :" + SecondLargest(arr));
    }

    private static int SecondLargest(int[] arr) {
        if(arr.length < 2){
            return -1;
        }
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        for (int j : arr) {
            if (j > largest) {
                secondLargest = largest;
                largest = j;
            }
            else if (j > secondLargest && j != largest) {
                secondLargest = j;
            }
        }
        if(secondLargest == Integer.MIN_VALUE){
            return -1; //Eg: [7,7]
        }
        return secondLargest;
    }
}
//Time : O(n)
//Space : O(1)

/* Similar pattern in :
track the best candidate
track second-best candidate
update both dynamically
 */