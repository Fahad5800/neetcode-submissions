class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();

        for (int num : nums) {
            numSet.add(num);
        }

        int longest = 0;

        for (int num : nums) {
            if (!numSet.contains(num - 1)) {
                int length = 1;
                while (numSet.contains(num + length)) {
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }

        return longest;
    }
}

// initialize a counter at 0 that will be incremented on whenever invariant is satisifed
// sort the array
// find the smallest number in the array
// start from smallest and find (smallest + 1) at any ith position by traversing the array
// If no such invariant is satisfied, return counter
// If invariant is satisfied, increment the counter and update the smallest
// Failed becuase it never goes back

// 
