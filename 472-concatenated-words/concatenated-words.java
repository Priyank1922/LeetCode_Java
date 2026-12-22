class Solution {

    public List<String> findAllConcatenatedWordsInADict(String[] words) {

        Set<String> set = new HashSet<>(Arrays.asList(words));
        List<String> ans = new ArrayList<>();

        for (String word : words) {
            set.remove(word);

            Boolean[] dp = new Boolean[word.length() + 1];

            if (word.length() > 0 && canForm(word, 0, set, dp)) {
                ans.add(word);
            }

            set.add(word);
        }

        return ans;
    }

    private boolean canForm(String word, int start,
                            Set<String> set, Boolean[] dp) {

        if (start == word.length()) {
            return true;
        }

        if (dp[start] != null) {
            return dp[start];
        }

        for (int end = start + 1; end <= word.length(); end++) {

            String prefix = word.substring(start, end);

            if (set.contains(prefix) &&
                canForm(word, end, set, dp)) {

                return dp[start] = true;
            }
        }

        return dp[start] = false;
    }
}