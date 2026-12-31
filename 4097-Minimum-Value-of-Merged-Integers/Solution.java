class Solution {
    public int minMergedInteger(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i += 2) {
            int num = Integer.parseInt(String.valueOf(nums[i]) + String.valueOf(nums[i + 1]));
            list.add(num);
        }
        int min = list.get(0);
        for (Integer ele : list) {
            if (ele < min) {
                min = ele;
            }
        }
        return min;
    }
}