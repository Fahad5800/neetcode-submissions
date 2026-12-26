class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> validSequence = new HashMap<>();

        validSequence.put(')', '(');
        validSequence.put('}', '{');
        validSequence.put(']', '[');

        char[] ch = s.toCharArray();

        for (char c : s.toCharArray()) {
            if (validSequence.containsKey(c)) {
                if (!stack.isEmpty() && stack.peek() == validSequence.get(c)) {
                    stack.pop();
                } else {
                    return false;
                }
            } else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}

// use stack and add everything in it
// use pointer in the stack to keep track of every closing sequence
// use stack
// if unique sequence is observed, add it in the stack
// if old sequence is observed, pop from the stack and move the iterate the pointer.
// at end if the stack is empty return true, else false