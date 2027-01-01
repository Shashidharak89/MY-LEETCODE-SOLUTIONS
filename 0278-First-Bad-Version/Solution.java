/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int st = 1, end = n;
        int mid;
        int bad = -1;
        while (st <= end) {
            mid = st + (end - st) / 2;
            if (isBadVersion(mid)) {
                bad = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }
        return bad;
    }
}