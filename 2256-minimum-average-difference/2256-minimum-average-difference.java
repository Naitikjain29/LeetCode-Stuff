class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += nums[i];

        }

        int index = 0;
        long left = 0;
        long right = 0;
        long min = Integer.MAX_VALUE;
        long ans = 0;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            right = total - left;
            if (n - 1 - i == 0) {
                ans = Math.abs(left / (i + 1));
            } else {
                ans = Math.abs((left / (i + 1)) - (right / (n - 1 - i)));
            }

            if (min > ans) {
                min = ans;
                index = i;

            }
        }
        return index;
    }
}