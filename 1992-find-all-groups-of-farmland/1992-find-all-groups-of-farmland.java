class Solution {
    public int[][] findFarmland(int[][] land) {
        
        int m = land.length;
        int n = land[0].length;

        List<int[]> l = new ArrayList<>();

        for(int i =0; i<m; i++)
        {
            for(int j = 0; j<n; j++)
            {
                if(land[i][j] == 1)
                {
                    int row = i;
                    int col = j;

                    while(row < m && land[row][j] == 1)
                    {
                        row++;
                    }
                    while(col < n && land[i][col] == 1)
                    {
                        col++;
                    }

                    l.add(new int[]{i,j, row-1, col-1});

                    for(int r = i; r < row; r++) {
                        for(int c = j; c < col; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }
        return l.toArray(new int[l.size()][]);
    }
}

