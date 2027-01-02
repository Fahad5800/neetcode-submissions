class Solution {
    public int findMin(int[] nums) {
        Arrays.sort(nums);
        return nums[0];
    }
}
// to make this O(log n) we must use binary search to find min element;

