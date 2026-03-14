package Arrays.TwoPointer;
/*
You are given an array:
height[i]
Each value represents the height of a vertical line.
Two lines together form a container that can hold water.
Your task:
Choose two lines that hold the maximum amount of water.
return maximum area
Example:
height = [1,8,6,2,5,4,8,3,7]
index 1 (height 8)
index 8 (height 7)
width : 8 - 1 = 7
height : min(8,7) = 7
Area : 7 × 7 = 49 = output
Key formula : area = min(height[left], height[right]) × (right - left)
 */
public class WaterContainer {
    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println("Maximum Area : "+ MaxArea(height));
    }

    private static int MaxArea(int[] height) {
        int area;
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        while (left < right){
            area = Math.min(height[left],height[right]) * (right - left);
            maxArea = Math.max(maxArea,area);
            if(height[left] < height[right]){
                left++; //Always move the height which is smaller as it limits the area
            }else right--;
        }
        return maxArea;
    }
}
//Time  : O(n)
//Space : O(1)

/* Similar idea in :
Trapping Rain Water
3Sum
4Sum
Sorted Two Sum
 */