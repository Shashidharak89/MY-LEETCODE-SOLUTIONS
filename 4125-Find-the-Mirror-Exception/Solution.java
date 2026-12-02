class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int i : nums) {
            set.add(i);
        }
        for (Integer ele : set) {
            if (!set.contains(reverse(ele))) {
                return ele;
            }
        }
        return -1;
    }

    int reverse(int num) {
        int temp = 0;
        while (num != 0) {
            temp = (temp * 10) + num % 10;
            num /= 10;
        }
        return temp;
    }
}