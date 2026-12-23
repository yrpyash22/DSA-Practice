class Solution {
    public long appealSum(String s) {

        // Input: s = "abbca"
        int last[] = new int[26];

        long cur = 0; 
        long ans = 0;

        for(int i = 0; i < s.length(); i++) // 0, 1, 2, 3, 4
        {
            int c = s.charAt(i) - 'a';   // 0, 1, 1
            cur = cur + i + 1 - last[c];    // [0+0+1-0]1, [1+1+1-0]3,  ...
            ans = ans + cur;     // 1, 4,  .. , 28
            last[c] = i + 1;     // [0]{1}, [1]{2}, 
        }
        return ans;    // 28
    }
}