class Solution {
    public long subArrayRanges(int[] nums) {
        
        // Input: nums = [1,3,3]
        int n = nums.length;   // 3
        long ans = 0;

        for(int i =0; i<n; i++)   // 0 , 1, 2
        {
            int lar = nums[i];   // 1, 3, 3
            int sam = nums[i];   // 1, 3, 3
            for(int j =i; j<n; j++)  // 0,1,2 | 1,2 | 2
            {
                lar = Math.max(lar, nums[j]);  //(1,1), (1,3)3, (3,3) | (3,3), (3,3) | (3,3)
                sam = Math.min(sam, nums[j]);  //(1,1), (1,3)1, (1,3) | (3,3), (3,3) | (3,3)
                ans = ans + (lar - sam);  //0, 2, 4 | 4, 4 | 4
            }
        }
        return ans;  // 4
    }
}