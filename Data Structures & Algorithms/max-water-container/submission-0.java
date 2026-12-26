class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int maxArea = 0;

        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(heights[left], heights[right]);
            int area = width * minHeight;

            maxArea = Math.max(maxArea, area);

            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}

// sort the array (no, it destroys the width of the container)

// find max hight
// find next height relative to first max height with max width apart
// if both heights are not equal,

// Use two pointers, and compute the area and store it.
// use iteration to update pointers. 

// find two max heights and find the area with their indices
// run a for loop that will iteratively find 