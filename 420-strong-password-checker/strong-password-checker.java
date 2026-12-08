class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();

        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;

        for (char ch : password.toCharArray()) {
            if (Character.isLowerCase(ch))
                hasLower = true;
            else if (Character.isUpperCase(ch))
                hasUpper = true;
            else if (Character.isDigit(ch))
                hasDigit = true;
        }

        int missingTypes = 0;
        if (!hasLower) missingTypes++;
        if (!hasUpper) missingTypes++;
        if (!hasDigit) missingTypes++;

        if (n < 6) {
            return Math.max(missingTypes, 6 - n);
        }

        int replace = 0;
        int[] mod = new int[3];

        for (int i = 0; i < n;) {
            int j = i;

            while (j < n && password.charAt(j) == password.charAt(i)) {
                j++;
            }

            int len = j - i;
            if (len >= 3) {
                replace += len / 3;
                mod[len % 3]++;
            }
            i = j;
        }

        if (n <= 20) return Math.max(missingTypes, replace);

        int delete = n - 20;
        int remainingDelete = delete;
        int use = Math.min(remainingDelete, mod[0]);
        replace -= use;
        remainingDelete -= use;
        use = Math.min(remainingDelete, mod[1] * 2);
        replace -= use / 2;
        remainingDelete -= use;
        use = Math.min(remainingDelete, replace * 3);
        replace -= use / 3;

        return delete + Math.max(missingTypes, replace);
    }
}