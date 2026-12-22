class Solution {
    public int findMinMoves(int[] machines) {

        int total = 0;

        for (int num : machines) {
            total += num;
        }

        int n = machines.length;

        if (total % n != 0) {
            return -1;
        }

        int target = total / n;

        int moves = 0;
        int balance = 0;

        for (int num : machines) {

            int diff = num - target;

            balance += diff;

            moves = Math.max(moves, Math.max(Math.abs(balance), diff));
        }

        return moves;
    }
}