class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();

        dfs(num, target, 0, 0, 0, "", result);

        return result;
    }

    private void dfs(String num, int target, int index,
                     long eval, long prev,
                     String path,
                     List<String> result) {

        if (index == num.length()) {
            if (eval == target) {
                result.add(path);
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {


            if (i != index && num.charAt(index) == '0') {
                break;
            }

            long curr = Long.parseLong(num.substring(index, i + 1));

            if (index == 0) {

                dfs(num, target,
                        i + 1,
                        curr,
                        curr,
                        String.valueOf(curr),
                        result);

            } else {

                dfs(num, target,
                        i + 1,
                        eval + curr,
                        curr,
                        path + "+" + curr,
                        result);

            
                dfs(num, target,
                        i + 1,
                        eval - curr,
                        -curr,
                        path + "-" + curr,
                        result);

                dfs(num, target,
                        i + 1,
                        eval - prev + prev * curr,
                        prev * curr,
                        path + "*" + curr,
                        result);
            }
        }
    }
}