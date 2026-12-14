class Solution {
    public int numSpecial(int[][] mat) {
        
        int m=mat.length,n=mat[0].length;
        int rs[]=new int[m];
        int cs[]=new int[n];
        
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                rs[i]+=mat[i][j];
                cs[j]+=mat[i][j];
            }
        }

        int cnt=0;
        for(int i=0;i<mat.length;i++)
        {
           
            for(int j=0;j<mat[0].length;j++)
            {
                    if(mat[i][j]==1 && rs[i]==1&&cs[j]==1)
                    cnt++;
            }
        }
        return cnt;
    }
}