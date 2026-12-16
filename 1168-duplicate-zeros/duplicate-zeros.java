class Solution {
    public void duplicateZeros(int[] arr) {

        int zeroCount = 0;
        int n = arr.length;

        for (int num : arr) {
            if (num == 0) {
                zeroCount++;
            }
        }
        int i = n - 1;
        int j = n + zeroCount - 1;
        while (i < j) {

            if (j < n) arr[j] = arr[i];
            if (arr[i] == 0) {
                j--;

                if (j < n) arr[j] = 0;
            }
            i--;
            j--;
        }
    }
}