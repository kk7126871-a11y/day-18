class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int l = 0, r = n - 1, k = n - 1;

        while (l <= r) {
            if (nums[l] * nums[l] > nums[r] * nums[r])
                ans[k--] = nums[l] * nums[l++];
            else
                ans[k--] = nums[r] * nums[r--];
        }
        return ans;
    }
}
