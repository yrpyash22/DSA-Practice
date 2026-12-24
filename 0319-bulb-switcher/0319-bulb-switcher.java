// class Solution {
//     public int bulbSwitch(int n) {

//         // n = 3
//         boolean bulbs[] = new boolean[n+1];

//         for(int r = 1; r<=n; r++)    // 1, 2, 3
//         {
//             for (int i = r; i<=n; i += r)   // 1, 2, 3 | 2 | 3
//             {
//                 bulbs[i] = !bulbs[i];    // [0,T], [0,T,T], [0,T,T,T]  | [0,T,F,T] | [0,T,F,F]
//             }
//         }

//         int count = 0;
//         for(boolean on : bulbs)   // [T,F,F]
//         {
//             if(on) // (T)
//             {
//                 count++;    // 1
//             }
//         }
//         return count;    // 1
//     }
// }


class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}