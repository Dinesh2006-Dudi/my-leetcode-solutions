class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        
        ArrayList<Integer> list=new ArrayList<>();
        int m=mat.length;
        int n=mat[0].length;
        int total=m*n;

        if(total!=r*c)
        return mat;
        
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                list.add(mat[i][j]);
            }
        }
        
        int [][]arr=new int[r][c];
        int k=0;
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                arr[i][j]=list.get(k++);
            }
        }
        return arr;
    }
}