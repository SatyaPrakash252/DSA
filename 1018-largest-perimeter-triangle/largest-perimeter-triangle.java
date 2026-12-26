class Solution {
    public int largestPerimeter(int[] nums) {
        int n = nums.length;
        for (int i = n - 1; i >= 0; i--) {
            int max = i;
            for (int j = 0; j < i; j++) {
                if (nums[j] > nums[max])
                    max = j;
            }
            int temp = nums[i];
            nums[i] = nums[max];
            nums[max] = temp;

            if (i + 2 < n && nums[i] + nums[i+1] > nums[i+2])
                return nums[i] + nums[i+1] + nums[i+2];
        }
        return 0;
    }
}