class Solution {
    public String replaceDigits(String s) {

        // Input: s = "a1c1e1"
        
        int n = s.length(); // 6
        char arr[] = s.toCharArray();

        for(int i=1; i<n; i+=2)   // 1, 3, 5
        {
            int x = arr[i] - '0';   // 1, 1, 1

            arr[i] = (char)(arr[i-1] + x);   // [1]{a+1}(b), [3]{c+1}(d), [5]{e+1}(f) 
        }
        return new String(arr);      // [abcdee]
    }
}