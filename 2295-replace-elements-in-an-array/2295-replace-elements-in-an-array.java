class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        // Input: nums = [1,2,4,6], operations = [[1,3],[4,7],[6,1]]

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++)
        {
            map.put(nums[i], i);   // [[1,0], [2,1], [4,2], [6,3]]
        }

        for(int i=0; i< operations.length; i++)  // 0, 1, 2
        {
            int oldNum = operations[i][0];   // 1, 4, 6
            int newNum = operations[i][1];   // 3, 7, 1

            int idx = map.get(oldNum);   // 0, 2, 3
            nums[idx] = newNum;          // 3, 7, 1

            map.remove(oldNum);         // [[2,1], [4,2], [6,3]], .. .. , [[3,0], [2,1], [7,2]]
            map.put(newNum, idx);       // [[3,0], [2,1], [4,2], [6,3]] ....., [[3,0], [2,1], [7,2], [1,3]]
        }
        return nums;    // [3,2,7,1]
    }
}