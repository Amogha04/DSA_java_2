package Arrays.TwoPointer;
/*
It introduces another two-pointer pattern:
Slow pointer + Fast pointer
This pattern appears everywhere in interviews.
Fast pointer
Moves through every element
Detects new values
Slow pointer
Marks the position where the next unique element should go
Goal : Return the number of unique elements
 */
public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,3,3,3,4,4,5,6,7,8};
        System.out.println("Number of unique elements in the array is/are :" + UniqueEle(arr));
    }

    private static int UniqueEle(int[] arr) {
        int slow = 0;
        int fast = 1;
        while (fast < arr.length){
            if(arr[slow] == arr[fast]){
                fast++;
            }
            else{
                slow++;
                arr[slow] = arr[fast];
                fast++;
            }
        }
        return slow + 1;
    }
}
//Time : O(n)
//Space : O(1)
