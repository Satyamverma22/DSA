class Solution {
    public int kthGrammar(int n, int k) {
        // Base case: Row 1 always contains a single 0
        if (n == 1 && k == 1) {
            return 0;
        }

        // Total length of row n is 2^(n - 1), so midpoint is 2^(n - 2)
        int mid = (int) Math.pow(2, n - 1) / 2;

        if (k <= mid) {
            // First half is identical to the previous row
            return kthGrammar(n - 1, k);
        } else {
            // Second half is the flipped version of the previous row
            return 1 - kthGrammar(n - 1, k - mid);
        }
    }
}