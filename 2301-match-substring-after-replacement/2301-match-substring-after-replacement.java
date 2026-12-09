class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        // Input: s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
        
        // Store all allowed mappings
        boolean map[][] = new boolean[128][128];
        for(char m[] : mappings)  // {'e','3'}, {"t","7"}, {"t","8"}
        {
            map[m[0]][m[1]] = true;  // map[e][3] == map[101][51], map['t']['7'], map['t']['8']
        }

        int sL = s.length();    // 10
        int subL = sub.length();   // 4
        // Check every possible substring
        for(int i = 0; i <= sL - subL; i++) // 0, 1,2,3,4,5
        {
            boolean match = true;

            for(int j = 0; j < subL; j++)  // 0, 1, 2, 3
            {
                char a = sub.charAt(j);    // l | l | l | l
                char b = s.charAt(i + j);  // f | o | o | l

                // Characters must be equal or replaceable
                if(a != b && !map[a][b])   // (T), (T), (T), (F)!
                {
                    match = false;
                    break;
                }
            }

            if(match)
            {
                return true;    // Yes
            }
        }
        return false;
    }
}