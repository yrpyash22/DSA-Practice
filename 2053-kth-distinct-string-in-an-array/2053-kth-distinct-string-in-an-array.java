class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        Map<String, Integer> m = new HashMap<>();

        for(String s: arr)
        {
            if(m.containsKey(s))
            {
                m.put(s, m.get(s) + 1);
            }
            else{
                m.put(s,1);
            }
        }
        int n = arr.length;
        for(int i =0; i<n; i++)
        {
            if(m.get(arr[i]) == 1)
            {
                k--;
                if(k == 0)
                {
                    return arr[i];
                }
            }
        }
        return "";
    }
}