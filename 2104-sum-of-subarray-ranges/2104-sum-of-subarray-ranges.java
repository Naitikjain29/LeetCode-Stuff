
class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;

        long sumMax = 0;
        long sumMin = 0;

        int[] stack = new int[n];
        int top;

        // Sum of subarray minimums
        top = -1;

        for (int i = 0; i <= n; i++) {

            while (top != -1 &&
                  (i == n || nums[stack[top]] >= nums[i])) {

                int mid = stack[top--];

                int left = (top == -1) ? -1 : stack[top];
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sumMin += nums[mid] * count;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        // Sum of subarray maximums
        top = -1;

        for (int i = 0; i <= n; i++) {

            while (top != -1 &&
                  (i == n || nums[stack[top]] <= nums[i])) {

                int mid = stack[top--];

                int left = (top == -1) ? -1 : stack[top];
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sumMax += nums[mid] * count;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return sumMax - sumMin;
    }
}
