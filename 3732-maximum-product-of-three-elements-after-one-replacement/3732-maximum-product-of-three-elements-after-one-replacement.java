class Solution {
    public long maxProduct(int[] nums) {
        int maxi1 = Integer.MIN_VALUE, maxi2 = Integer.MIN_VALUE;   // Largest and second largest absolute values
        for (int it : nums) {
            it = Math.abs(it);              // Only the magnitude matters
            if (it > maxi1) {
                maxi2 = maxi1;              // Old largest becomes second largest
                maxi1 = it;
            } else if (it > maxi2) {
                maxi2 = it;
            }
        }
        return (long) maxi1 * 100000L * maxi2;  // 64-bit multiplication avoids overflow
    }
}