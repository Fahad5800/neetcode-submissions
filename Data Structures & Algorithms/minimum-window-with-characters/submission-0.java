class Solution {
    public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty()) return "";
// s = OUZODYXAZV, t = XYZ
        Map<Character, Integer> countT = new HashMap<>(); // {X : 1, Y : 1, Z : 1}
        for (char c : t.toCharArray()) {
            countT.put(c, countT.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> window = new HashMap<>();
        int have = 0;
        int need = countT.size();           // 3 unique chars (X, Y, Z)

        int resStart = 0;
        int resLen = Integer.MAX_VALUE;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);  // {O : 1, U : 1, Z : 1}
            if (countT.containsKey(c) && window.get(c).equals(countT.get(c))) {
                have++;
            }

            while(have == need) {
                if (right - left + 1 < resLen) {
                    resLen = right - left + 1;
                    resStart = left;
                }
                char leftChar = s.charAt(left);
                window.put(leftChar, window.get(leftChar) - 1);

                if (countT.containsKey(leftChar) && window.get(leftChar) < countT.get(leftChar)) {
                    have--;
                }
                left++;
            }
        }

        return resLen == Integer.MAX_VALUE ? "" : s.substring(resStart, resStart + resLen); 
    }
}
// initiate a hashset with t variables
// for every char of s that is available in hashset, start your window from left side
// if set does not have s.charAt(right) increment the left and right pointer and move to next element in string
// if set has the element, start your window
// NOTE: Ok, a hashset fails with duplicate elements in t string (t = AABC), so we use a frequency array

