class Solution {
    public int countPyramids(int[][] grid) {
        
        int m=grid.length;
        int n=grid[0].length;

        int dp[][]=new int[m][n];

        int cnt=0;
        for(int j=0;j<n;j++)
        {
            if(grid[m-1][j]==1)
            {
                dp[m-1][j]=1;
            }
        }

        for(int i=m-2;i>=0;i--)
        {
            for(int j=0;j<n;j++)
                {
                  if(grid[i][j]==1)
                    {
                       dp[i][j]=1;

                     if(j>0 && j<n-1)
                      {
                      dp[i][j]=1+Math.min(dp[i+1][j-1],
                     Math.min(dp[i+1][j],dp[i+1][j+1]));
                      }

                      cnt+=dp[i][j]-1;
                        }
                   }
        }

        dp=new int[m][n];

        for(int j=0;j<n;j++)
        {
            if(grid[0][j]==1)
            dp[0][j]=1;
        }

        for(int i=1;i<m;i++)
        {
            for(int j=0;j<n;j++)
{
    if(grid[i][j]==1)
    {
        dp[i][j]=1;

        if(j>0 && j<n-1)
        {
            dp[i][j]=1+Math.min(dp[i-1][j-1],
                     Math.min(dp[i-1][j],dp[i-1][j+1]));
        }

        cnt+=dp[i][j]-1;
    }
}
        }
        return cnt;
    }
}