class Solution {

    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> ans = new ArrayList<>();

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            map.put(words[i], i);
        }

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            for (int j = 0; j <= word.length(); j++) {

                String left = word.substring(0, j);
                String right = word.substring(j);

                // left palindrome
                if (isPalindrome(left)) {
                    String revRight = new StringBuilder(right).reverse().toString();

                    if (map.containsKey(revRight) && map.get(revRight) != i) {
                        ans.add(Arrays.asList(map.get(revRight), i));
                    }
                }
                if (j != word.length() && isPalindrome(right)) {
                    String revLeft = new StringBuilder(left).reverse().toString();

                    if (map.containsKey(revLeft) && map.get(revLeft) != i) {
                        ans.add(Arrays.asList(i, map.get(revLeft)));
                    }
                }
            }
        }

        return ans;
    }

    private boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) {
                return false;
            }
        }

        return true;
    }
}