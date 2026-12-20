class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int count = 0;
        for (int i = 0; i < limits.length; i++) {
            count += score(chars.charAt(i), limits[i], word.toCharArray());
        }
        return count;
    }

    int score(char c, int limit, char arr[]) {
        int ct = 0;
        for (int i = 0; i < arr.length; i++) {
            if (ct < limit) {
                if (arr[i] == c) {
                    ct++;
                }
            } else {
                break;
            }
        }
        return ct;
    }
}