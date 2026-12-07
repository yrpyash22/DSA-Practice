class Solution {
    public int minimumBuckets(String hamsters) {
        
        if(("H" + hamsters + "H").contains("HHH"))
        {
            return -1;
        }

        int n = hamsters.length();
        char arr[] = hamsters.toCharArray();
        int count = 0;

        for(int i =0; i<n; i++)
        {
            if(arr[i] == 'H')
            {
                if(i > 0 && arr[i-1] == 'B')
                {
                    continue;
                }

                if(i+1 < n && arr[i+1] == '.')
                {
                    arr[i+1] = 'B';
                    count++;
                }
                else if(i > 0 && arr[i-1] == '.') 
                {
                    arr[i-1] = 'B';
                    count++;
                }
                else{
                    return -1;
                }
                
            }
        }

        return count;
    }
}