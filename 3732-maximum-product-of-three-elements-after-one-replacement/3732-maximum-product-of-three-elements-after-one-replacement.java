class Solution {
    public long maxProduct(int[] nums) {
        
        // Input: nums = [-5,7,0]
        Arrays.sort(nums);   // [-5,0,7]
        int n = nums.length; // 3
        long limit = 100000;

        // Find two largest absolute values
        long first = 0;
        long second = 0;

        for(int num : nums)   // -5, 0, 7
        {
            long val = Math.abs((long) num);  // 5

            if(val >= first)  // (5>0), (0>5)!, (7>5)
            {
                second = first;    // 0, 5
                first = val;       // 5, 7
            } 
            else if(val > second)    // (0>0)!
            {
                second = val;
            }
        }

        // Replace one element with +100000 or -100000
        long ans = limit * first * second;   // 100000 * 7 * 5;

        // If we have at least 4 elements,      we can keep three original elements
        if(n >= 4) 
        {
            long p1 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];
            long p2 = (long) nums[0] * nums[1] * nums[n - 1];

            ans = Math.max(ans, Math.max(p1, p2));
        }
        return ans;
    }
}