class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
             
            //skipping duplicates
            if (i > 0 && nums[i] == nums[i - 1]) {
               continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(
                        nums[i], nums[left], nums[right]
                    ));

                    left++;
                    right--;

                    //skip duplicate left values
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    //skip duplicate left values
                    while(left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }
}

// The complete algorithm in plain English
// 1. Sort the input array.
// 2. Iterate through the array, selecting one number as the fixed number.
// 3. Initialize left immediately after the fixed number and right at the end of the array.
// 4. Calculate the sum of all three numbers.
// 5. If the sum is zero, save the triplet and move both pointers.
// 6. If the sum is negative, move left forward.
// 7. If the sum is positive, move right backward.
// 8. Skip duplicate values to avoid duplicate triplets.
// 9. Repeat until all possible fixed numbers have been processed.