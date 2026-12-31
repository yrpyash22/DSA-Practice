class Solution {
    public int findCenter(int[][] edges) {
        
        // Input: edges = [[1,2],[2,3],[4,2]]
        // start
        int a = edges[0][0];    // 1
        int b = edges[0][1];    // 2
        // end
        int c = edges[1][0];    // 4
        int d = edges[1][1];    // 2

        if(a == c || a == d)  // (1==4 || 1==2)
        {
            return a; 
        }else{
            return b;    // 2
        }
    }
}