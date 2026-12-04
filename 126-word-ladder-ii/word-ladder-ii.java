class Solution {

    private List<List<String>> result = new ArrayList<>();
    private Map<String, List<String>> parents = new HashMap<>();

    public List<List<String>> findLadders(String beginWord,
                                          String endWord,
                                          List<String> wordList) {

        Set<String> dict = new HashSet<>(wordList);

        if (!dict.contains(endWord)) {
            return result;
        }

        Map<String, Integer> dist = new HashMap<>();
        Queue<String> queue = new LinkedList<>();

        queue.offer(beginWord);
        dist.put(beginWord, 0);

        int len = beginWord.length();
        boolean found = false;

        while (!queue.isEmpty() && !found) {
            int size = queue.size();

            for (int k = 0; k < size; k++) {
                String word = queue.poll();
                int currDist = dist.get(word);

                char[] arr = word.toCharArray();

                for (int i = 0; i < len; i++) {
                    char old = arr[i];

                    for (char ch = 'a'; ch <= 'z'; ch++) {

                        if (ch == old) continue;

                        arr[i] = ch;
                        String next = new String(arr);

                        if (!dict.contains(next)) continue;

                        if (!dist.containsKey(next)) {
                            dist.put(next, currDist + 1);
                            queue.offer(next);

                            parents
                                .computeIfAbsent(next, x -> new ArrayList<>())
                                .add(word);
                        }
                        else if (dist.get(next) == currDist + 1) {
                            parents.get(next).add(word);
                        }

                        if (next.equals(endWord)) {
                            found = true;
                        }
                    }
                    arr[i] = old;
                }
            }
        }

        if (!found) return result;

        List<String> path = new ArrayList<>();
        path.add(endWord);

        dfs(endWord, beginWord, path);

        return result;
    }

    private void dfs(String word,
                     String beginWord,
                     List<String> path) {

        if (word.equals(beginWord)) {
            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);
            result.add(temp);
            return;
        }

        if (!parents.containsKey(word)) return;

        for (String parent : parents.get(word)) {
            path.add(parent);
            dfs(parent, beginWord, path);
            path.remove(path.size() - 1);
        }
    }
}