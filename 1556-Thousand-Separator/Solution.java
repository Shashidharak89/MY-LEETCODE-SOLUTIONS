class Solution {
    public String thousandSeparator(int n) {
        String ans = String.valueOf(n);
        int len = ans.length();
        String a = "";
        int count = 0;
        for (int i = len - 1; i > 0; i--) {
            count++;
            if (count == 3) {
                count = 0;
                a = "." + ans.charAt(i) + a;
            } else {
                a = ans.charAt(i) + a;
            }
        }
        a = ans.charAt(0) + a;
        return a;
    }
}