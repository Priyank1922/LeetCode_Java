import java.util.*;

class Solution {
    public String nearestPalindromic(String n) {

        int len = n.length();
        long num = Long.parseLong(n);

        Set<Long> candidates = new HashSet<>();

        long prefix = Long.parseLong(n.substring(0, (len + 1) / 2));

        candidates.add((long) Math.pow(10, len) + 1);
        candidates.add((long) Math.pow(10, len - 1) - 1);
        for (long p = prefix - 1; p <= prefix + 1; p++) {

            if (p < 0) continue;

            String left = String.valueOf(p);
            String right = new StringBuilder(left).reverse().toString();

            String palindrome;

            if (len % 2 == 0) {
                palindrome = left + right;
            } else {
                palindrome = left + right.substring(1);
            }

            candidates.add(Long.parseLong(palindrome));
        }

        long ans = -1;
        long minDiff = Long.MAX_VALUE;

        for (long candidate : candidates) {

            if (candidate == num) continue;

            long diff = Math.abs(candidate - num);

            if (diff < minDiff || (diff == minDiff && candidate < ans)) {
                minDiff = diff;
                ans = candidate;
            }
        }

        return String.valueOf(ans);
    }
}