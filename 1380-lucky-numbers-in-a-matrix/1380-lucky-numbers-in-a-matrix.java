class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        
        ArrayList<Integer> res=new ArrayList<>();
       int n=matrix.length;

        for(int i=0;i<n;i++)
        {
              int min=Integer.MAX_VALUE;
              int colidx=0;

              for(int j=0;j<matrix[i].length;j++)
              {
                   if(matrix[i][j]<min)
                   {
                   min=matrix[i][j];
                    colidx=j;
                   }
              }

            int max=Integer.MIN_VALUE;
              for(int k=0;k<matrix.length;k++)
              {
                    max=Math.max(max,matrix[k][colidx]);
              }
              if(min==max)
              res.add(max);
        }

        return res;


    }
}