package Arrays.LinearScan;
//Given an integer array, determine whether the array is sorted in non-decreasing order.

public class isSorted {
    public static void main(String[] args) {
        int[] arr1 = {23,45,1,0,67,98};
        int[] arr2 = {0,2,6,8,11,13,19};

        System.out.println("Array (arr1) sorted? " + isSorted(arr1));
        System.out.println("Array (arr2) sorted? " + isSorted(arr2));
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if(arr[i] > arr[i + 1]){
                return false;
            }
        }
        return true;
    }
}
//Time : O(n)
//Space : O(1)

/* Same idea in :
checking sorted array
finding break points
detecting peaks
stock profit problems
 */