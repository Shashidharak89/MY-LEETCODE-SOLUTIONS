class Solution {
    public int minElement(int[] nums) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int t = digitsum(nums[i]);
            if (t < min) {
                min = t;
            }
        }
        return min;
    }

    int digitsum(int a) {
        int temp = 0;
        while (a != 0) {
            temp += a % 10;
            a = a / 10;
        }
        return temp;
    }
}