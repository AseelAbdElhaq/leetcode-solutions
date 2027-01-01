class Solution {
      static String removeDuplicates(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); ++i) {
            char x = s.charAt(i);
            if (!stack.isEmpty() && stack.peek() == x) {
                stack.pop();
            } else {
                stack.push(x);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pollLast()); // bottom first, so order is correct
        }
        return sb.toString();
    }

}