/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        
        // Input: n = 5, bad = 4

        int left = 1;
        int right = n;   // 5

        // binary search
        while(left < right)   // (1<5), (4<5), (4<3)!
        {
            int mid = left + (right - left) / 2;  // [1+(5-1)/2]3, [4+(5-4)/2]3

            if(isBadVersion(mid)) // (3)!, (3)
            {
                right = mid;   // 3
            }
            else{
                left = mid + 1;   // 4
            }
        }
        return left;    // 4
    }
}