class Solution {
public static int numIslands(char[][] grid)
{
    int count = 0;
    for(int r = 0; r < grid.length; r++)
        {
            for(int c = 0; c < grid[0].length; c++)
                {
                    if(grid[r][c] == '1')
                        {
                            count++;
                            floodGrid(grid, r, c);
                        }
                }
        }
        return count;
}

public static void floodGrid(char[][] grid, int row, int column)
{
    if(row < 0 || row >= grid.length || column < 0 || column >= grid[0].length || grid[row][column] == '0')
        {
            return;
        }

    grid[row][column] = '0';
    floodGrid(grid, row-1, column);
    floodGrid(grid, row+1, column);
    floodGrid(grid, row, column-1);
    floodGrid(grid, row, column+1);
}
}
