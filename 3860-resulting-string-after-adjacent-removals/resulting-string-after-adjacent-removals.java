class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int n = stack.length();

            if (n > 0 && isConsecutive(stack.charAt(n - 1), ch)) {
                stack.deleteCharAt(n - 1); 
            } else {
                stack.append(ch);
            }
        }

        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25; 
    }
}