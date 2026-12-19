class Solution {
    public boolean isPrefixString(String s, String[] words) {

        // s = "iloveleetcode", words = ["i","love","leetcode","apples"]
        
        int n = s.length();    // 13
        int i =0;
        for(String w : words)   // 0,1,2,3
        {
            if(!s.startsWith(w, i))   // (i)!, (love)|
            {
                return false;
            }
            i = i + w.length();
            if(i == n)
            {
                return true;
            }
        }
        return false;
    }
}